package be3;

import com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import wq4.xy;
import wq4.yy;

/* loaded from: classes13.dex */
public final class a0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f14716a;

    /* renamed from: b */
    public final /* synthetic */ PalmPrintFrontUI f14717b;

    public a0(String str, PalmPrintFrontUI palmPrintFrontUI) {
        this.f14716a = str;
        this.f14717b = palmPrintFrontUI;
    }

    @Override // a65.a
    public Object call(Object obj) throws NoSuchAlgorithmException {
        byte[] bArrInitialProtobufBytes;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        ae3.t tVar = ae3.t.f2739a;
        String str = this.f14716a;
        Integer numValueOf = Integer.valueOf(fVar.f66521b);
        String str2 = fVar.f66522c;
        xy xyVar = (xy) fVar.f66523d;
        tVar.c("checkonlineopenpalmserviceauth", str, numValueOf, str2, (xyVar == null || (bArrInitialProtobufBytes = xyVar.initialProtobufBytes()) == null) ? null : Integer.valueOf(bArrInitialProtobufBytes.length));
        m2.j("MicroMsg.palmPrintFrontUI", "[doCheckServiceAuth] response : " + fVar, null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && fVar.f66523d != null) {
            m2.j("MicroMsg.palmPrintFrontUI", "[doCheckServiceAuth] success", null);
            yy yyVar = (yy) ((xy) fVar.f66523d).getCustom(1);
            PalmPrintFrontUI palmPrintFrontUI = this.f14717b;
            if (yyVar != null) {
                m2.j("MicroMsg.palmPrintFrontUI", "[doCheckServiceAuth] is_upload_bypass: " + yyVar.getBoolean(0) + ", sdk_config: " + yyVar.getString(1) + ", guide_popup_config: " + yyVar.getString(2), null);
                ae3.r rVar = ae3.s.f2735b;
                String string = yyVar.getString(1);
                if (string == null) {
                    string = "";
                }
                ae3.s.f2738e = string;
                palmPrintFrontUI.getIntent().putExtra("is_upload_bypass", yyVar.getBoolean(0));
                palmPrintFrontUI.getIntent().putExtra("guide_popup_config", yyVar.getString(2));
            }
            oq4.l.n(palmPrintFrontUI, "palm", ".ui.PalmPrintMainUI", palmPrintFrontUI.getIntent(), palmPrintFrontUI.f144065e);
        } else {
            m2.e("MicroMsg.palmPrintFrontUI", "[doCheckServiceAuth] failed", null);
            ae3.g gVar = ae3.g.f2712a;
            PalmPrintFrontUI palmPrintFrontUI2 = this.f14717b;
            int i16 = fVar.f66521b;
            if (i16 == 0) {
                i16 = 80020;
            }
            int i17 = i16;
            String str3 = fVar.f66522c;
            gVar.i(palmPrintFrontUI2, i17, !(str3 == null || str3.length() == 0) ? fVar.f66522c : "ERR_PALM_SERVER_CHECK_AUTH", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        }
        return oh5.f0.f319900a;
    }
}
