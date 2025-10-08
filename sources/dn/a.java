package dn;

import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import ct4.r;
import ct4.t;
import ct4.z;
import ft4.k;
import kotlin.jvm.internal.o;
import lx.b;
import mx.e;

/* loaded from: classes7.dex */
public final class a extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @Override // ct4.t
    public void e() {
        r rVar = this.f206001a;
        z zVar = (z) rVar.f206000n.f233577g;
        zVar.getClass();
        Object obj = zVar.f().get("KeyAppMsgSubType");
        int iIntValue = obj instanceof Integer ? ((Number) obj).intValue() : 0;
        k kVar = rVar.f206000n;
        String strJ = ((z) kVar.f233577g).j("Common_ImageKey", "");
        String strJ2 = ((z) kVar.f233577g).j("Common_TargetPath", "");
        String strJ3 = ((z) kVar.f233577g).j("KeyFileMd5", "");
        m mVarC = n0.c(e.class);
        o.f(mVarC, "getService(...)");
        b bVarE3 = e.e3((e) mVarC, strJ2, iIntValue, strJ3, null, 8, null);
        m2.j("MicroMsg.C2CImageLoaderAppMsgCheckDupPPC", "onDestroy " + strJ + ' ' + bVarE3.f301238a + ' ' + bVarE3.f301239b, null);
    }
}
