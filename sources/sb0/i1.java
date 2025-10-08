package sb0;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f354319d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f354320e;

    /* renamed from: f */
    public final /* synthetic */ w1 f354321f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(String str, WeakReference weakReference, w1 w1Var) {
        super(0);
        this.f354319d = str;
        this.f354320e = weakReference;
        this.f354321f = w1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f354319d;
        g1 g1Var = new g1(str, this.f354320e);
        w1 w1Var = this.f354321f;
        ph5.h0.A(w1Var.f354394i, new h1(str));
        List list = w1Var.f354394i;
        ((ArrayList) list).add(g1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "addSubscribeLiteAppStoreListener, subscribeListeners: " + ((ArrayList) list).size() + ", " + str, null);
        return oh5.f0.f319900a;
    }
}
