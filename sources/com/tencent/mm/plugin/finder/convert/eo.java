package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.MentionEllipsizeTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.al2;
import wq4.z20;

/* loaded from: classes2.dex */
public final class eo extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.e3l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        String nickname;
        sf2.j3 item = (sf2.j3) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        MentionEllipsizeTextView mentionEllipsizeTextView = (MentionEllipsizeTextView) holder.n(R.id.jt2);
        gl.dd ddVar = item.f355358d;
        mentionEllipsizeTextView.setMention(ddVar);
        CharSequence f123717i = mentionEllipsizeTextView.getF123717i();
        if ((f123717i == null || f123717i.length() == 0) == true) {
            mentionEllipsizeTextView.setVisibility(8);
        } else {
            mentionEllipsizeTextView.setVisibility(0);
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_refContent);
        Context context = holder.f20431e;
        if (zK0) {
            View viewN = holder.n(R.id.lqv);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgDetailCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgDetailCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN2 = holder.n(R.id.lqv);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgDetailCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderMsgDetailCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_replayNickname)) {
                TextView textView = (TextView) holder.n(R.id.ju0);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str = ddVar.field_refContent;
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
            } else {
                TextView textView2 = (TextView) holder.n(R.id.ju0);
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String string = context.getString(R.string.epv, ddVar.field_replayNickname, ddVar.field_refContent);
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
            }
        }
        View viewN3 = holder.n(R.id.o78);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        ImageView imageView = (ImageView) viewN3;
        View viewN4 = holder.n(R.id.o48);
        kotlin.jvm.internal.o.f(viewN4, "getView(...)");
        TextView textView3 = (TextView) viewN4;
        textView3.setVisibility(8);
        String strM = ddVar.M();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strM)) {
            imageView.setVisibility(8);
            if (ddVar.field_mediaType == 1) {
                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                Context context2 = textView3.getContext();
                String str2 = ddVar.field_description;
                ((w90.e) xVar3).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str2));
                textView3.setVisibility(0);
            }
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(strM, f40.f119622f), imageView, p1Var.h(oe2.o1.f319035q));
            imageView.setVisibility(0);
        }
        View viewN5 = holder.n(R.id.jtg);
        if (viewN5 != null) {
            viewN5.setTag(R.id.e79, item.a());
            FinderContact finderContact = ddVar.field_authorContact;
            if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            viewN5.setTag(R.id.e5k, nickname);
            String str3 = ddVar.field_content;
            if (str3 == null) {
                str3 = "";
            }
            viewN5.setTag(R.id.e75, str3);
            String str4 = ddVar.field_refContent;
            if (str4 == null) {
                str4 = "";
            }
            viewN5.setTag(R.id.e77, str4);
            String str5 = ddVar.field_replayNickname;
            viewN5.setTag(R.id.e7f, str5 != null ? str5 : "");
        }
        String strN = com.tencent.mm.plugin.finder.assist.w2.n(context, ddVar.field_createTime * 1000);
        TextView textView4 = (TextView) holder.n(R.id.o7z);
        if (textView4 != null) {
            textView4.setVisibility(0);
            textView4.setText(strN);
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "finder_history_comment_item");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View view = holder.itemView;
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("commentid", ah0.v.t(ddVar.field_commentId));
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(ddVar.field_objectId));
        lVarArr[2] = new oh5.l("is_reply_comment", Integer.valueOf(!com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_refContent) ? 1 : 0));
        lVarArr[3] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[4] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        ((kq1.a) vVar).Xd(view, ph5.c1.j(lVarArr));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(holder.itemView, 40, 1, false);
        int i18 = ddVar.field_commentContentType;
        z20 z20Var = ddVar.field_commentContentInfo;
        boolean zY = ah0.v.y(ddVar.field_extFlag, 256);
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        finderMsgContract.b(holder, ddVar.field_commentId, ddVar.field_objectId, i18, z20Var, zY);
        finderMsgContract.c(holder, ddVar.field_commentId, ddVar.field_objectId, i18, z20Var, zY);
    }
}
