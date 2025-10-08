package com.tencent.mm.wallet_core.model;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public abstract class y0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: q */
    public static final String f200668q = a3.f181964e.getString(R.string.l0g);

    /* renamed from: g */
    public String f200672g;

    /* renamed from: h */
    public String f200673h;

    /* renamed from: n */
    public com.tencent.mm.modelbase.o f200676n;

    /* renamed from: o */
    public com.tencent.mm.modelbase.u0 f200677o;

    /* renamed from: p */
    public WeakReference f200678p;

    /* renamed from: d */
    public int f200669d = 0;

    /* renamed from: e */
    public int f200670e = 0;

    /* renamed from: f */
    public int f200671f = 0;

    /* renamed from: i */
    public boolean f200674i = true;

    /* renamed from: m */
    public boolean f200675m = false;

    public abstract void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr);

    public abstract void L(com.tencent.mm.network.v0 v0Var);

    public y0 M(x0 x0Var) {
        if (this.f200675m) {
            x0Var.a(this.f200669d, this.f200670e, this.f200672g, this);
        }
        return this;
    }

    public void N(MMActivity mMActivity) {
        this.f200678p = new WeakReference(mMActivity);
    }

    public boolean O() {
        return true;
    }

    public boolean P() {
        return true;
    }

    public boolean Q() {
        return this instanceof fp1.e;
    }

    public y0 R(x0 x0Var) {
        if (!this.f200674i && !this.f200675m) {
            x0Var.a(this.f200669d, this.f200670e, this.f200672g, this);
        }
        return this;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f200677o = u0Var;
        nh5.a.d("rr can't be null!", this.f200676n);
        com.tencent.mm.wallet_core.ui.b0.g(this.f200676n.f66623d);
        if (this.f200676n.getNewDNSBusinessType() == 0) {
            this.f200676n.setNewDNSBusinessType(2);
        }
        return dispatch(sVar, this.f200676n, this);
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        MMActivity mMActivity;
        if (i17 == 0 && i18 == 0) {
            this.f200674i = false;
        }
        if (!this.f200674i) {
            L(v0Var);
            if (this.f200671f != 0) {
                this.f200675m = true;
            }
        }
        this.f200669d = i18;
        this.f200670e = i17;
        this.f200672g = str;
        m2.j("MicroMsg.NetSceneNewPayBase", "errType: %s, errCode: %s, errMsg: %s, retCode: %s, retMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str, Integer.valueOf(this.f200671f), this.f200673h);
        K(i16, i17, i18, str, v0Var, bArr);
        v0Var.getType();
        WeakReference weakReference = this.f200678p;
        if (weakReference == null || (mMActivity = (MMActivity) weakReference.get()) == null) {
            return;
        }
        if (this.f200674i) {
            m2.s("MicroMsg.NetSceneNewPayBase", "show net error alert", null);
            tw4.e1.F(mMActivity, f200668q, null, false, new v0(this, mMActivity));
            return;
        }
        if (!this.f200675m || x8.K0(this.f200673h)) {
            return;
        }
        if (Q()) {
            m2.s("MicroMsg.NetSceneNewPayBase", "show resp error toast", null);
            co.a.makeText(mMActivity, this.f200673h, 1).show();
        } else if (P()) {
            m2.s("MicroMsg.NetSceneNewPayBase", "show resp error alert", null);
            tw4.e1.D(mMActivity, this.f200673h, null, mMActivity.getResources().getString(R.string.krn), false, new w0(this, mMActivity));
        }
    }
}
