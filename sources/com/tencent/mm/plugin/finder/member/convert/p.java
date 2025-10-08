package com.tencent.mm.plugin.finder.member.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.feed.model.z9;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import ph5.c0;
import sf2.j5;
import wq4.o04;

/* loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f114226d;

    /* renamed from: e */
    public final /* synthetic */ r f114227e;

    /* renamed from: f */
    public final /* synthetic */ s0 f114228f;

    public p(BaseFinderFeed baseFinderFeed, r rVar, s0 s0Var) {
        this.f114226d = baseFinderFeed;
        this.f114227e = rVar;
        this.f114228f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/convert/MemberVideoConvert$refreshPosterMedia$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseFinderFeed feed = this.f114226d;
        if (feed.getFeedObject().getMediaType() == 4) {
            boolean zIsQAFeed = feed.getFeedObject().isQAFeed();
            s0 s0Var = this.f114228f;
            r rVar = this.f114227e;
            if (zIsQAFeed) {
                Intent intent = new Intent();
                rVar.getClass();
                kotlin.jvm.internal.o.g(feed, "feed");
                z9 z9Var = new z9();
                ArrayList arrayList2 = new ArrayList();
                feed.getFeedObject().setCommentScene(0);
                arrayList2.add(feed);
                z9Var.b(new s9(arrayList2, null, 0, null, null, 16, null), intent);
                o04 o04Var = new o04();
                o04Var.getList(0).addAll(feed.getFeedObject().getMediaList());
                cl2.k kVar = cl2.k.f24702a;
                FinderItem feedObject = feed.getFeedObject();
                cl2.j jVar = cl2.j.f24690b;
                kVar.n(feedObject, cl2.j.f24697i);
                bv4.m mVarC = n0.c(j0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((j0) mVarC).xd(context, intent, feed.getFeedObject().getId(), feed.getFeedObject().getObjectNonceId(), o04Var, null);
            } else {
                Intent intent2 = new Intent();
                ArrayList<j5> arrayListD = c0.d(feed);
                rVar.getClass();
                z9 z9Var2 = new z9();
                ArrayList arrayList3 = new ArrayList();
                for (j5 j5Var : arrayListD) {
                    if ((j5Var instanceof BaseFinderFeed) && j5Var.h() != -17) {
                        ((BaseFinderFeed) j5Var).getFeedObject().setCommentScene(0);
                        arrayList3.add(j5Var);
                    }
                }
                z9Var2.b(new s9(arrayList3, null, 0, null, null, 16, null), intent2);
                j0 j0Var = (j0) n0.c(j0.class);
                Context context2 = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                j0Var.Ad(context2, intent2, rVar.f310878g, "", 1, rVar.f310880i, "", 0, 0, 0, 0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/convert/MemberVideoConvert$refreshPosterMedia$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
