package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.view.MentionEllipsizeTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.al2;
import wq4.z20;

/* loaded from: classes2.dex */
public final class wn extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final xn f99193h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f99194i;

    /* renamed from: m, reason: collision with root package name */
    public final di5.p f99195m;

    /* renamed from: n, reason: collision with root package name */
    public final String f99196n;

    public /* synthetic */ wn(xn xnVar, di5.l lVar, di5.p pVar, int i16, kotlin.jvm.internal.i iVar) {
        this(xnVar, (i16 & 2) != 0 ? null : lVar, (i16 & 4) != 0 ? null : pVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    @Override // com.tencent.mm.plugin.finder.convert.Cdo, com.tencent.mm.plugin.finder.convert.ov
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r19, sf2.j3 r20, int r21, int r22, boolean r23, java.util.List r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 750
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.wn.h(c75.s0, sf2.j3, int, int, boolean, java.util.List):void");
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) throws Resources.NotFoundException {
        String nickname;
        sf2.j3 item = (sf2.j3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        gl.dd ddVar = item.f355358d;
        oe2.w wVar = new oe2.w(ddVar.field_headUrl, null, 2, null);
        StringBuilder sb6 = new StringBuilder("username ");
        String str = ddVar.field_username;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(" nickname ");
        String str2 = ddVar.field_nickname;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(" url ");
        String str3 = ddVar.field_headUrl;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(" flag ");
        sb6.append(ddVar.field_extFlag);
        sb6.append(" content ");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.G1(ddVar.field_content));
        sb6.append(" id ");
        sb6.append(ddVar.field_id);
        sb6.append(" time ");
        sb6.append(ddVar.field_createTime);
        com.tencent.mm.sdk.platformtools.m2.j(this.f99196n, sb6.toString(), null);
        int i17 = ddVar.field_extFlag;
        int i18 = i17 & 2;
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (i18 == 0 && (i17 & 1) == 0) {
            fj0.d dVarL = p1Var.l();
            View viewN = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            dVarL.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319033o));
        } else {
            fj0.d dVarA = p1Var.a();
            View viewN2 = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN2, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN2, p1Var.h(oe2.o1.f319029h));
        }
        int i19 = ddVar.field_commentContentType;
        z20 z20Var = ddVar.field_commentContentInfo;
        boolean zY = ah0.v.y(ddVar.field_extFlag, 256);
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        finderMsgContract.b(holder, ddVar.field_commentId, ddVar.field_objectId, i19, z20Var, zY);
        finderMsgContract.c(holder, ddVar.field_commentId, ddVar.field_objectId, i19, z20Var, zY);
        MentionEllipsizeTextView mentionEllipsizeTextView = (MentionEllipsizeTextView) holder.n(R.id.f42362jt2);
        mentionEllipsizeTextView.setMention(ddVar);
        CharSequence f123717i = mentionEllipsizeTextView.getF123717i();
        if (f123717i == null || f123717i.length() == 0) {
            mentionEllipsizeTextView.setVisibility(8);
        } else {
            mentionEllipsizeTextView.setVisibility(0);
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_refContent);
        Context context = holder.f20431e;
        if (zK0) {
            View viewN3 = holder.n(R.id.lqv);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN3, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgCommentNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgComment;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderMsgCommentNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgComment;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN4 = holder.n(R.id.lqv);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgCommentNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgComment;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderMsgCommentNewConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgComment;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (com.tencent.mm.sdk.platformtools.x8.K0(ddVar.field_replayNickname)) {
                TextView textView = (TextView) holder.n(R.id.f42366ju0);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str4 = ddVar.field_refContent;
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str4));
            } else {
                TextView textView2 = (TextView) holder.n(R.id.f42366ju0);
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String string = context.getString(R.string.epv, ddVar.field_replayNickname, ddVar.field_refContent);
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
            }
        }
        View viewN5 = holder.n(R.id.o78);
        kotlin.jvm.internal.o.f(viewN5, "getView(...)");
        View viewN6 = holder.n(R.id.o48);
        kotlin.jvm.internal.o.f(viewN6, "getView(...)");
        A(ddVar, (ImageView) viewN5, (TextView) viewN6);
        View viewN7 = holder.n(R.id.jtg);
        if (viewN7 != null) {
            viewN7.setTag(R.id.e79, item.a());
            FinderContact finderContact = ddVar.field_authorContact;
            if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            viewN7.setTag(R.id.e5k, nickname);
            String str5 = ddVar.field_content;
            if (str5 == null) {
                str5 = "";
            }
            viewN7.setTag(R.id.f40985e75, str5);
            String str6 = ddVar.field_refContent;
            if (str6 == null) {
                str6 = "";
            }
            viewN7.setTag(R.id.e77, str6);
            String str7 = ddVar.field_replayNickname;
            viewN7.setTag(R.id.e7f, str7 != null ? str7 : "");
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(holder.itemView, "message_center_comment_tab_comment_item");
        aVar.xd(holder.itemView, 40, 1, false);
        aVar.Xd(holder.itemView, ph5.c1.k(new oh5.l("account_finder_username", np2.c.e(context)), new oh5.l("feed_id", ah0.v.t(ddVar.field_objectId)), new oh5.l("comment_id", ah0.v.t(ddVar.field_commentId)), new oh5.l("comment_content_type", Integer.valueOf(ddVar.field_commentContentType)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5)))));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn(xn data, di5.l lVar, di5.p pVar) {
        super(R.layout.b3k, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f99193h = data;
        this.f99194i = lVar;
        this.f99195m = pVar;
        this.f99196n = "Finder.FinderMsgCommentConvert";
    }
}
