package hx3;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import pw3.x0;
import qo3.g;
import qo3.n;
import wq4.mv5;
import wq4.w66;
import z80.e;

/* loaded from: classes4.dex */
public final class a {
    public a(i iVar) {
    }

    public final void a(SnsInfo snsInfo, View view) {
        SnsMethodCalculate.markStartTimeMs("onDetailPageDescSpanBindView", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        o.g(snsInfo, "snsInfo");
        o.g(view, "view");
        w66 w66Var = new w66();
        w66Var.f413193e = 3;
        w66Var.f413194f = snsInfo.getUserName() + '#' + x0.t0(snsInfo.field_snsId);
        w66Var.f413195g = (long) snsInfo.field_createTime;
        w66Var.f413196h = 3;
        w66Var.f413197i = snsInfo.field_type;
        e eVar = (e) n0.c(e.class);
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        n nVarFa = ((y80.e) eVar).fa(context, 1);
        if (nVarFa != null) {
            ((g) nVarFa).b(String.valueOf(view.hashCode()), w66Var);
        }
        SnsMethodCalculate.markEndTimeMs("onDetailPageDescSpanBindView", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
    }

    public final void b(View view, mv5 comment) {
        SnsMethodCalculate.markStartTimeMs("onItemCommentSpanBindView", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        o.g(view, "view");
        o.g(comment, "comment");
        if (view instanceof SnsCommentCollapseLayout) {
            e eVar = (e) n0.c(e.class);
            SnsCommentCollapseLayout snsCommentCollapseLayout = (SnsCommentCollapseLayout) view;
            Context context = snsCommentCollapseLayout.getContext();
            o.f(context, "getContext(...)");
            n nVarFa = ((y80.e) eVar).fa(context, 1);
            if (nVarFa != null) {
                ((g) nVarFa).a("Comment_" + comment.hashCode(), String.valueOf(snsCommentCollapseLayout.getNormalCommentTv().hashCode()));
            }
            e eVar2 = (e) n0.c(e.class);
            Context context2 = snsCommentCollapseLayout.getContext();
            o.f(context2, "getContext(...)");
            n nVarFa2 = ((y80.e) eVar2).fa(context2, 1);
            if (nVarFa2 != null) {
                ((g) nVarFa2).a("Comment_" + comment.hashCode(), String.valueOf(snsCommentCollapseLayout.get2LineCommentTv().hashCode()));
            }
        } else if (view instanceof TextView) {
            e eVar3 = (e) n0.c(e.class);
            Context context3 = ((TextView) view).getContext();
            o.f(context3, "getContext(...)");
            n nVarFa3 = ((y80.e) eVar3).fa(context3, 1);
            if (nVarFa3 != null) {
                ((g) nVarFa3).a("Comment_" + comment.hashCode(), String.valueOf(view.hashCode()));
            }
            SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow");
            SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow");
            SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
            m2.j("MicroMsg.Sns.SnsTagSearchSpanClickReportFlow", "onItemCommentSpanBindView Comment_" + comment.hashCode() + ' ' + view.hashCode(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onItemCommentSpanBindView", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
    }

    public final void c(View view, int i16, vs struct) {
        SnsMethodCalculate.markStartTimeMs("onItemDescSpanBindView", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        o.g(view, "view");
        o.g(struct, "struct");
        View viewFindViewById = view.findViewById(i16);
        e eVar = (e) n0.c(e.class);
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        n nVarFa = ((y80.e) eVar).fa(context, 1);
        if (nVarFa != null) {
            ((g) nVarFa).a("Item_" + struct.f160842a.localid, String.valueOf(viewFindViewById.hashCode()));
        }
        SnsMethodCalculate.markEndTimeMs("onItemDescSpanBindView", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
    }
}
