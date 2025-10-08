package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostSelectPageActionStruct;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;

/* loaded from: classes10.dex */
public final class jb {
    public jb(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(Context context, Intent intent, String str, int i16, int i17, String str2, boolean z16, int i18) {
        String clickId;
        String postId;
        kotlin.jvm.internal.o.g(context, "context");
        float f16 = i17 / i16;
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        iw1.d0 d0Var = iw1.d0.clicfg_long_video_max_wh_rate;
        float fMa = ((oy1.e) e0Var).ma(d0Var, 3.0f);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "getLongVideoMaxRatio " + fMa, null);
        if (f16 <= fMa) {
            float fMa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(d0Var, 3.0f);
            float f17 = fMa2 >= 1.0f ? 1.0f / fMa2 : 0.33333334f;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "getLongVideoMinRatio " + f17, null);
            if (f16 >= f17) {
                if (!com.tencent.mm.vfs.w6.k(str)) {
                    return false;
                }
                Intent intent2 = new Intent();
                if (z16 && (context instanceof Activity)) {
                    intent2.putExtras(((Activity) context).getIntent());
                }
                intent2.putExtra("post_id", str2);
                intent2.putExtra("edit_id", rg0.j1.b().j() + '_' + System.currentTimeMillis());
                intent2.putExtra("postType", 4);
                intent2.putExtra("postMediaList", ph5.c0.d(str));
                intent2.putExtra("postTypeList", ph5.c0.d(4));
                intent2.putExtra("isLongVideoPost", true);
                fk2.k2 k2Var = fk2.k2.f230402a;
                k2Var.V(k2Var.i(context, i18, false));
                if (intent != null) {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ah(intent2, intent);
                    int intExtra = intent.getIntExtra("key_finder_post_sns_video_duration_ms", -1);
                    if (intExtra > 0 && intExtra < (a20.f118939a.S0() + 1) * 1000) {
                        intent2.putExtra("isLongVideoPost", false);
                    }
                }
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).de(context, intent2);
                fk2.g5 g5Var = fk2.g5.f230342a;
                FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
                String str3 = "";
                if (finderFeedReportObject == null || (clickId = finderFeedReportObject.getClickId()) == null) {
                    clickId = "";
                }
                FinderFeedReportObject finderFeedReportObject2 = fk2.k2.f230403b;
                if (finderFeedReportObject2 != null && (postId = finderFeedReportObject2.getPostId()) != null) {
                    str3 = postId;
                }
                long jC = nt0.kc.c() / 1000;
                FinderPostSelectPageActionStruct finderPostSelectPageActionStruct = new FinderPostSelectPageActionStruct();
                finderPostSelectPageActionStruct.f54711d = finderPostSelectPageActionStruct.b("ClickId", clickId, true);
                finderPostSelectPageActionStruct.f54712e = finderPostSelectPageActionStruct.b("PostId", str3, true);
                long j16 = 2;
                finderPostSelectPageActionStruct.f54713f = j16;
                finderPostSelectPageActionStruct.f54714g = jC;
                finderPostSelectPageActionStruct.f54715h = j16;
                finderPostSelectPageActionStruct.k();
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Dg(finderPostSelectPageActionStruct);
                return true;
            }
        }
        tw4.u7.makeText(context, R.string.evp, 0).show();
        return false;
    }
}
