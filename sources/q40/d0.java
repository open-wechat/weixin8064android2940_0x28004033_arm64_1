package q40;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class d0 implements pp4.b0 {

    /* renamed from: a */
    public final /* synthetic */ g0 f332943a;

    /* renamed from: b */
    public final /* synthetic */ long f332944b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f332945c;

    public d0(g0 g0Var, long j16, di5.l lVar) {
        this.f332943a = g0Var;
        this.f332944b = j16;
        this.f332945c = lVar;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        kotlin.jvm.internal.o.d(iArr);
        boolean z16 = ((iArr.length == 0) ^ true) && iArr[0] == 0;
        g0 g0Var = this.f332943a;
        di5.l lVar = this.f332945c;
        if (z16) {
            g0Var.aa(this.f332944b, lVar);
        } else {
            lVar.invoke(Boolean.FALSE);
        }
        m2.j(g0Var.f332959d, "systemPermissionReqCallback: success=" + z16 + ", " + strArr.length + ", ", null);
    }
}
