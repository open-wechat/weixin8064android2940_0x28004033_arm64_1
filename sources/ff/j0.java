package ff;

import android.os.Bundle;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class j0 implements gf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f228546a;

    public j0(i0 i0Var) {
        this.f228546a = i0Var;
    }

    @Override // gf.b
    public void b(String str, String str2) throws JSONException {
        boolean zK0 = x8.K0(str2);
        i0 i0Var = this.f228546a;
        if (!zK0) {
            final String strA = rj.w.a(str2, false);
            m2.j(i0Var.x(), "convertFilterImageToLocalPath, targetPath:%s", strA);
            i0Var.G(new Runnable() { // from class: ff.j0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    i0 i0Var2 = this.f228547d.f228546a;
                    if (i0Var2.f228509i != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, strA);
                        i0Var2.f228509i.f(bundle);
                    }
                }
            });
            return;
        }
        m2.j(i0Var.x(), "convertFilterImageToLocalPath, load filter image fail", null);
        if (i0Var.f228511n != null) {
            HashMap map = new HashMap();
            map.put("url", str);
            ((p81.q) i0Var.f228511n).b(i0Var.f298014d, f51.g.f225974m, 10005, "load filter image fail", map);
        }
    }
}
