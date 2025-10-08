package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.jp1;
import wq4.zn2;

/* loaded from: classes2.dex */
public final class tt extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b9j;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String nickname;
        LinkedList<FinderMedia> media;
        FinderMedia first;
        LinkedList<FinderMedia> media2;
        FinderMedia first2;
        LinkedList<FinderMedia> media3;
        FinderMedia first3;
        LinkedList<FinderMedia> media4;
        FinderMedia first4;
        String string;
        LinkedList list2;
        LinkedList list3;
        sf2.h1 item = (sf2.h1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        oe2.p1 p1Var = oe2.p1.f319052a;
        FinderObject finderObject = item.f355383d;
        if (!z16) {
            RoundLinearLayout roundLinearLayout = (RoundLinearLayout) holder.n(R.id.a9q);
            RoundLinearLayout roundLinearLayout2 = (RoundLinearLayout) holder.n(R.id.a9s);
            roundLinearLayout.setRadius(0.2f);
            roundLinearLayout2.setRadius(0.2f);
            ImageView imageView = (ImageView) holder.n(R.id.iak);
            ImageView imageView2 = (ImageView) holder.n(R.id.ial);
            roundLinearLayout2.setVisibility(0);
            zn2 snsShareInfo = finderObject.getSnsShareInfo();
            if (((snsShareInfo == null || (list3 = snsShareInfo.getList(3)) == null) ? 0 : list3.size()) <= 1) {
                roundLinearLayout2.setVisibility(8);
            }
            zn2 snsShareInfo2 = finderObject.getSnsShareInfo();
            if (snsShareInfo2 != null && (list2 = snsShareInfo2.getList(3)) != null) {
                FinderContact finderContact = (FinderContact) ph5.n0.X(list2);
                if (finderContact != null) {
                    fj0.d dVarI = p1Var.i();
                    oe2.w wVar = new oe2.w(finderContact.getHeadUrl(), null, 2, null);
                    kotlin.jvm.internal.o.d(imageView);
                    dVarI.c(wVar, imageView, p1Var.h(oe2.o1.f319032n));
                }
                FinderContact finderContact2 = (FinderContact) ph5.n0.Y(list2, 1);
                if (finderContact2 != null) {
                    fj0.d dVarI2 = p1Var.i();
                    oe2.w wVar2 = new oe2.w(finderContact2.getHeadUrl(), null, 2, null);
                    kotlin.jvm.internal.o.d(imageView2);
                    dVarI2.c(wVar2, imageView2, p1Var.h(oe2.o1.f319032n));
                }
            }
        }
        TextView textView = (TextView) holder.n(R.id.iam);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TextPaint paint = textView.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        FinderContact contact = finderObject.getContact();
        if (contact == null || (nickname = contact.getNickname()) == null) {
            nickname = "";
        }
        textView.setText(((dz0.d2) paVar).Ia(context, paint, nickname, 5));
        ((ImageView) holder.n(R.id.f40027a85)).setVisibility(8);
        FinderContact contact2 = finderObject.getContact();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        View viewN = holder.n(R.id.f40027a85);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        pp2.la.a(g1Var, (ImageView) viewN, contact2 != null ? contact2.getAuthInfo() : null, 0, 4, null);
        View viewN2 = holder.n(R.id.n9f);
        zn2 snsShareInfo3 = finderObject.getSnsShareInfo();
        if (viewN2 != null && snsShareInfo3 != null) {
            TextView textView2 = (TextView) viewN2;
            textView2.setVisibility(0);
            Context context2 = holder.f20431e;
            textView2.setTextSize(0, is4.a.h(context2, R.dimen.f36742ja));
            int integer = snsShareInfo3.getInteger(0);
            if (integer == 1) {
                if (snsShareInfo3.getInteger(1) > 2) {
                    string = context2.getString(R.string.f5j, "" + snsShareInfo3.getInteger(1));
                } else {
                    string = context2.getString(R.string.f46530yg);
                }
                textView2.setText(string);
            } else if (integer != 2) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(context2.getString(R.string.f5i, "" + snsShareInfo3.getInteger(2)));
            }
        }
        jp1 liveInfo = finderObject.getLiveInfo();
        int integer2 = liveInfo != null ? liveInfo.getInteger(2) : 2;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        String coverUrl = (objectDesc == null || (media4 = objectDesc.getMedia()) == null || (first4 = media4.getFirst()) == null) ? null : first4.getCoverUrl();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (coverUrl == null) {
            coverUrl = "";
        }
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        String cover_url_token = (objectDesc2 == null || (media3 = objectDesc2.getMedia()) == null || (first3 = media3.getFirst()) == null) ? null : first3.getCover_url_token();
        if (cover_url_token == null) {
            cover_url_token = "";
        }
        String strConcat = coverUrl.concat(cover_url_token);
        FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
        String thumbUrl = (objectDesc3 == null || (media2 = objectDesc3.getMedia()) == null || (first2 = media2.getFirst()) == null) ? null : first2.getThumbUrl();
        if (thumbUrl == null) {
            thumbUrl = "";
        }
        FinderObjectDesc objectDesc4 = finderObject.getObjectDesc();
        String thumb_url_token = (objectDesc4 == null || (media = objectDesc4.getMedia()) == null || (first = media.getFirst()) == null) ? null : first.getThumb_url_token();
        String strConcat2 = thumbUrl.concat(thumb_url_token != null ? thumb_url_token : "");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strConcat)) {
            strConcat = strConcat2;
        }
        StringBuilder sb6 = new StringBuilder("refreshMask liveId:");
        jp1 liveInfo2 = finderObject.getLiveInfo();
        sb6.append(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null);
        sb6.append(", liveStatus:");
        sb6.append(integer2);
        sb6.append(", showImageUrl:");
        sb6.append(strConcat);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListItemConvert", sb6.toString(), null);
        ((ImageView) holder.n(R.id.o6z)).setImageBitmap(null);
        if (integer2 == 1) {
            if (!z16) {
                gj0.c cVarA = p1Var.e().a(new oe2.z3(strConcat, f40.f119621e));
                cVarA.f247286e = new kj0.g(null, null, 3, null);
                cVarA.h(p1Var.h(oe2.o1.f319025d));
                View viewN3 = holder.n(R.id.o6z);
                kotlin.jvm.internal.o.f(viewN3, "getView(...)");
                cVarA.c((ImageView) viewN3);
            }
            View viewN4 = holder.n(R.id.exx);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN4, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderSnsLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderSnsLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        View viewN5 = holder.n(R.id.o6z);
        kotlin.jvm.internal.o.f(viewN5, "getView(...)");
        dz0.qa.ye((dz0.qa) mVarC, (ImageView) viewN5, strConcat, 0, 4, null);
        View viewN6 = holder.n(R.id.exx);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN6, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderSnsLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN6.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderSnsLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView3 = (TextView) holder.n(R.id.n9f);
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        float fMin = (Math.min(context.getResources().getDisplayMetrics().heightPixels, context.getResources().getDisplayMetrics().widthPixels) - is4.a.b(context, 16)) / 3.5f;
        if (fMin <= 0.0f) {
            fMin = context.getResources().getDimension(R.dimen.by);
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        layoutParams.width = (int) fMin;
        layoutParams.height = (int) ((4 * fMin) / 3);
        holder.itemView.setLayoutParams(layoutParams);
    }
}
