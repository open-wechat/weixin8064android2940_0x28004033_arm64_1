package ik4;

import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f270684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(WeakReference weakReference) {
        super(1);
        this.f270684d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pk4.g it = (pk4.g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        x xVar = (x) this.f270684d.get();
        if (xVar != null) {
            JSONObject jSONObject = new JSONObject();
            e eVar = x.f270687h;
            ah0.v.V(new n(xVar, com.tencent.mm.plugin.appbrand.screenshot.k0.NAME, jSONObject));
        }
        return oh5.f0.f319900a;
    }
}
