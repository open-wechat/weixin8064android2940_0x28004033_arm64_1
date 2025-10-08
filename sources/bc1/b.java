package bc1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.appbrand.shortlink.cgi.WxaShortLinkInfo;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import oh5.f0;
import wq4.nz;

/* loaded from: classes4.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f14154a;

    public b(p pVar) {
        this.f14154a = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        nz nzVar = (nz) obj;
        int i16 = nzVar.BaseResponse.f403044d;
        p pVar = this.f14154a;
        if (i16 != 0) {
            m2.e("MicroMsg.CgiCheckWxaShortLink", "checkAsync cig fail. Ret[" + nzVar.BaseResponse.f403044d + "]  ErrMsg[" + nzVar.BaseResponse.f403045e + ']', null);
            pVar.invoke(Boolean.FALSE, null);
        } else {
            m2.j("MicroMsg.CgiCheckWxaShortLink", "checkAsync cig success.", null);
            Boolean bool = Boolean.TRUE;
            g gVar = nzVar.f406138d;
            String strH = gVar != null ? gVar.h(rv.f32703b) : null;
            String str = strH == null ? "" : strH;
            g gVar2 = nzVar.f406140f;
            String strH2 = gVar2 != null ? gVar2.h(rv.f32703b) : null;
            String str2 = strH2 == null ? "" : strH2;
            g gVar3 = nzVar.f406139e;
            String strH3 = gVar3 != null ? gVar3.h(rv.f32703b) : null;
            String str3 = strH3 == null ? "" : strH3;
            int i17 = nzVar.f406141g;
            int i18 = nzVar.f406142h;
            g gVar4 = nzVar.f406143i;
            String strI = gVar4 != null ? gVar4.i() : null;
            if (strI == null) {
                strI = "";
            }
            pVar.invoke(bool, new WxaShortLinkInfo(str, str2, str3, i17, i18, strI, ""));
        }
        return f0.f319900a;
    }
}
