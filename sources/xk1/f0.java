package xk1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f424372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f424373e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(int i16, d0 d0Var) {
        super(0);
        this.f424372d = i16;
        this.f424373e = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ConcurrentHashMap concurrentHashMap = i0.f424381b;
        int i16 = this.f424372d;
        Object obj = concurrentHashMap.get(Integer.valueOf(i16));
        d0 d0Var = this.f424373e;
        if (kotlin.jvm.internal.o.b(obj, d0Var)) {
            concurrentHashMap.remove(Integer.valueOf(i16));
            d0Var.getClass();
            ah0.v.V(new com.tencent.mm.plugin.webview.core.w(d0Var));
            m2.e("MicroMsg.Preload.TmplWebViewManager", "remove preload when tmpl fail:" + i16 + ", " + d0Var.V(), null);
        }
        return oh5.f0.f319900a;
    }
}
