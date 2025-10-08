package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RingProgressView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.c30;
import wq4.e30;
import wq4.f30;
import wq4.p61;
import wq4.z20;

/* loaded from: classes2.dex */
public abstract class l1 extends c75.r {
    public static final /* synthetic */ String n(l1 l1Var) {
        l1Var.getClass();
        return "Finder.FinderCommentConvert";
    }

    public static final void o(l1 l1Var, c75.s0 s0Var, long j16, long j17, e30 e30Var, ViewGroup viewGroup, View view, View view2, View view3, boolean z16) {
        l1Var.getClass();
        ah0.v.V(new u0(z16, viewGroup, view2, view3, view, l1Var, s0Var, j16, j17, e30Var));
    }

    public final void A(c75.s0 holder, View commentContent) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(commentContent, "commentContent");
        sf2.y0 y0Var = (sf2.y0) holder.f20435i;
        ArrayList arrayList = y0Var != null ? y0Var.A : null;
        if (arrayList == null || arrayList.isEmpty()) {
            s65.a1.h(commentContent, null);
        } else {
            s65.a1.h(commentContent, new k1(holder));
        }
    }

    public final void B(Context context, View feedCommentLayout, View avatar, TextView nickNameTv, View view, TextView textView, TextView commentTime, View view2, TextView textView2, TextView textView3, View view3, View view4, TextView textView4, View view5, TextView textView5, TextView textView6, View view6) throws Resources.NotFoundException {
        int width;
        int width2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedCommentLayout, "feedCommentLayout");
        kotlin.jvm.internal.o.g(avatar, "avatar");
        kotlin.jvm.internal.o.g(nickNameTv, "nickNameTv");
        kotlin.jvm.internal.o.g(commentTime, "commentTime");
        if (feedCommentLayout.getWidth() > 0) {
            int iF = is4.a.f(context, R.dimen.bl);
            int width3 = feedCommentLayout.getWidth() - is4.a.f(context, R.dimen.cz);
            int width4 = avatar.getWidth();
            int width5 = (view == null || view.getVisibility() != 0) ? 0 : view.getWidth();
            int iQ = (view4 == null || view4.getVisibility() != 0 || textView4 == null || textView4.getVisibility() != 0) ? 0 : j42.a1.q(textView2, 0) + is4.a.f(context, R.dimen.d7) + view4.getPaddingLeft() + view4.getPaddingRight();
            View view7 = (View) (view2 != null ? view2.getParent() : null);
            if (view7 == null || view7.getVisibility() != 0 || view2 == null || view2.getVisibility() != 0) {
                width = 0;
            } else {
                width = view2.getWidth() + view7.getPaddingLeft() + view7.getPaddingRight();
                if (textView2 != null && textView2.getVisibility() == 0) {
                    width += j42.a1.q(textView2, iF);
                }
            }
            int iF2 = is4.a.f(context, R.dimen.db);
            if (width < iF2) {
                width = iF2;
            }
            View view8 = (View) (view3 != null ? view3.getParent() : null);
            if (view8 == null || view8.getVisibility() != 0 || textView3 == null || textView3.getVisibility() != 0) {
                width2 = 0;
            } else {
                width2 = textView3.getWidth() + view8.getPaddingLeft() + view8.getPaddingRight();
                if (textView2 != null && textView3.getVisibility() == 0) {
                    width2 += j42.a1.q(textView3, iF);
                }
            }
            int width6 = view5 != null ? view5.getWidth() : 0;
            int width7 = view6 != null ? view6.getWidth() : 0;
            int iQ2 = j42.a1.q(commentTime, iF);
            int iQ3 = j42.a1.q(textView, iF);
            int iQ4 = j42.a1.q(textView5, iF);
            int iQ5 = j42.a1.q(textView6, iF);
            int iO = j42.a1.o(nickNameTv);
            StringBuilder sb6 = new StringBuilder("minMax ");
            float f16 = iO * 2.5f;
            sb6.append(s65.x.b(context, f16));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
            int i16 = width3 - (((((((((((width4 + width5) + iQ4) + iQ5) + iQ2) + iQ3) + width) + iQ) + width6) + iO) + width2) + width7);
            int i17 = (int) f16;
            if (i16 < i17) {
                i16 = i17;
            }
            nickNameTv.setMaxWidth(i16);
        }
    }

    public final void C(c75.s0 holder, FinderItem finderItem, sf2.y0 item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.tew);
        WeImageView weImageView = (WeImageView) holder.n(R.id.tu0);
        if (!finderItem.isSelfFeed() || !item.f355659d.h1()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (!finderItem.isChosenComment()) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if ((item.f355659d.D0().getExtFlag() & 2) != 0) {
            kotlin.jvm.internal.o.d(weImageView);
            D(true, weImageView);
        } else {
            kotlin.jvm.internal.o.d(weImageView);
            D(false, weImageView);
        }
    }

    public final void D(boolean z16, WeImageView start) {
        kotlin.jvm.internal.o.g(start, "start");
        if (z16) {
            start.s(R.raw.star_filled, R.color.su);
        } else {
            start.s(R.raw.star_regular, R.color.adg);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(c75.s0 r22, sf2.y0 r23) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.l1.E(c75.s0, sf2.y0):void");
    }

    public final void F(c75.s0 holder, sf2.y0 commentItem) {
        ImageView imageView;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        RingProgressView ringProgressView = (RingProgressView) holder.n(R.id.smv);
        if (ringProgressView == null || (imageView = (ImageView) holder.n(R.id.c7_)) == null) {
            return;
        }
        if (commentItem.f355659d.field_state != 3) {
            ringProgressView.setVisibility(8);
            imageView.setForeground(null);
        } else {
            ringProgressView.setVisibility(0);
            ringProgressView.setProgress(commentItem.f355659d.f119981p1);
            imageView.setForeground(new ColorDrawable(holder.f20431e.getColor(R.color.BW_0_Alpha_0_5)));
        }
    }

    public final void p(View view, float f16, float f17) {
        view.clearAnimation();
        view.setTranslationX(f17);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "animateViewMove", "(Landroid/view/View;FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "animateViewMove", "(Landroid/view/View;FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.animate().translationX(0.0f).alpha(1.0f).setDuration(300L).setListener(new r0(view)).start();
    }

    public final void q(View maskView, sf2.y0 item, int i16, String tag) {
        kotlin.jvm.internal.o.g(maskView, "maskView");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(tag, "tag");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "blinkView, " + i16 + ", blink:" + item.f355674v + ", hasBlink:" + item.f355676x + " isBlinking:" + item.f355677y, null);
        if (!item.f355677y) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(maskView, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "blinkView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            maskView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(maskView, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "blinkView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!item.f355674v || item.f355676x || item.f355677y) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(tag, "begin blink animation " + i16 + ", duration:" + item.f355675w, null);
        item.f355676x = true;
        item.f355677y = true;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(maskView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "blinkView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        maskView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(maskView, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "blinkView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(maskView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "blinkView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        maskView.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(maskView, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "blinkView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ILjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        maskView.animate().alpha(0.0f).setDuration(1000L).setStartDelay(item.f355675w).setListener(new s0(maskView, item, tag, i16)).start();
    }

    public final void r(Context context, List labels, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(labels, "labels");
        if (labels.isEmpty()) {
            if (z16) {
                p61 p61Var = new p61();
                com.tencent.mm.plugin.finder.assist.c3 c3Var = com.tencent.mm.plugin.finder.assist.c3.f96574e;
                p61Var.set(1, 1);
                p61Var.set(0, "<_wc_custom_link_ color=\"Brand_100\" backgroundenabled=\"0\">" + context.getString(R.string.cpv) + "</_wc_custom_link_>");
                labels.add(p61Var);
                return;
            }
            if (z17) {
                p61 p61Var2 = new p61();
                com.tencent.mm.plugin.finder.assist.c3 c3Var2 = com.tencent.mm.plugin.finder.assist.c3.f96574e;
                p61Var2.set(1, 1);
                p61Var2.set(0, "<_wc_custom_link_ color=\"#C5984C\" backgroundenabled=\"0\">" + context.getString(R.string.cpt) + "</_wc_custom_link_>");
                labels.add(p61Var2);
            }
        }
    }

    public final int s(Context context, boolean z16, CommentDrawerContract.NPresenter presenter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        return z16 ? presenter.U() ? context.getResources().getColor(R.color.BW_90) : context.getResources().getColor(R.color.Red_100) : presenter.U() ? context.getResources().getColor(R.color.BW_90) : context.getResources().getColor(R.color.BW_0_Alpha_0_5);
    }

    public final void t(c75.s0 s0Var, long j16, long j17, e30 e30Var, boolean z16) {
        ImageView imageView;
        int i16;
        String string;
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.smu);
        View viewN = s0Var.n(R.id.t_7);
        View viewN2 = s0Var.n(R.id.t9u);
        View viewN3 = s0Var.n(R.id.t9v);
        ImageView imageView2 = (ImageView) s0Var.n(R.id.c7_);
        if (z16) {
            viewGroup.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            imageView = imageView2;
            i16 = 0;
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            imageView = imageView2;
            i16 = 0;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        g0Var.f292780d = 1L;
        String string2 = e30Var.getString(7);
        if (((string2 == null || string2.length() == 0) ? 1 : i16) != 0) {
            h0Var.f292782d = e30Var.getString(i16);
            string = e30Var.getString(1);
            g0Var.f292780d = 0L;
        } else {
            h0Var.f292782d = e30Var.getString(7);
            string = e30Var.getString(8);
        }
        String str = string;
        if (((Boolean) a20.f118939a.B().p()).booleanValue()) {
            h0Var.f292782d = "failedTest:" + ((String) h0Var.f292782d);
        }
        StringBuilder sb6 = new StringBuilder("loadCommentImage ");
        sb6.append((String) h0Var.f292782d);
        sb6.append(str == null ? "" : str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        StringBuilder sb7 = new StringBuilder();
        sb7.append((String) h0Var.f292782d);
        sb7.append(str != null ? str : "");
        gj0.c cVarA = m1Var.a(new oe2.z3(sb7.toString(), f40.f119622f));
        v0 v0Var = new v0(this, s0Var, j16, j17, e30Var, viewGroup, viewN, viewN2, viewN3);
        cVarA.getClass();
        cVarA.f247285d = v0Var;
        cVarA.f247291j = new w0(this, s0Var, j16, j17, e30Var, viewGroup, viewN, viewN2, viewN3, jCurrentTimeMillis, h0Var, str, g0Var);
        cVarA.f247290i = new x0(this, s0Var, j16, j17, e30Var, viewGroup, viewN, viewN2, viewN3);
        kotlin.jvm.internal.o.d(imageView);
        cVarA.b(imageView, z16);
    }

    public final void u(c75.s0 holder, sf2.y0 item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if ((item.f355659d.I0() & 32768) != 0) {
            holder.s(R.id.sbl, 0);
        } else {
            holder.s(R.id.sbl, 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(ViewGroup viewGroup, FinderItem finderItem, c75.s0 s0Var, sf2.y0 y0Var, Object obj, boolean z16) throws Resources.NotFoundException {
        int i16;
        int i17;
        f30 friend_recommend_list = y0Var.f355659d.D0().getFriend_recommend_list();
        LinkedList list = friend_recommend_list != null ? friend_recommend_list.getList(0) : null;
        int i18 = 8;
        if ((list == null || list.isEmpty()) == true) {
            viewGroup.setVisibility(8);
            viewGroup.setOnClickListener(null);
            return;
        }
        TextView textView = (TextView) s0Var.n(R.id.t70);
        if (textView == null) {
            return;
        }
        int visibility = viewGroup.getVisibility();
        Context context = s0Var.f20431e;
        if (visibility == 8 && kotlin.jvm.internal.o.b(obj, 3)) {
            viewGroup.clearAnimation();
            viewGroup.setAlpha(0.0f);
            viewGroup.setTranslationY(-is4.a.h(context, R.dimen.cz));
            viewGroup.animate().alpha(1.0f).translationY(0.0f).setDuration(300L).setListener(new y0(viewGroup)).start();
        }
        viewGroup.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        g4.w1 w1Var = new g4.w1(viewGroup);
        while (w1Var.hasNext()) {
            View view = (View) w1Var.next();
            if (view instanceof ImageView) {
                arrayList.add(view);
            }
        }
        int i19 = 0;
        int i26 = 0;
        for (Object obj2 : arrayList) {
            int i27 = i19 + 1;
            if (i19 < 0) {
                ph5.c0.p();
                throw null;
            }
            ImageView imageView = (ImageView) obj2;
            if (i19 >= list.size()) {
                ((ImageView) arrayList.get(i19)).setVisibility(i18);
            } else {
                ((ImageView) arrayList.get(i19)).setVisibility(0);
                i26++;
                String string = ((c30) list.get(i19)).getString(0);
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da(imageView, string, true);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "[setLikeAvatar] " + i19 + ", " + string, null);
            }
            i19 = i27;
            i18 = 8;
        }
        c30 c30Var = (c30) ph5.n0.i0(list);
        String string2 = c30Var != null ? c30Var.getString(0) : null;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(string2, true);
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String strS0 = d3VarN.S0();
        ((o53.a) u0Var).getClass();
        String strD = nt0.x1.d(string2, strS0);
        StringBuilder sb6 = new StringBuilder();
        kotlin.jvm.internal.o.d(strD);
        sb6.append(j42.q0.e(strD, 6));
        sb6.append(' ');
        String string3 = sb6.toString();
        TextView textView2 = (TextView) s0Var.n(R.id.t6y);
        if (list.size() == 1) {
            String string4 = textView2.getResources().getString(R.string.d1r);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            Context context2 = textView2.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            textView2.setText(j42.q0.i(string4, context2, '#', R.raw.icons_outlined_like, R.color.Brand_100, (int) textView2.getTextSize(), (int) textView2.getTextSize()));
            viewGroup.setTag(R.id.svj, textView2.getContext().getString(R.string.ngu));
            i16 = i26;
        } else {
            i16 = i26;
            String strH = com.tencent.mm.plugin.finder.assist.w2.h(list.size());
            String string5 = textView2.getContext().getString(R.string.f10, strH);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            Context context3 = textView2.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            textView2.setText(j42.q0.i(string5, context3, '#', R.raw.icons_outlined_like, R.color.Brand_100, (int) textView2.getTextSize(), (int) textView2.getTextSize()));
            viewGroup.setTag(R.id.svj, textView2.getContext().getString(R.string.nrl, strH));
        }
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z17 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i28 = pgVarA.f196354a;
        if (!z17 && i28 > (i17 = pgVarA.f196355b)) {
            i28 = i17;
        }
        int iF = i28 - (y0Var.h() == 2 ? is4.a.f(context, R.dimen.by) : is4.a.f(context, R.dimen.bo));
        float fMeasureText = textView2.getPaint().measureText(textView2.getText().toString());
        float f16 = i16 * is4.a.f(context, R.dimen.d1);
        float f17 = iF;
        if (textView.getPaint().measureText(string3) + fMeasureText + f16 > f17) {
            string3 = j42.q0.e(strD, 3) + ' ';
            if (textView.getPaint().measureText(string3) + fMeasureText + f16 > f17) {
                string3 = "";
            }
        }
        textView.setText(string3);
        viewGroup.setTag(R.id.svk, string3);
        viewGroup.setOnClickListener(new z0(this, list, s0Var, finderItem));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(viewGroup, "friend_recommend_comment");
        aVar.xd(viewGroup, 40, 1, false);
        aVar.Xd(viewGroup, ph5.c1.k(new oh5.l("comment_id", ah0.v.t(y0Var.getItemId())), new oh5.l("feed_id", ah0.v.t(y0Var.f355659d.field_feedId)), new oh5.l("is_my_recommend_comment", Integer.valueOf(z16 ? 1 : 0)), new oh5.l("friend_recommend_cnt", Integer.valueOf(y0Var.f355659d.P0()))));
    }

    public final boolean w(sf2.y0 item, FinderItem feed, boolean z16, boolean z17, c75.s0 holder, CommentDrawerContract.NPresenter presenter, Object obj) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        View viewN = holder.n(R.id.teu);
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.t6z);
        View viewN2 = holder.n(R.id.iht);
        boolean zContains = presenter.p().contains(Long.valueOf(item.getItemId()));
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zE = j42.s.e(context);
        boolean zG = sf2.g0.g(item, zContains, z16, z17, false);
        if (!zG || zE) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/plugin/finder/storage/FinderItem;ZZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;Ljava/lang/Object;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/plugin/finder/storage/FinderItem;ZZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;Ljava/lang/Object;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!zE || !zG) {
                viewGroup.setVisibility(8);
                return false;
            }
            kotlin.jvm.internal.o.d(viewGroup);
            v(viewGroup, feed, holder, item, obj, z16);
            return false;
        }
        if (!zContains) {
            presenter.p().add(Long.valueOf(item.getItemId()));
        }
        if (viewN.getVisibility() == 8 && kotlin.jvm.internal.o.b(obj, 2)) {
            kotlin.jvm.internal.o.d(viewN2);
            p(viewN2, 0.0f, viewN2.getWidth());
            p(viewN, 0.0f, viewN2.getWidth());
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/plugin/finder/storage/FinderItem;ZZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;Ljava/lang/Object;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/plugin/finder/storage/FinderItem;ZZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;Ljava/lang/Object;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iS = s(context, z16, presenter);
        if (j42.k.g(presenter.i0().getUserName())) {
            viewN.setPadding(viewN.getPaddingLeft(), viewN.getPaddingTop(), context.getResources().getDimensionPixelOffset(R.dimen.bl), viewN.getPaddingBottom());
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.lo4);
        TextView textView = (TextView) holder.n(R.id.tr7);
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        if (layoutParams != null) {
            int iH = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.cn);
            layoutParams.width = iH;
            layoutParams.height = iH;
        }
        weImageView.setIconColor(iS);
        weImageView.setImageResource(z16 ? R.raw.icons_filled_like : R.raw.icons_outlined_like);
        textView.setTextColor(iS);
        if (z16) {
            textView.setText(R.string.ngu);
        } else {
            textView.setText(R.string.ngr);
        }
        if (z16 && kotlin.jvm.internal.o.b(obj, 3)) {
            kotlin.jvm.internal.o.d(viewN2);
            p(viewN2, 1.0f, is4.a.h(context, R.dimen.dv));
        }
        viewN.setOnClickListener(new a1(presenter, item, z16, weImageView));
        viewN.post(new b1(obj, z17, this, holder, viewN));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(viewN, "recommend_comment_button");
        aVar.xd(viewN, 40, 1, false);
        aVar.Xd(viewN, ph5.c1.k(new oh5.l("comment_id", ah0.v.t(item.getItemId())), new oh5.l("feed_id", ah0.v.t(item.f355659d.field_feedId)), new oh5.l("is_my_like_comment", Integer.valueOf(z17 ? 1 : 0)), new oh5.l("recommend_type", Integer.valueOf(!z16 ? 1 : 0)), new oh5.l("friend_recommend_cnt", Integer.valueOf(item.f355659d.P0()))));
        kotlin.jvm.internal.o.d(viewGroup);
        v(viewGroup, feed, holder, item, obj, z16);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(c75.s0 r9, sf2.y0 r10, android.widget.ImageView r11) {
        /*
            r8 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "authView"
            kotlin.jvm.internal.o.g(r11, r0)
            com.tencent.mm.plugin.finder.storage.ld0 r0 = r10.f355659d
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r0 = r0.D0()
            com.tencent.mm.protocal.protobuf.FinderContact r0 = r0.getAuthor_contact()
            r1 = 0
            if (r0 == 0) goto L21
            com.tencent.mm.protocal.protobuf.FinderAuthInfo r0 = r0.getAuthInfo()
            goto L22
        L21:
            r0 = r1
        L22:
            android.content.Context r9 = r9.f20431e
            if (r0 != 0) goto L4d
            com.tencent.mm.plugin.finder.storage.ld0 r2 = r10.f355659d
            java.lang.String r2 = r2.e1()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r9, r3)
            java.lang.String r3 = np2.c.e(r9)
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            if (r2 == 0) goto L4d
            b32.g r0 = b32.h.f11556a
            com.tencent.mm.plugin.finder.storage.ld0 r2 = r10.f355659d
            java.lang.String r2 = r2.e1()
            b32.s1 r0 = r0.b(r2)
            if (r0 == 0) goto L4b
            com.tencent.mm.protocal.protobuf.FinderAuthInfo r1 = r0.field_authInfo
        L4b:
            r4 = r1
            goto L4e
        L4d:
            r4 = r0
        L4e:
            r0 = 0
            if (r4 == 0) goto L56
            int r1 = r4.getAuthIconType()
            goto L57
        L56:
            r1 = r0
        L57:
            java.lang.Class<pp2.f5> r2 = pp2.f5.class
            bv4.m r2 = bv4.n0.c(r2)
            pp2.f5 r2 = (pp2.f5) r2
            r2.getClass()
            b32.g1 r2 = b32.g1.f11555a
            r5 = 0
            r6 = 4
            r7 = 0
            r3 = r11
            pp2.la.a(r2, r3, r4, r5, r6, r7)
            r2 = 1
            if (r1 == r2) goto L92
            r2 = 2
            if (r1 == r2) goto L8e
            com.tencent.mm.plugin.finder.storage.ld0 r10 = r10.f355659d
            boolean r10 = r10.i1()
            if (r10 == 0) goto L95
            r11.setVisibility(r0)
            r10 = 2131100027(0x7f06017b, float:1.7812424E38)
            int r10 = is4.a.d(r9, r10)
            r0 = 2131691200(0x7f0f06c0, float:1.9011465E38)
            android.graphics.drawable.Drawable r9 = com.tencent.mm.ui.gk.e(r9, r0, r10)
            r11.setImageDrawable(r9)
            goto L95
        L8e:
            r11.setVisibility(r0)
            goto L95
        L92:
            r11.setVisibility(r0)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.l1.x(c75.s0, sf2.y0, android.widget.ImageView):void");
    }

    public final void y(c75.s0 holder, sf2.y0 commentItem, CommentDrawerContract.NPresenter presenter) {
        String md52;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.smp);
        FinderEmojiView finderEmojiView = (FinderEmojiView) holder.n(R.id.smm);
        if (commentItem.f355659d.F0() != 1 || commentItem.f355670r == null) {
            finderEmojiView.setOnClickListener(null);
            finderEmojiView.setOnLongClickListener(null);
            viewGroup.setVisibility(8);
            finderEmojiView.setEmojiInfo(null);
            finderEmojiView.setStatusListener(null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("setCommentEmoji ");
        IEmojiInfo iEmojiInfo = commentItem.f355670r;
        sb6.append(iEmojiInfo != null ? iEmojiInfo.getMd5() : null);
        sb6.append(' ');
        sb6.append(finderEmojiView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(finderEmojiView, "comment_big_sticker");
        boolean z16 = false;
        aVar.xd(finderEmojiView, 40, 1, false);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(commentItem.f355659d.field_feedId));
        lVarArr[1] = new oh5.l("comment_id", ah0.v.t(commentItem.f355659d.y0()));
        IEmojiInfo iEmojiInfo2 = commentItem.f355670r;
        lVarArr[2] = new oh5.l("pid", iEmojiInfo2 != null ? iEmojiInfo2.getGroupId() : null);
        IEmojiInfo iEmojiInfo3 = commentItem.f355670r;
        lVarArr[3] = new oh5.l("emoticon_activityid", iEmojiInfo3 != null ? iEmojiInfo3.Q() : null);
        IEmojiInfo iEmojiInfo4 = commentItem.f355670r;
        lVarArr[4] = new oh5.l("emoticon_designerid", iEmojiInfo4 != null ? iEmojiInfo4.j1() : null);
        IEmojiInfo iEmojiInfo5 = commentItem.f355670r;
        lVarArr[5] = new oh5.l("emoticon_md5", iEmojiInfo5 != null ? iEmojiInfo5.getMd5() : null);
        aVar.Xd(finderEmojiView, ph5.c1.j(lVarArr));
        viewGroup.setVisibility(0);
        if (((Boolean) a20.f118939a.B().p()).booleanValue()) {
            IEmojiInfo iEmojiInfo6 = commentItem.f355670r;
            if (iEmojiInfo6 != null && (md52 = iEmojiInfo6.getMd5()) != null && !wk5.i0.w(md52, "failedTest", false)) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.feature.emoji.api.n6 n6Var = (com.tencent.mm.feature.emoji.api.n6) bv4.n0.c(com.tencent.mm.feature.emoji.api.n6.class);
                StringBuilder sb7 = new StringBuilder("failedTest:");
                IEmojiInfo iEmojiInfo7 = commentItem.f355670r;
                sb7.append(iEmojiInfo7 != null ? iEmojiInfo7.getMd5() : null);
                commentItem.f355670r = ((com.tencent.mm.feature.emoji.l2) n6Var).fa(sb7.toString(), null);
            }
        }
        IEmojiInfo emojiInfo = finderEmojiView.getEmojiInfo();
        String md53 = emojiInfo != null ? emojiInfo.getMd5() : null;
        IEmojiInfo iEmojiInfo8 = commentItem.f355670r;
        if (!kotlin.jvm.internal.o.b(md53, iEmojiInfo8 != null ? iEmojiInfo8.getMd5() : null) || (finderEmojiView.getStatusListener() == null && finderEmojiView.getStatus() != 1)) {
            finderEmojiView.setEmojiInfo(commentItem.f355670r);
            finderEmojiView.requestLayout();
        }
        ViewGroup viewGroup2 = (ViewGroup) holder.n(R.id.smq);
        View viewN = holder.n(R.id.ddp);
        View viewN2 = holder.n(R.id.stb);
        View viewN3 = holder.n(R.id.stc);
        finderEmojiView.setDownloadListener(new c1(commentItem));
        finderEmojiView.setStatusListener(new d1(commentItem, viewGroup2, viewN, viewN2, viewN3, this));
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119324za).getValue()).p()).booleanValue()) {
            finderEmojiView.setOnClickListener(new e1(this, commentItem, finderEmojiView, holder));
        }
        finderEmojiView.setOnLongClickListener(new i1(this, commentItem, finderEmojiView, holder, presenter));
    }

    public final void z(c75.s0 holder, sf2.y0 commentItem, Object obj, CommentDrawerContract.NPresenter presenter) throws Resources.NotFoundException {
        e30 e30Var;
        LinkedList list;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.smt);
        if (viewGroup == null) {
            return;
        }
        ImageView imageView = (ImageView) holder.n(R.id.c7_);
        z20 z20VarE0 = commentItem.f355659d.E0();
        e30 e30Var2 = (z20VarE0 == null || (list = z20VarE0.getList(1)) == null) ? null : (e30) ph5.n0.X(list);
        if (commentItem.f355659d.r1() || commentItem.f355659d.F0() != 2 || e30Var2 == null) {
            viewGroup.setOnClickListener(null);
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        viewGroup.setAlpha(1.0f);
        Context context = holder.f20431e;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.c0);
        int iMin = Math.min(e30Var2.getInteger(2), e30Var2.getInteger(3));
        float fMax = iMin == 0 ? 1.0f : Math.max(e30Var2.getInteger(2), e30Var2.getInteger(3)) / iMin;
        if (fMax > 1.3333334f) {
            fMax = 1.3333334f;
        }
        if (e30Var2.getInteger(3) > e30Var2.getInteger(2)) {
            viewGroup.getLayoutParams().width = dimensionPixelSize;
            viewGroup.getLayoutParams().height = (int) (dimensionPixelSize * fMax);
        } else {
            viewGroup.getLayoutParams().width = (int) (dimensionPixelSize * fMax);
            viewGroup.getLayoutParams().height = dimensionPixelSize;
        }
        LinkedList linkedListV0 = commentItem.f355659d.V0();
        String string = (linkedListV0 == null || (e30Var = (e30) ph5.n0.X(linkedListV0)) == null) ? null : e30Var.getString(0);
        if (string == null || string.length() == 0) {
            t(holder, commentItem.f355659d.y0(), commentItem.f355659d.field_feedId, e30Var2, !kotlin.jvm.internal.o.b(obj, 6));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "use localImage", null);
            ((ViewGroup) holder.n(R.id.smu)).setVisibility(8);
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            gj0.c cVarD = m1Var.d(new oe2.z3(string, f40.f119622f));
            kotlin.jvm.internal.o.d(imageView);
            cVarD.b(imageView, !kotlin.jvm.internal.o.b(obj, 5));
        }
        viewGroup.setOnClickListener(new j1(presenter, commentItem));
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(viewGroup, "image_comment");
        aVar.xd(viewGroup, 40, 1, false);
        aVar.Xd(viewGroup, ph5.c1.k(new oh5.l("comment_scene", Integer.valueOf(presenter.getCommentScene())), new oh5.l("comment_id", ah0.v.t(commentItem.f355659d.y0())), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("feed_id", ah0.v.t(commentItem.f355659d.field_feedId))));
        F(holder, commentItem);
    }
}
