package com.tencent.mm.repairer.config.biztimeline;

import com.tencent.mm.repairer.group.RepairerGroupBizTimeline;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/biztimeline/RepairerConfigBizServiceComplaintShortcut;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigBizServiceComplaintShortcut extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_BizTemplateComplaintShortCut";
    }

    @Override // ur4.g
    public String c() {
        return "\u4e0b\u6389\u300e\u670d\u52a1\u53f7\u6295\u8bc9\u81ea\u52a8\u622a\u56fe\u300f\u529f\u80fd";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupBizTimeline.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_biz_template_complaint_shortcut_block";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u542f\u7528\u6b64\u529f\u80fd", "\u4e0b\u6389\u6b64\u529f\u80fd");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1");
    }
}
