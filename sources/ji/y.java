package ji;

import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class y extends c {
    @Override // ji.c
    public boolean b(DestroyedActivityInfo destroyedActivityInfo) throws JSONException {
        vi.j.c("Matrix.LeakProcessor.NoDump", "lightweight mode, just report leaked activity name.", new Object[0]);
        this.f280109a.b(destroyedActivityInfo.mActivityName, true);
        c(0, di.b.NO_DUMP, destroyedActivityInfo.mActivityName, destroyedActivityInfo.mKey, "no dump", "0");
        return true;
    }
}
