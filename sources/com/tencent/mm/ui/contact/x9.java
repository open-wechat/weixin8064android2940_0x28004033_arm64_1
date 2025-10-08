package com.tencent.mm.ui.contact;

import java.io.ByteArrayOutputStream;
import nt0.kc;

/* loaded from: classes7.dex */
public class x9 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194301d;

    public x9(SelectContactUI selectContactUI) {
        this.f194301d = selectContactUI;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (i16 == -21005) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "ERR_CNDCOM_MEDIA_IS_UPLOADING cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
            return 0;
        }
        SelectContactUI selectContactUI = this.f194301d;
        if (gVar == null || gVar.field_retCode != 0) {
            if (gVar != null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SelectContactUI", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                int i17 = gVar.field_retCode;
                int i18 = SelectContactUI.f193611f2;
                selectContactUI.C7(i17, "cdn ret error", "");
                return 0;
            }
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "on process, cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                return 0;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SelectContactUI", "start error!; cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
            int i19 = SelectContactUI.f193611f2;
            selectContactUI.C7(0, "cdn start error", "");
            return 0;
        }
        na naVar = (na) selectContactUI.f193615c2.get(str);
        if (naVar == null || !naVar.f194108b) {
            selectContactUI.C1 = gVar;
            selectContactUI.f193632z1 = false;
        } else {
            selectContactUI.G1 = gVar;
            selectContactUI.D1 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "sceneResult.field_retCode == 0 cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s] result:%s", str, Integer.valueOf(i16), fVar, gVar, Boolean.valueOf(com.tencent.mm.vfs.w6.h(naVar.f194107a)));
        selectContactUI.B7();
        cp3.a aVarA = cp3.a.a();
        long jA = kc.a();
        long j16 = aVarA.f205214f;
        if (jA > j16) {
            aVarA.f205209a.f57454s = jA - j16;
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
