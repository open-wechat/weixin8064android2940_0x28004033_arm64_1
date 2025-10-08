package sb0;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w1 f354347d;

    /* renamed from: e */
    public final /* synthetic */ String f354348e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(w1 w1Var, String str) {
        super(0);
        this.f354347d = w1Var;
        this.f354348e = str;
    }

    @Override // di5.a
    public Object invoke() {
        w1 w1Var = this.f354347d;
        List list = w1Var.f354394i;
        String str = this.f354348e;
        ph5.h0.A(list, new m1(str));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "delSubscribeLiteAppStoreListener, subscribeListeners: " + ((ArrayList) w1Var.f354394i).size() + ", " + str, null);
        return oh5.f0.f319900a;
    }
}
