package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes9.dex */
public class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f158361d;

    public d6(f6 f6Var) {
        this.f158361d = f6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.MusicWidget$3");
        f6 f6Var = this.f158361d;
        if (3 == f6.o(f6Var).getType()) {
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            f6Var.f158520r = true;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            WXMusicObject wXMusicObject = (WXMusicObject) f6.o(f6Var).mediaObject;
            String str = !com.tencent.mm.sdk.platformtools.x8.K0(wXMusicObject.musicUrl) ? wXMusicObject.musicUrl : wXMusicObject.musicLowBandUrl;
            if (str == null) {
                str = "";
            }
            String str2 = !com.tencent.mm.sdk.platformtools.x8.K0(wXMusicObject.musicDataUrl) ? wXMusicObject.musicDataUrl : wXMusicObject.musicUrl;
            if (str2 == null) {
                str2 = "";
            }
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            String str3 = f6Var.f158515m;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                String str4 = System.currentTimeMillis() + "";
                SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.MusicWidget");
                f6Var.f158515m = str4;
                SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            }
            iv0.r rVar = new iv0.r();
            rVar.f272607d = 1;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            String str5 = f6Var.f158515m;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            rVar.f272608e = str5;
            rVar.f272609f = 0.0f;
            rVar.f272612i = "";
            rVar.f272618r = null;
            rVar.f272617q = null;
            rVar.f272610g = f6.o(f6Var).title;
            rVar.f272611h = f6.o(f6Var).description;
            rVar.f272616p = str;
            rVar.f272615o = str2;
            rVar.f272614n = str2;
            rVar.f272623w = "";
            com.tencent.mm.plugin.sns.model.l4.fa();
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            String str6 = f6Var.f158516n;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            rVar.f272620t = str6;
            iv0.m.i(rVar);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.MusicWidget$3");
    }
}
