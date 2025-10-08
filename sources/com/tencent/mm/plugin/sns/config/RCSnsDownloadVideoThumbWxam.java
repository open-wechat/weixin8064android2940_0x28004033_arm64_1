package com.tencent.mm.plugin.sns.config;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/config/RCSnsDownloadVideoThumbWxam;", "Lur4/h;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RCSnsDownloadVideoThumbWxam extends h {
    @Override // ur4.g
    public String b() {
        SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        return "RepairerConfig_SnsDownloadVideoThumbWxam";
    }

    @Override // ur4.g
    public String c() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        return "\u670b\u53cb\u5708\u89c6\u9891\u4e0b\u8f7dwxam\u5c01\u9762";
    }

    @Override // ur4.g
    public Class e() {
        SnsMethodCalculate.markStartTimeMs("getParentGroup", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        SnsMethodCalculate.markEndTimeMs("getParentGroup", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        return RepairerGroupSnsNew.class;
    }

    @Override // ur4.d
    public Object h() {
        SnsMethodCalculate.markStartTimeMs("getDefaultValue", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        SnsMethodCalculate.markEndTimeMs("getDefaultValue", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        return 0;
    }

    @Override // ur4.d
    public String j() {
        SnsMethodCalculate.markStartTimeMs("getExptKey", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        SnsMethodCalculate.markEndTimeMs("getExptKey", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        return "clicfg_sns_video_thumb_wxam";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        SnsMethodCalculate.markStartTimeMs("getBottomSheetValueAliasList", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        List listK = c0.k("\u9ed8\u8ba4(x\u5b9e\u9a8c)", "\u4f7f\u7528", "\u4e0d\u4f7f\u7528");
        SnsMethodCalculate.markEndTimeMs("getBottomSheetValueAliasList", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        return listK;
    }

    @Override // ur4.h, ur4.c
    public List n() {
        SnsMethodCalculate.markStartTimeMs("getBottomSheetValueList", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        List listK = c0.k("1", "2", "3");
        SnsMethodCalculate.markEndTimeMs("getBottomSheetValueList", "com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam");
        return listK;
    }
}
