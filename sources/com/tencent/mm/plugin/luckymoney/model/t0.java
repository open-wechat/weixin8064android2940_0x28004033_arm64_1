package com.tencent.mm.plugin.luckymoney.model;

import android.text.TextUtils;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class t0 implements hu0.m0 {

    /* renamed from: a */
    public final /* synthetic */ u0 f136899a;

    public t0(u0 u0Var) {
        this.f136899a = u0Var;
    }

    @Override // hu0.m0
    public void a(hu0.j1 j1Var) {
        dm.l lVar = j1Var.f264996d;
        String str = (lVar == null || TextUtils.isEmpty(lVar.field_fullpath)) ? "" : lVar.field_fullpath;
        hu0.i1 i1Var = hu0.i1.f264967f;
        hu0.i1 i1Var2 = j1Var.f264993a;
        if (i1Var2 != i1Var) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "voice download fullPath: %s %s %s", str, i1Var2, Integer.valueOf(j1Var.f264995c));
        }
        int iOrdinal = i1Var2.ordinal();
        u0 u0Var = this.f136899a;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (j1Var.f264998f == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "OnDownloadCallbackSuccess, but getSceneResult is null", null);
                    u0.b(u0Var, str);
                    return;
                }
                long jL = w6.l(str);
                if (jL >= u0Var.f136913d) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "OnDownloadCallbackSuccess", null);
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "OnDownloadCallbackSuccess, but realLength:%s < voiceFileLength:%s, need to delete", Long.valueOf(jL), Long.valueOf(u0Var.f136913d));
                    w6.h(str);
                    return;
                }
            }
            if (iOrdinal == 2) {
                dm.f fVar = j1Var.f264997e;
                if (fVar != null) {
                    long j16 = fVar.field_finishedLength;
                    long j17 = j1Var.f264997e.field_toltalLength;
                    return;
                }
                return;
            }
            if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 10) {
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "cdn download error", null);
        u0.b(u0Var, str);
    }
}
