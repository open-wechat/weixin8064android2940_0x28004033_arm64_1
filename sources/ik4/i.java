package ik4;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f270638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WeakReference weakReference) {
        super(1);
        this.f270638d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        x xVar = (x) this.f270638d.get();
        m2.j("MicroMsg.WebSearch.WebSearchJSApi", "onDispatchLiteAppAction: jsapi->" + xVar + ", action->" + it, null);
        if (xVar != null) {
            ah0.v.V(new n(xVar, "onDispatchLiteAppAction", it));
        }
        return oh5.f0.f319900a;
    }
}
