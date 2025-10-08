package uz4;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.x8;
import s00.u0;
import s00.x0;
import v52.g2;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class z implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f377339a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f377340b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f377341c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f377342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f377343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f377344f;

    public z(kotlin.jvm.internal.f0 f0Var, i iVar, String str, String str2, String str3, boolean z16) {
        this.f377339a = f0Var;
        this.f377340b = iVar;
        this.f377341c = str;
        this.f377342d = str2;
        this.f377343e = str3;
        this.f377344f = z16;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        boolean z16 = obj instanceof a21;
        a21 a21Var = z16 ? (a21) obj : null;
        jp1 jp1Var = a21Var != null ? (jp1) a21Var.getCustom(1) : null;
        this.f377339a.f292775d = i16;
        String str = this.f377342d;
        if (jp1Var == null) {
            i iVar = this.f377340b;
            String str2 = this.f377341c;
            boolean z17 = x8.f182599a;
            iVar.b(1, j16, str2, str == null ? "" : str, i16);
        } else {
            xb5.n nVarAd = ((v4) ((x0) n0.c(x0.class))).Ad(this.f377343e, jp1Var);
            i iVar2 = this.f377340b;
            String str3 = this.f377341c;
            boolean z18 = x8.f182599a;
            iVar2.c(2, j16, str3, str == null ? "" : str, nVarAd, jp1Var);
        }
        if (this.f377344f) {
            ((v4) ((x0) n0.c(x0.class))).getClass();
            g2.f378474a.b(z16 ? (a21) obj : null);
        }
    }
}
