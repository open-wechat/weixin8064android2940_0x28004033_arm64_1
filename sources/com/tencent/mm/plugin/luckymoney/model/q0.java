package com.tencent.mm.plugin.luckymoney.model;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.C2CNYPredownloadImgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class q0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f136841d;

    public q0() {
        super(0);
        this.f136841d = new ArrayList();
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String strO;
        C2CNYPredownloadImgEvent c2CNYPredownloadImgEvent = (C2CNYPredownloadImgEvent) iEvent;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:callback() acc not ready!", null);
        } else if (c2CNYPredownloadImgEvent instanceof C2CNYPredownloadImgEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:callback() receive C2CNYPredownloadImgEvent event!", null);
            rg0.j1.i();
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_NEWYEAR_HONGBAO_IMAGE_PRESTRAIN_FLAG_INT_SYNC, 1)).intValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "prestrainFlag:" + iIntValue, null);
            if (iIntValue == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:prestrainFlag is 0, do nothing!", null);
            } else {
                dl.n1 n1Var = c2CNYPredownloadImgEvent.f51369g;
                String str = n1Var.f213639a;
                String str2 = n1Var.f213640b;
                int i16 = n1Var.f213641c;
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || i16 <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:c2c new year msg image param is invalid!", null);
                } else if (com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                    ArrayList arrayList = this.f136841d;
                    if (arrayList.contains(str)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:imageid is exist!, do nothing!  imageid:" + str, null);
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        HashMap map = z4.f137047a;
                        if (x8.K0(str) || !rg0.j1.a()) {
                            strO = "";
                        } else {
                            rg0.j1.i();
                            r6 r6Var = new r6(String.format("%s/%s/", rg0.j1.u().e(), "LuckyMoney"));
                            if (!r6Var.m() || !r6Var.w()) {
                                r6Var.H();
                            }
                            strO = new r6(r6Var, str).o();
                        }
                        sb6.append(strO);
                        sb6.append(".temp");
                        String string = sb6.toString();
                        z7 z7VarA = z7.a(string);
                        String str3 = z7VarA.f199965f;
                        if (str3 != null) {
                            String strK = e8.k(str3, false, false);
                            if (!str3.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:imagePath file is exist! not download it!", null);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:callback() imagePath:" + string + " is not exist!", null);
                            arrayList.add(str);
                            h4 h4Var = new h4();
                            p0 p0Var = new p0(this);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd: downloadImage. imageId:%s", str);
                            h4Var.f136686g = false;
                            String strB = hu0.x1.b("NewYearImg", System.currentTimeMillis(), nt0.w1.h().h1(), "");
                            String str4 = strB != null ? strB : "";
                            h4Var.f136683d = str4;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd: downloadImage. client id:%s", str4);
                            h4Var.f136685f = string;
                            h4Var.f136684e = p0Var;
                            dm.l lVar = new dm.l();
                            lVar.f214947d = "task_LuckyMoneyNewYearImageUploader_2";
                            lVar.f214948e = false;
                            lVar.f214949f = h4Var;
                            lVar.field_fullpath = string;
                            lVar.field_mediaId = h4Var.f136683d;
                            lVar.field_fileId = str;
                            lVar.field_aesKey = str2;
                            lVar.field_totalLen = i16;
                            lVar.field_fileType = 5;
                            lVar.field_priority = 2;
                            lVar.field_needStorage = false;
                            lVar.field_isStreamMedia = false;
                            lVar.field_appType = 0;
                            lVar.field_bzScene = 0;
                            if (!((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar)) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearImageUploader", "ljd: cdntra addSendTask failed. imageId:%s", str);
                            }
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:is not wifi network, do nothing!", null);
                }
            }
        }
        return false;
    }
}
