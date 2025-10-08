package v52;

import android.content.Context;
import android.content.Intent;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class x4 implements s00.u0 {

    /* renamed from: a */
    public final /* synthetic */ y4 f378724a;

    /* renamed from: b */
    public final /* synthetic */ String f378725b;

    /* renamed from: c */
    public final /* synthetic */ String f378726c;

    /* renamed from: d */
    public final /* synthetic */ Intent f378727d;

    /* renamed from: e */
    public final /* synthetic */ Context f378728e;

    /* renamed from: f */
    public final /* synthetic */ long f378729f;

    /* renamed from: g */
    public final /* synthetic */ String f378730g;

    /* renamed from: h */
    public final /* synthetic */ String f378731h;

    public x4(y4 y4Var, String str, String str2, Intent intent, Context context, long j16, String str3, String str4) {
        this.f378724a = y4Var;
        this.f378725b = str;
        this.f378726c = str2;
        this.f378727d = intent;
        this.f378728e = context;
        this.f378729f = j16;
        this.f378730g = str3;
        this.f378731h = str4;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        a21 a21Var = obj instanceof a21 ? (a21) obj : null;
        jp1 jp1Var = a21Var != null ? (jp1) a21Var.getCustom(1) : null;
        String str = this.f378725b;
        y4 y4Var = this.f378724a;
        if (!y4Var.Ia(str, jp1Var)) {
            if (!(jp1Var != null && jp1Var.getInteger(2) == 2) || !y4Var.fa(3, jp1Var)) {
                com.tencent.mm.sdk.platformtools.m2.e(y4Var.f378758d, "enterFinderLiveReplayUI liveInfo:" + qd2.a.f335566a.y(jp1Var), null);
                return;
            }
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(this.f378726c);
        this.f378724a.da(jp1Var, this.f378727d, this.f378728e, this.f378729f, j16, this.f378725b, this.f378730g, this.f378731h);
    }
}
