package cv;

import com.tencent.mm.storage.d3;
import com.tencent.pigeon.biz_base.ContactInfo;
import nt0.y7;
import r53.i3;

/* loaded from: classes12.dex */
public final class s0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f206318a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f206319b;

    public s0(String str, di5.l lVar) {
        this.f206318a = str;
        this.f206319b = lVar;
    }

    @Override // nt0.y7
    public final void a(String retUsername, boolean z16) {
        kotlin.jvm.internal.o.g(retUsername, "retUsername");
        w0 w0Var = w0.f206343a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "flush contact callback, username: %s, success: %b", retUsername, Boolean.valueOf(z16));
        String str = this.f206318a;
        boolean zB = kotlin.jvm.internal.o.b(str, retUsername);
        di5.l lVar = this.f206319b;
        if (!zB || !z16) {
            String str2 = this.f206318a;
            Boolean bool = Boolean.FALSE;
            lVar.invoke(new ContactInfo(str2, null, bool, bool, 2, null));
            return;
        }
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
        if (d3VarN != null) {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            lVar.invoke(new ContactInfo(str, nt0.x1.c(str), Boolean.valueOf(d3VarN.u2()), Boolean.valueOf(d3VarN.z2())));
        } else {
            String str3 = this.f206318a;
            Boolean bool2 = Boolean.FALSE;
            lVar.invoke(new ContactInfo(str3, null, bool2, bool2, 2, null));
        }
    }
}
