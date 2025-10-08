package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class h4 implements dm.j {

    /* renamed from: e */
    public g4 f136684e;

    /* renamed from: f */
    public String f136685f;

    /* renamed from: d */
    public String f136683d = null;

    /* renamed from: g */
    public boolean f136686g = true;

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (gVar != null && this.f136683d.equals(str) && !x8.K0(gVar.field_fileId)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd: transfer success, sceneResult.field_retCode:" + gVar.field_retCode, null);
            if (i16 == 0 && gVar.field_retCode == 0) {
                if (this.f136686g) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd: transfer done, upload callback success", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd: transfer done, download callback success", null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd:transfer done, mediaid=%s, completeInfo=%s", str, gVar.toString());
                g4 g4Var = this.f136684e;
                if (g4Var != null) {
                    ((p0) g4Var).a(str, gVar, this.f136685f, true);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd: transfer done, fail", null);
                g4 g4Var2 = this.f136684e;
                if (g4Var2 != null) {
                    ((p0) g4Var2).a(str, gVar, this.f136685f, false);
                }
            }
        } else if (gVar != null && this.f136683d.equals(str) && gVar.field_retCode != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd: transfer done, fail, sceneResult.field_retCode:" + gVar.field_retCode, null);
            g4 g4Var3 = this.f136684e;
            if (g4Var3 != null) {
                ((p0) g4Var3).a(str, gVar, this.f136685f, false);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
