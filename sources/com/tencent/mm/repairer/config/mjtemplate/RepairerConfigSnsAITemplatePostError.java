package com.tencent.mm.repairer.config.mjtemplate;

import com.tencent.mm.repairer.group.RepairerGroupMJTemplate;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjtemplate/RepairerConfigSnsAITemplatePostError;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigSnsAITemplatePostError extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_SnsAITemplatePostError";
    }

    @Override // ur4.g
    public String c() {
        return "\u76f8\u518cAI\u6a21\u7248\u5f3a\u5236\u9519\u8bef";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJTemplate.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_sns_maas_mj_ai_template_post_error";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u5173\u95ed", "\u672c\u5730\u9519\u8bef", "\u5728\u7ebf\u9519\u8bef");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1", "2");
    }
}
