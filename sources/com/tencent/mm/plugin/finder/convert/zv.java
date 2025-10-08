package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.jp1;
import wq4.q04;

/* loaded from: classes2.dex */
public abstract class zv extends ri {

    /* renamed from: q, reason: collision with root package name */
    public final int f99439q;

    public zv() {
        int i16;
        super(R.layout.aia, null, 0, null, null, 30, null);
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        this.f99439q = i17;
    }

    @Override // com.tencent.mm.plugin.finder.convert.ri
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) {
        String strConcat;
        FinderAuthInfo finderAuthInfo;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        q04 q04Var = item.getFeedObject().isLiveFeed() ? (q04) ph5.n0.V(item.getFeedObject().getLiveMediaList()) : (q04) ph5.n0.V(item.getFeedObject().getMediaList());
        ImageView imageView = (ImageView) holder.n(R.id.f43475o70);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int dimension = (this.f99439q - ((int) holder.f20431e.getResources().getDimension(R.dimen.f36490c9))) / 2;
        int iA = cl2.z.a(cl2.z.g(q04Var, true), dimension, item.getFeedObject().isLiveFeed());
        if (iA > 0) {
            layoutParams.width = dimension;
            layoutParams.height = iA;
            imageView.setLayoutParams(layoutParams);
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(16));
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (zK0) {
            oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
            fj0.d dVarE = p1Var.e();
            p1Var = p1Var;
            dVarE.c(l1Var, imageView, p1Var.h(oe2.o1.f319025d));
        } else {
            p1Var.e().c(new oe2.a4(q04Var, f40.f119621e, null, 4, null), imageView, p1Var.h(oe2.o1.f319025d));
        }
        ImageView imageView2 = (ImageView) holder.n(R.id.f43475o70);
        String string = q04Var.getString(16);
        if (string == null) {
            string = "";
        }
        String string2 = q04Var.getString(20);
        if (string2 == null) {
            string2 = "";
        }
        String strConcat2 = string.concat(string2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strConcat2)) {
            String string3 = q04Var.getString(1);
            if (string3 == null) {
                string3 = "";
            }
            String string4 = q04Var.getString(19);
            if (string4 == null) {
                string4 = "";
            }
            strConcat = string3.concat(string4);
        } else {
            strConcat = strConcat2;
        }
        FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) holder.n(R.id.f98);
        View viewN = holder.n(R.id.ffc);
        TextView textView = (TextView) holder.n(R.id.ebv);
        int authIconType = 0;
        if (item.getFeedObject().isLiveFeed()) {
            jp1 liveInfo = item.getFeedObject().getLiveInfo();
            if (liveInfo != null && liveInfo.getInteger(2) == 1) {
                fj0.d dVarE2 = p1Var.e();
                oe2.z3 z3Var = new oe2.z3(strConcat, f40.f119621e);
                kotlin.jvm.internal.o.d(imageView2);
                dVarE2.c(z3Var, imageView2, p1Var.h(oe2.o1.f319025d));
                finderLiveOnliveWidget.setVisibility(8);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/NearbyVideoFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/LocalFinderMedia;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/NearbyVideoFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/LocalFinderMedia;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setVisibility(8);
            } else {
                bv4.m mVarC = bv4.n0.c(dz0.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                kotlin.jvm.internal.o.d(imageView2);
                dz0.qa.ye((dz0.qa) mVarC, imageView2, strConcat, 0, 4, null);
                finderLiveOnliveWidget.setVisibility(0);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/NearbyVideoFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/LocalFinderMedia;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/NearbyVideoFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/LocalFinderMedia;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            finderLiveOnliveWidget.setVisibility(8);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/NearbyVideoFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/LocalFinderMedia;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/NearbyVideoFeedConvert", "bindLive", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/LocalFinderMedia;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        StringBuilder sb6 = new StringBuilder("mediaType:");
        sb6.append(item.getFeedObject().getMediaType());
        sb6.append(",liveStatus:");
        jp1 liveInfo2 = item.getFeedObject().getLiveInfo();
        sb6.append(liveInfo2 != null ? Integer.valueOf(liveInfo2.getInteger(2)) : null);
        sb6.append(",contact liveStatus:");
        FinderContact refObjectContact = item.getFeedObject().getRefObjectContact();
        sb6.append(refObjectContact != null ? Integer.valueOf(refObjectContact.getLiveStatus()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedVideoRoundCornerConvert", sb6.toString(), null);
        TextView textView2 = (TextView) holder.n(R.id.fuv);
        TextView textView3 = (TextView) holder.n(R.id.i1g);
        TextView textView4 = (TextView) holder.n(R.id.ebv);
        if (textView4 != null) {
            textView4.setMaxLines(2);
        }
        View viewN2 = holder.n(R.id.e0b);
        if (viewN2 != null) {
            CharSequence text = textView2 != null ? textView2.getText() : null;
            if (text == null) {
                text = "";
            }
            viewN2.setTag(R.id.e79, text);
            b32.s1 contact = item.getContact();
            if (contact != null && (finderAuthInfo = contact.field_authInfo) != null) {
                authIconType = finderAuthInfo.getAuthIconType();
            }
            viewN2.setTag(R.id.e5i, Integer.valueOf(authIconType));
            CharSequence text2 = textView3 != null ? textView3.getText() : null;
            if (text2 == null) {
                text2 = "0";
            }
            viewN2.setTag(R.id.f40975e61, text2);
            CharSequence text3 = textView4 != null ? textView4.getText() : null;
            viewN2.setTag(R.id.e5o, text3 != null ? text3 : "");
            viewN2.setTag(R.id.f40983e73, Integer.valueOf(item.getFeedObject().getMediaType()));
        }
    }
}
