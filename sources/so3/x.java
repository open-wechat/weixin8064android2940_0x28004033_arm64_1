package so3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import gl.t9;

/* loaded from: classes6.dex */
public final class x implements qo3.q {

    /* renamed from: a */
    public final /* synthetic */ String f357765a;

    /* renamed from: b */
    public final /* synthetic */ int f357766b;

    public x(String str, int i16) {
        this.f357765a = str;
        this.f357766b = i16;
    }

    @Override // qo3.q
    public void a(int i16, boolean z16, t9 t9Var, com.tencent.mm.protobuf.f fVar) {
        m2.j("MicroMsg.SecRecoveryDataService", "postReportByTextStatusEditActivity onActionDone " + i16 + ' ' + z16 + ' ', null);
        r4.H("recovery_storage").A("recovery_data_id", this.f357765a);
        r4.H("recovery_storage").x("recovery_data_type", this.f357766b);
    }
}
