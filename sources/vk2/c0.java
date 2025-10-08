package vk2;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.u7;
import wq4.fu1;
import wq4.ms0;
import wq4.ns0;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ms0 f383724e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(l1 l1Var, ms0 ms0Var) {
        super(3);
        this.f383723d = l1Var;
        this.f383724e = ms0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        String string;
        com.tencent.mm.plugin.finder.live.plugin.i iVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errmsg = (String) obj2;
        fu1 resp = (fu1) obj3;
        kotlin.jvm.internal.o.g(errmsg, "errmsg");
        kotlin.jvm.internal.o.g(resp, "resp");
        l1 l1Var = this.f383723d;
        l1Var.getClass();
        ms0 ms0Var = this.f383724e;
        if (ms0Var.getByteString(1) != null) {
            ns0 ns0Var = (ns0) resp.getCustom(1);
            if (zBooleanValue && ns0Var != null && ns0Var.getInteger(1) == 0) {
                uk2.h1 h1Var = l1Var.f383836w;
                if (h1Var != null && (iVar = h1Var.f373700h) != null) {
                    aj0.b bVar = aj0.b.f3740b2;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", true);
                    iVar.M0(bVar, bundle);
                }
            } else {
                String string2 = a3.f181960a.getResources().getString(R.string.e7a);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                switch (ms0Var.getInteger(0)) {
                    case 101:
                        string = a3.f181960a.getResources().getString(R.string.eeh);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        break;
                    case 102:
                        string = a3.f181960a.getResources().getString(R.string.edq);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        break;
                    case 103:
                        string = a3.f181960a.getResources().getString(R.string.ees);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        break;
                    default:
                        string = "";
                        break;
                }
                u7.makeText(a3.f181960a, string2.concat(string), 0).show();
            }
        }
        return oh5.f0.f319900a;
    }
}
