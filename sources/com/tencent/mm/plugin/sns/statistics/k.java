package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import pp2.f5;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a */
    public static final k f155107a = new k();

    public final void a(RecordConfigProvider recordConfigProvider) {
        SnsMethodCalculate.markStartTimeMs("addShowThirdJump", "com.tencent.mm.plugin.sns.statistics.RecordConfigProviderHelper");
        if (!((w6) ((f5) bv4.n0.c(f5.class))).Dg()) {
            m2.j("MicroMsg.RecordConfigProviderHelper", "[addShowThirdJump] return 1", null);
            SnsMethodCalculate.markEndTimeMs("addShowThirdJump", "com.tencent.mm.plugin.sns.statistics.RecordConfigProviderHelper");
            return;
        }
        w00.e eVar = (w00.e) bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.d(eVar);
        if (!w00.e.tb(eVar, false, 1, null)) {
            m2.j("MicroMsg.RecordConfigProviderHelper", "[addShowThirdJump] return 2", null);
            SnsMethodCalculate.markEndTimeMs("addShowThirdJump", "com.tencent.mm.plugin.sns.statistics.RecordConfigProviderHelper");
            return;
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.K6).getValue()).p()).intValue() == 1) {
            recordConfigProvider.M.putBoolean("KEY_SHOW_THIRD_JUMP", true);
            SnsMethodCalculate.markEndTimeMs("addShowThirdJump", "com.tencent.mm.plugin.sns.statistics.RecordConfigProviderHelper");
        } else {
            m2.j("MicroMsg.RecordConfigProviderHelper", "[addShowThirdJump] return 3", null);
            SnsMethodCalculate.markEndTimeMs("addShowThirdJump", "com.tencent.mm.plugin.sns.statistics.RecordConfigProviderHelper");
        }
    }

    public final RecordConfigProvider b(String filePath, String thumbPath, VideoTransPara videoParams, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getSnsRecordVideoConfigProvider", "com.tencent.mm.plugin.sns.statistics.RecordConfigProviderHelper");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        kotlin.jvm.internal.o.g(videoParams, "videoParams");
        RecordConfigProvider recordConfigProviderF = RecordConfigProvider.f(filePath, thumbPath, videoParams, i16, 2);
        videoParams.f66766t = 288;
        recordConfigProviderF.F = 2;
        d dVar = d.f155086a;
        recordConfigProviderF.f146469u = Boolean.valueOf(!dVar.h());
        recordConfigProviderF.M.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", i17);
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (w00.e.tb((w00.e) mVarC, false, 1, null)) {
            recordConfigProviderF.M.putBoolean("key_save_composition_info", true);
        }
        recordConfigProviderF.M.putBoolean("key_edit_enable_emoji_search", true);
        recordConfigProviderF.M.putBoolean("key_use_music_panel_v2", dVar.b());
        a(recordConfigProviderF);
        dVar.d(recordConfigProviderF);
        SnsMethodCalculate.markEndTimeMs("getSnsRecordVideoConfigProvider", "com.tencent.mm.plugin.sns.statistics.RecordConfigProviderHelper");
        return recordConfigProviderF;
    }
}
