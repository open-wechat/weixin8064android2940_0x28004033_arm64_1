package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes10.dex */
public class rg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f138758d;

    /* renamed from: e */
    public final /* synthetic */ String f138759e;

    /* renamed from: f */
    public final /* synthetic */ sg f138760f;

    public rg(sg sgVar, int i16, String str) {
        this.f138760f = sgVar;
        this.f138758d = i16;
        this.f138759e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138760f.f138808a;
        luckyMoneyNewYearSendUIV2.f137760s2 = 1;
        luckyMoneyNewYearSendUIV2.f137739k2 = 4;
        if (!luckyMoneyNewYearSendUIV2.f137776x2.e()) {
            this.f138760f.f138808a.f137776x2.d();
        }
        int i16 = this.f138758d;
        if (i16 == 1 || i16 == 3) {
            this.f138760f.f138808a.T.f(false);
            tw4.u7.m(this.f138760f.f138808a.getContext(), this.f138760f.f138808a.getContext().getResources().getString(R.string.gl4));
        } else if (i16 == 2) {
            this.f138760f.f138808a.f137736i.postDelayed(new pg(this), 380L);
        } else {
            LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV22 = this.f138760f.f138808a;
            luckyMoneyNewYearSendUIV22.f137760s2 = 3;
            String str = this.f138759e;
            luckyMoneyNewYearSendUIV22.f137731e2 = str;
            hu0.m0 m0Var = luckyMoneyNewYearSendUIV22.f137772w2;
            String str2 = com.tencent.mm.plugin.luckymoney.model.r4.f136857a;
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_uploadVoice";
            lVar.field_fileType = 15;
            lVar.field_fullpath = str;
            lVar.field_mediaId = "VoiceData" + str;
            lVar.field_totalLen = com.tencent.mm.vfs.w6.l(lVar.field_fullpath);
            lVar.field_chattype = 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearLogic", "uploadVoiceFile %s %s %s", lVar.field_mediaId, lVar.field_fullpath, lVar.field_aesKey);
            if (((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).sa(lVar, new WeakReference(m0Var)) != null) {
                this.f138760f.f138808a.f137739k2 = 2;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "cdn upload fail", null);
                this.f138760f.f138808a.f137739k2 = 4;
            }
            LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV23 = this.f138760f.f138808a;
            luckyMoneyNewYearSendUIV23.Z6(13, luckyMoneyNewYearSendUIV23.N.getF138957r());
            List list = this.f138760f.f138808a.f137754q2;
            if (list == null || list.size() <= 0) {
                this.f138760f.f138808a.Y.setVisibility(8);
            } else {
                this.f138760f.f138808a.Y.setVisibility(0);
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            qg qgVar = new qg(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(qgVar, 500L, false);
        }
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV24 = this.f138760f.f138808a;
        luckyMoneyNewYearSendUIV24.f137762t1.setVisibility(8);
        luckyMoneyNewYearSendUIV24.f137762t1.n();
        this.f138760f.f138808a.h7();
    }
}
