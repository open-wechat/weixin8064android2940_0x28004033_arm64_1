package nx0;

import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import ox0.i2;

/* loaded from: classes4.dex */
public final class i0 implements mx0.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PBool f315046a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f315047b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f315048c;

    public i0(PBool pBool, di5.l lVar, String str, String str2) {
        this.f315046a = pBool;
        this.f315047b = lVar;
        this.f315048c = str2;
    }

    @Override // mx0.w
    public void a(mx0.i0 i0Var) {
        String strBa;
        mx0.u uVar = i0Var != null ? i0Var.f307452d : null;
        di5.l lVar = this.f315047b;
        PBool pBool = this.f315046a;
        if (uVar == null) {
            pBool.value = false;
            m2.e("MicroMsg.OpenIMKefuContactCardContent", "kefuCard getShareCardMsgContent contact invalid", null);
            lVar.invoke(null);
            return;
        }
        g0 g0Var = (g0) uVar;
        String strNa = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(g0Var.field_openImAppId, g0Var.field_openImDescWordingId);
        if (g0Var.field_enterprise_auth_status == 2) {
            strBa = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ba(g0Var.field_openImAppId, "openim_desc_icon", mx0.a0.TYPE_URL, 1);
            kotlin.jvm.internal.o.f(strBa, "getAppIDString(...)");
        } else {
            strBa = "";
        }
        String str = String.format("<msg bigheadimgurl=\"%s\" smallheadimgurl=\"%s\" username=\"%s\" nickname=\"%s\" openimappid=\"%s\" openimdesc=\"%s\" openimdescicon=\"%s\"/>", Arrays.copyOf(new Object[]{x8.p(g0Var.field_bigHeadImg), x8.p(g0Var.field_smallHeadImg), x8.p(g0Var.field_username), x8.p(g0Var.field_nickname), x8.p(g0Var.field_openImAppId), x8.p(strNa), x8.p(strBa)}, 7));
        kotlin.jvm.internal.o.f(str, "format(...)");
        m2.j("MicroMsg.OpenIMKefuContactCardContent", "getShareCardMsgContent toSendUsername: %s, msgContent: %s", this.f315048c, str);
        lVar.invoke(str);
        pBool.value = true;
    }

    @Override // mx0.w
    public void b(String str) {
    }
}
