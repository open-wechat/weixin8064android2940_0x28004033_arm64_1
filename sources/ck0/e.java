package ck0;

import android.view.View;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e extends bk0.i {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f24404e = oh5.h.a(new d(this));

    @Override // l23.c0
    public String f() {
        return "updatePagView";
    }

    @Override // bk0.i
    public void y(Object obj, JSONObject data) {
        View view = (View) obj;
        o.g(view, "view");
        o.g(data, "data");
        super.y(view, data);
        k.f24423a.a((t1) ((n) this.f24404e).getValue(), data, (MMPAGView) view);
    }
}
