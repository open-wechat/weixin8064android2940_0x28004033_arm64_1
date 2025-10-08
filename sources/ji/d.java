package ji;

import ai.w0;
import android.os.Build;
import com.tencent.matrix.resource.MemoryUtil;
import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import java.io.File;
import java.io.FileNotFoundException;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class d extends c {
    @Override // ji.c
    public boolean b(DestroyedActivityInfo destroyedActivityInfo) throws JSONException, InterruptedException {
        File fileF;
        c(0, di.b.NO_DUMP, destroyedActivityInfo.mActivityName, destroyedActivityInfo.mKey, "no dump", "0");
        int i16 = Build.VERSION.SDK_INT;
        if (i16 > 31) {
            vi.j.b("Matrix.LeakProcessor.ForkDump", "unsupported API version " + i16, new Object[0]);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            fileF = ei.k.f221376e.f("FDP", true);
        } catch (FileNotFoundException e16) {
            vi.j.d("Matrix.LeakProcessor.ForkDump", e16, "", new Object[0]);
            fileF = null;
        }
        if (fileF == null) {
            vi.j.b("Matrix.LeakProcessor.ForkDump", "cannot create hprof file, just ignore", new Object[0]);
            return true;
        }
        if (!MemoryUtil.h(fileF.getPath(), 600L)) {
            vi.j.b("Matrix.LeakProcessor.ForkDump", String.format("heap dump for further analyzing activity with key [%s] was failed, just ignore.", destroyedActivityInfo.mKey), new Object[0]);
            return true;
        }
        vi.j.c("Matrix.LeakProcessor.ForkDump", String.format("dump cost=%sms refString=%s path=%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), destroyedActivityInfo.mKey, fileF.getPath()), new Object[0]);
        String str = destroyedActivityInfo.mActivityName;
        com.tencent.matrix.resource.watcher.f fVar = this.f280109a;
        fVar.b(str, true);
        fVar.d();
        if (this.f280111c == null) {
            this.f280111c = new b(this);
        }
        ((b) this.f280111c).a(new w0(fileF, destroyedActivityInfo.mKey, destroyedActivityInfo.mActivityName));
        return true;
    }
}
