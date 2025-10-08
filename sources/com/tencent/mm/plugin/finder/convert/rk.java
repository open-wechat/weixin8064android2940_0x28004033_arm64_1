package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.q04;

/* loaded from: classes2.dex */
public final class rk extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f43950s;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Throwable {
        String nickname;
        String username;
        Throwable th6;
        Iterator it;
        ArrayList arrayList;
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.i1q);
        imageView.setImageResource(R.color.BW_97);
        q04 q04Var = (q04) ph5.n0.X(item.getFeedObject().getMediaList());
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (q04Var != null) {
            if (q04Var.getInteger(2) == 4) {
                p1Var.e().c(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), imageView, p1Var.h(oe2.o1.f319025d));
            } else {
                p1Var.e().c(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), imageView, p1Var.h(oe2.o1.f319025d));
            }
        }
        Throwable th7 = null;
        holder.itemView.setOnClickListener(null);
        List msgEventLikeList = item.getMsgEventLikeList();
        long id6 = item.getFeedObject().getId();
        String objectNonceId = item.getFeedObject().getObjectNonceId();
        com.tencent.mm.protobuf.g likeBuffer = item.getFeedObject().getFeedObject().getLikeBuffer();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLikeConvert", "onBindViewHolder name:" + item.getFeedObject().getNickName() + ", likeList size:" + msgEventLikeList.size() + ", jumpFeedId:" + id6, null);
        View viewN = holder.n(R.id.lkg);
        if (viewN != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLikeConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLikeConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(holder.n(R.id.f41552ge5));
            arrayList3.add(holder.n(R.id.ge7));
            arrayList3.add(holder.n(R.id.ge9));
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(holder.n(R.id.ge6));
            arrayList4.add(holder.n(R.id.ge8));
            arrayList4.add(holder.n(R.id.ge_));
            Iterator it5 = arrayList3.iterator();
            int i18 = 0;
            while (true) {
                if (it5.hasNext()) {
                    Object next = it5.next();
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        Throwable th8 = th7;
                        ph5.c0.p();
                        throw th8;
                    }
                    ImageView imageView2 = (ImageView) next;
                    if (imageView2 != null) {
                        if (i18 >= msgEventLikeList.size()) {
                            View view = (View) arrayList4.get(i18);
                            if (view != null) {
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(8);
                                Collections.reverse(arrayList5);
                                ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLikeConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view.setVisibility(((Integer) arrayList5.get(0)).intValue());
                                ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderLikeConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                            it = it5;
                            arrayList = arrayList4;
                        } else {
                            View view2 = (View) arrayList4.get(i18);
                            if (view2 == null) {
                                it = it5;
                                arrayList = arrayList4;
                            } else {
                                it = it5;
                                ArrayList arrayList6 = new ArrayList();
                                arrayList = arrayList4;
                                arrayList6.add(0);
                                Collections.reverse(arrayList6);
                                ie0.a.d(view2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLikeConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                                ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderLikeConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                            String headUrl = ((FinderCommentInfo) msgEventLikeList.get(i18)).getHeadUrl();
                            String str = headUrl != null ? headUrl : "";
                            if (kotlin.jvm.internal.o.b(((FinderCommentInfo) msgEventLikeList.get(i18)).getUsername(), nt0.w1.s())) {
                                x05.a.a(imageView2, nt0.w1.s());
                            } else {
                                th6 = null;
                                p1Var.a().c(new oe2.w(str, null, 2, null), imageView2, p1Var.h(oe2.o1.f319029h));
                            }
                        }
                        th6 = null;
                    } else {
                        th6 = th7;
                        it = it5;
                        arrayList = arrayList4;
                    }
                    it5 = it;
                    arrayList4 = arrayList;
                    th7 = th6;
                    i18 = i19;
                } else {
                    TextView textView = (TextView) holder.n(R.id.lkh);
                    Context context = holder.f20431e;
                    if (textView != null) {
                        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) ph5.n0.X(msgEventLikeList);
                        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        String strQ4 = dz0.pa.q4((dz0.pa) mVarC, (finderCommentInfo == null || (username = finderCommentInfo.getUsername()) == null) ? "" : username, (finderCommentInfo == null || (nickname = finderCommentInfo.getNickname()) == null) ? "" : nickname, false, 4, null);
                        ((w90.e) xVar).getClass();
                        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strQ4));
                    }
                    TextView textView2 = (TextView) holder.n(R.id.lke);
                    int msgEventFriendLikeCount = item.getMsgEventFriendLikeCount();
                    int msgEventIncCount = item.getMsgEventIncCount();
                    int i26 = msgEventFriendLikeCount - msgEventIncCount;
                    if (msgEventFriendLikeCount == 1) {
                        int dimension = (int) context.getResources().getDimension(R.dimen.f36506cn);
                        String string = context.getString(R.string.f47901f11);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        textView2.setText(j42.q0.i(string, context, '#', R.raw.icons_filled_channels_like_bold, R.color.FG_0, dimension, dimension));
                    } else if (msgEventFriendLikeCount > 3 || msgEventIncCount > 0) {
                        if (msgEventIncCount > 0) {
                            kotlin.jvm.internal.o.d(textView2);
                            n(i26, msgEventIncCount, holder, R.string.f47900f10, textView2);
                        } else {
                            textView2.setText(context.getString(R.string.f47900f10, String.valueOf(msgEventFriendLikeCount).toString()));
                        }
                    } else if (msgEventIncCount > 0) {
                        kotlin.jvm.internal.o.d(textView2);
                        n(i26, msgEventIncCount, holder, R.string.f47903f13, textView2);
                    } else {
                        textView2.setText(context.getString(R.string.f47903f13, String.valueOf(msgEventFriendLikeCount).toString()));
                    }
                    holder.itemView.setOnClickListener(new pk(holder, item, likeBuffer));
                }
            }
        }
        imageView.setOnClickListener(new qk(id6, objectNonceId, likeBuffer, holder, this));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.lkh);
        TextView textView2 = (TextView) holder.n(R.id.lke);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
    }

    public final void n(int i16, int i17, c75.s0 s0Var, int i18, TextView textView) {
        int i19;
        String str = i16 + " + " + i17;
        int length = str.length() - wk5.n0.H(str, '+', 0, false, 6, null);
        int dimension = (int) s0Var.f20431e.getResources().getDimension(R.dimen.f36506cn);
        Context context = s0Var.f20431e;
        String string = context.getString(i18, i16 + " + " + i17);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        CharSequence charSequenceI = j42.q0.i(string, context, '#', R.raw.icons_filled_channels_like_bold, R.color.FG_0, dimension, dimension);
        int iH = wk5.n0.H(charSequenceI, '+', 0, false, 6, null);
        if (iH <= 0 || (i19 = length + iH) >= ((SpannableString) charSequenceI).length()) {
            textView.setText(charSequenceI);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceI);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.f35373ac)), iH, i19, 17);
        textView.setText(spannableStringBuilder);
    }
}
