package ey2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPaySelectCardTypeUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.wallet_core.ui.z1;
import nt0.w1;
import wq4.gl3;

/* loaded from: classes4.dex */
public class r1 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gl3 f224577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f224578e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var, gl3 gl3Var) {
        super(false);
        this.f224578e = s1Var;
        this.f224577d = gl3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.HoneyPaySelectCardTypeUI", "card type clicked", null);
        s1 s1Var = this.f224578e;
        HoneyPaySelectCardTypeUI honeyPaySelectCardTypeUI = s1Var.f224587g;
        int i16 = HoneyPaySelectCardTypeUI.f133914m;
        honeyPaySelectCardTypeUI.getClass();
        HoneyPaySelectCardTypeUI honeyPaySelectCardTypeUI2 = s1Var.f224587g;
        honeyPaySelectCardTypeUI2.f133917i = this.f224577d.f400023h;
        honeyPaySelectCardTypeUI2.getClass();
        m2.j("MicroMsg.HoneyPaySelectCardTypeUI", "go to select contact", null);
        Intent intent = new Intent();
        intent.putExtra("list_attr", h5.g(16, 1, 2, 4, 16384));
        intent.putExtra("block_contact", w1.s());
        intent.putExtra("titile", honeyPaySelectCardTypeUI2.getString(R.string.fxp));
        oq4.l.v(honeyPaySelectCardTypeUI2, ".ui.contact.SelectContactUI", intent, 1);
    }
}
