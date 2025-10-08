package ne2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.mk0;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import tw4.u7;
import wq4.gz3;
import wq4.jo1;
import wq4.sn1;
import wq4.t02;
import zd2.j2;
import zd2.k2;
import zd2.v0;
import zd2.v6;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f310744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sn1 f310745e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, sn1 sn1Var) {
        super(1);
        this.f310744d = hVar;
        this.f310745e = sn1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        gz3 it = (gz3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("send gift: ");
        jo1 jo1Var = (jo1) it.getCustom(0);
        sb6.append(jo1Var != null ? jo1Var.getString(0) : null);
        sb6.append(" name: ");
        jo1 jo1Var2 = (jo1) it.getCustom(0);
        sb6.append(jo1Var2 != null ? jo1Var2.getString(8) : null);
        m2.j("WishAudiencePanelWidget", sb6.toString(), null);
        h hVar = this.f310744d;
        le2.c cVar = hVar.f310747n;
        jo1 jo1Var3 = (jo1) it.getCustom(0);
        if (jo1Var3 == null || (string = jo1Var3.getString(0)) == null) {
            string = "";
        }
        String string2 = this.f310745e.getString(6);
        String str = string2 != null ? string2 : "";
        mk0 mk0Var = (mk0) cVar;
        mk0Var.getClass();
        boolean zA4 = ((v0) mk0Var.P0(v0.class)).a4();
        t02 t02Var = (t02) ((v6) mk0Var.P0(v6.class)).f444273f.getValue();
        boolean z16 = t02Var != null ? t02Var.getBoolean(0) : false;
        m2.j("FinderLiveWishPanelPlug", "sendGift enableGiftSwitch: " + zA4 + " isEnableWish: " + z16, null);
        ViewGroup viewGroup = mk0Var.f3734d;
        if (!zA4) {
            u7.g(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dk_));
        } else if (z16) {
            aj0.c.e(mk0Var.f107450p, aj0.b.L1, null, 2, null);
            ((k2) mk0Var.P0(k2.class)).f443870m.postValue(new j2(string, str));
        } else {
            u7.g(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dka));
        }
        hVar.a();
        return f0.f319900a;
    }
}
