package bk0;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.x;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l implements j23.i {
    @Override // j23.i
    public void a(Object obj, j23.g callback) {
        View view = (View) obj;
        o.g(view, "view");
        o.g(callback, "callback");
        j23.g.b(callback, x.f295369c, null, 2, null);
    }

    @Override // j23.i
    public Object b(JSONObject data) {
        o.g(data, "data");
        return new j(0, 0, 0, 0, 0, 0);
    }

    @Override // j23.i
    public j23.h c(Object obj) {
        View view = (View) obj;
        o.g(view, "view");
        return new k();
    }

    @Override // j23.i
    public void d(Object obj, Object obj2, j23.g callback) {
        View view = (View) obj;
        j viewAttribute = (j) obj2;
        o.g(view, "view");
        o.g(viewAttribute, "viewAttribute");
        o.g(callback, "callback");
        m2.j("zbqzbqzbq", "onRequestUpdateCoverViewPositionAndSize", null);
        j23.g.b(callback, x.f295367a, null, 2, null);
    }

    @Override // j23.i
    public void e(Object obj, Object obj2, j23.g callback) {
        View view = (View) obj;
        j viewAttribute = (j) obj2;
        o.g(view, "view");
        o.g(viewAttribute, "viewAttribute");
        o.g(callback, "callback");
        j23.g.b(callback, x.f295369c, null, 2, null);
    }
}
