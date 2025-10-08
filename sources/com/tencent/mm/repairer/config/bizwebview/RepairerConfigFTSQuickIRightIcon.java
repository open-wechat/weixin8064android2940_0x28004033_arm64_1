package com.tencent.mm.repairer.config.bizwebview;

import com.tencent.mm.repairer.group.RepairerGroupBizWebView;
import com.tencent.mm.sdk.platformtools.z;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/bizwebview/RepairerConfigFTSQuickIRightIcon;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigFTSQuickIRightIcon extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FTSQuickIRightIcon";
    }

    @Override // ur4.g
    public String c() {
        return "\u6253\u5f00\u7f51\u9875\u53f3\u4e0a\u89d2\u641c\u4e00\u641c\u5feb\u6377\u5165\u53e3-\u5168\u7f51\u9875\u6253\u5f00";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupBizWebView.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        boolean z16 = true;
        if (!(i16 == 788529167 || i16 == 788529166) && !c.a()) {
            z16 = false;
        }
        return Integer.valueOf(z16 ? 2 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_biz_webview_fts_quick_right_icon_open";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u542f\u7528", "\u542f\u7528\uff0c\u5e76\u4e14\u53ef\u4ee5\u9884\u8f7d");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
