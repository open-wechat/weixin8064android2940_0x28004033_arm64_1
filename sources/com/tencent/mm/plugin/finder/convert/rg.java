package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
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

/* loaded from: classes2.dex */
public final class rg extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f98753e;

    public rg(int i16) {
        this.f98753e = i16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.ahw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String headUrl;
        String nickname;
        int i18;
        rg rgVar;
        LinkedList<FinderMedia> media;
        sf2.h1 item = (sf2.h1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        FinderObject finderObject = item.f355383d;
        FinderContact contact = finderObject.getContact();
        if (contact == null || (headUrl = contact.getHeadUrl()) == null) {
            headUrl = "";
        }
        oe2.w wVar = new oe2.w(headUrl, null, 2, null);
        View viewN = holder.n(R.id.iaj);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319029h));
        TextView textView = (TextView) holder.n(R.id.iam);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TextPaint paint = ((TextView) holder.n(R.id.iam)).getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        FinderContact contact2 = finderObject.getContact();
        if (contact2 == null || (nickname = contact2.getNickname()) == null) {
            nickname = "";
        }
        textView.setText(((dz0.d2) paVar).Ia(context, paint, nickname, 5));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        View viewN2 = holder.n(R.id.f40027a85);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        ImageView imageView = (ImageView) viewN2;
        FinderContact contact3 = finderObject.getContact();
        pp2.la.a(g1Var, imageView, contact3 != null ? contact3.getAuthInfo() : null, 0, 4, null);
        jp1 liveInfo = finderObject.getLiveInfo();
        int integer = liveInfo != null ? liveInfo.getInteger(2) : 2;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        FinderMedia finderMedia = (objectDesc == null || (media = objectDesc.getMedia()) == null) ? null : (FinderMedia) ph5.n0.X(media);
        if (finderMedia == null) {
            StringBuilder sb6 = new StringBuilder();
            jp1 liveInfo2 = finderObject.getLiveInfo();
            sb6.append(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null);
            sb6.append(" firstMedia is empty");
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListItemConvert", sb6.toString(), null);
        }
        String coverUrl = finderMedia != null ? finderMedia.getCoverUrl() : null;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (coverUrl == null) {
            coverUrl = "";
        }
        String cover_url_token = finderMedia != null ? finderMedia.getCover_url_token() : null;
        if (cover_url_token == null) {
            cover_url_token = "";
        }
        String strConcat = coverUrl.concat(cover_url_token);
        String thumbUrl = finderMedia != null ? finderMedia.getThumbUrl() : null;
        if (thumbUrl == null) {
            thumbUrl = "";
        }
        String thumb_url_token = finderMedia != null ? finderMedia.getThumb_url_token() : null;
        if (thumb_url_token == null) {
            thumb_url_token = "";
        }
        String strConcat2 = thumbUrl.concat(thumb_url_token);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strConcat)) {
            strConcat = strConcat2;
        }
        ((ImageView) holder.n(R.id.o6z)).setImageBitmap(null);
        if (integer == 1) {
            gj0.c cVarA = p1Var.e().a(new oe2.z3(strConcat, f40.f119621e));
            cVarA.f247286e = new kj0.g(null, null, 3, null);
            cVarA.h(p1Var.h(oe2.o1.f319025d));
            View viewN3 = holder.n(R.id.o6z);
            kotlin.jvm.internal.o.f(viewN3, "getView(...)");
            cVarA.c((ImageView) viewN3);
            View viewN4 = holder.n(R.id.ffc);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN4, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN5 = holder.n(R.id.exx);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rgVar = this;
            i18 = 1;
        } else {
            bv4.m mVarC = bv4.n0.c(dz0.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.qa qaVar = (dz0.qa) mVarC;
            View viewN6 = holder.n(R.id.o6z);
            kotlin.jvm.internal.o.f(viewN6, "getView(...)");
            ImageView imageView2 = (ImageView) viewN6;
            i18 = 1;
            dz0.qa.ye(qaVar, imageView2, strConcat, 0, 4, null);
            View viewN7 = holder.n(R.id.ffc);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN7, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN7.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN8 = holder.n(R.id.exx);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN8, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN8.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN8, "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListItemConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLiveListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rgVar = this;
        }
        int i19 = rgVar.f98753e;
        if (i19 == 2) {
            StringBuilder sb7 = new StringBuilder("bindLbsConfig recommendReason is empty:");
            String recommendReason = finderObject.getRecommendReason();
            sb7.append((recommendReason == null || recommendReason.length() == 0) ? i18 : 0);
            sb7.append(",recommendReasonType:");
            sb7.append(finderObject.getRecommendReasonType());
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListItemConvert", sb7.toString(), null);
            String recommendReason2 = finderObject.getRecommendReason();
            if (((recommendReason2 == null || recommendReason2.length() == 0) ? i18 : 0) == 0) {
                LinearLayout linearLayout = (LinearLayout) holder.n(R.id.cgz);
                ImageView imageView3 = (ImageView) holder.n(R.id.chb);
                TextView textView2 = (TextView) holder.n(R.id.f40571ci4);
                String recommendReason3 = finderObject.getRecommendReason();
                textView2.setText(recommendReason3 != null ? recommendReason3 : "");
                textView2.setVisibility(0);
                int recommendReasonType = finderObject.getRecommendReasonType();
                if (recommendReasonType != i18) {
                    switch (recommendReasonType) {
                        case 9:
                            linearLayout.setVisibility(0);
                            imageView3.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_me, context.getResources().getColor(R.color.f35393an)));
                            imageView3.setVisibility(0);
                            break;
                        case 10:
                            linearLayout.setVisibility(0);
                            imageView3.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_topic, context.getResources().getColor(R.color.f35393an)));
                            imageView3.setVisibility(0);
                            break;
                        case 11:
                            linearLayout.setVisibility(0);
                            imageView3.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_sight, context.getResources().getColor(R.color.f35393an)));
                            imageView3.setVisibility(0);
                            break;
                        case 12:
                            linearLayout.setVisibility(0);
                            imageView3.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_filled_fire, context.getResources().getColor(R.color.f35393an)));
                            imageView3.setVisibility(0);
                            break;
                        case 13:
                            linearLayout.setVisibility(0);
                            imageView3.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_food, context.getResources().getColor(R.color.f35393an)));
                            imageView3.setVisibility(0);
                            break;
                        default:
                            linearLayout.setVisibility(8);
                            imageView3.setVisibility(8);
                            textView2.setVisibility(8);
                            break;
                    }
                } else {
                    linearLayout.setVisibility(0);
                    imageView3.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_location, context.getResources().getColor(R.color.f35393an)));
                    imageView3.setVisibility(0);
                }
            }
        } else if (i19 == i18) {
            ((LinearLayout) holder.n(R.id.cgz)).setVisibility(8);
            TextView textView3 = (TextView) holder.n(R.id.ger);
            textView3.setTextSize(i18, 10.0f);
            String recommendReason4 = finderObject.getRecommendReason();
            if (((recommendReason4 == null || recommendReason4.length() == 0) ? i18 : 0) != 0) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                textView3.setText(finderObject.getRecommendReason());
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListItemConvert", "bindFriendConfig item:" + item, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListItemConvert", "[updateLiveList]onBindViewHolder holder:" + holder + " tabType:" + i19 + ",position:" + i16 + ",type:" + i17 + ',' + item, null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
