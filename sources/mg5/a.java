package mg5;

import android.content.Context;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.util.Map;
import rg5.c;

/* loaded from: classes9.dex */
public class a implements b {
    @Override // mg5.b
    public boolean a() {
        Context contextA = rg5.b.a();
        af5.b bVarC = af5.b.c(contextA);
        if (!rg5.a.a(contextA)) {
            ShareTinkerLog.v("Tinker.PatchRequestCallback", "TinkerBootsRequestCallback: beforePatchRequest return false, not connect to internet", new Object[0]);
            return false;
        }
        if (bf5.a.b(contextA)) {
            ShareTinkerLog.v("Tinker.PatchRequestCallback", "TinkerBootsRequestCallback: beforePatchRequest return false, tinker service is running", new Object[0]);
            return false;
        }
        if (bVarC.f2950h) {
            int i16 = c.f345917a;
            return true;
        }
        ShareTinkerLog.v("Tinker.PatchRequestCallback", "TinkerBootsRequestCallback: beforePatchRequest return false, only request on the main process", new Object[0]);
        return false;
    }

    @Override // mg5.b
    public void b(Map map) {
    }

    @Override // mg5.b
    public void c() {
    }
}
