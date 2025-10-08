package cg3;

import bu0.b1;
import bu0.e2;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.n9;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class v implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f23702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f23703e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NewBizInfoSettingUI f23704f;

    public v(NewBizInfoSettingUI newBizInfoSettingUI, boolean z16, String str) {
        this.f23704f = newBizInfoSettingUI;
        this.f23702d = z16;
        this.f23703e = str;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f23704f.f145133u;
    }

    @Override // nt0.n9
    public void c() {
        NewBizInfoSettingUI newBizInfoSettingUI = this.f23704f;
        r3 r3Var = newBizInfoSettingUI.f145132t;
        if (r3Var != null) {
            r3Var.dismiss();
            newBizInfoSettingUI.f145132t = null;
        }
        if (this.f23702d) {
            com.tencent.mm.storage.w wVarDa = ((b1) ((e2) n0.c(e2.class))).da();
            wVarDa.getClass();
            q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
            p3 p3Var = new p3(this.f23703e);
            p3Var.W1("officialaccounts");
            wVarDa.a(p3Var, q3VarGa);
        }
    }
}
