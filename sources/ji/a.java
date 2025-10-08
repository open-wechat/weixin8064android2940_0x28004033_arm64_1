package ji;

import ai.w0;
import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public class a extends c {
    @Override // ji.c
    public boolean b(DestroyedActivityInfo destroyedActivityInfo) throws InterruptedException, IOException {
        ei.e eVar = this.f280110b;
        com.tencent.matrix.resource.watcher.f fVar = this.f280109a;
        if (eVar == null) {
            this.f280110b = new ei.e(fVar.f436675d);
        }
        File fileA = this.f280110b.a(true);
        if (fileA != null) {
            fVar.b(destroyedActivityInfo.mActivityName, true);
            fVar.d();
            w0 w0Var = new w0(fileA, destroyedActivityInfo.mKey, destroyedActivityInfo.mActivityName);
            if (this.f280111c == null) {
                this.f280111c = new b(this);
            }
            ((b) this.f280111c).a(w0Var);
        } else {
            vi.j.c("Matrix.LeakProcessor.AutoDump", "heap dump for further analyzing activity with key [%s] was failed, just ignore.", destroyedActivityInfo.mKey);
        }
        return true;
    }
}
