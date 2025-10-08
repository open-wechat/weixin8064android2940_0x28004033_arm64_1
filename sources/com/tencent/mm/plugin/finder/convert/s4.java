package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.td2;

/* loaded from: classes2.dex */
public final class s4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2 f98806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f98807e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f98808f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98809g;

    public s4(td2 td2Var, sf2.z0 z0Var, View view, c75.s0 s0Var) {
        this.f98806d = td2Var;
        this.f98807e = z0Var;
        this.f98808f = view;
        this.f98809g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshActivity$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        td2 td2Var = this.f98806d;
        intent.putExtra("key_activity_id", td2Var.getLong(0));
        intent.putExtra("key_activity_name", td2Var.getString(1));
        intent.putExtra("key_nick_name", td2Var.getString(2));
        sf2.z0 z0Var = this.f98807e;
        intent.putExtra("key_feed_ref_id", z0Var.E.getFeedObject().getId());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "eventTopicId :" + td2Var.getLong(0) + " eventName:" + td2Var.getString(1) + " refId: " + z0Var.E.getFeedObject().getId(), null);
        intent.putExtra("key_feed_report_id", z0Var.E.getFeedObject().getId());
        intent.putExtra("key_activity_profile_src_type", "1");
        intent.putExtra("key_entrance_type", 7);
        w12.g gVar = w12.g.f388338a;
        Context context = this.f98808f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gVar.a(context, intent, nt0.kc.c(), 2);
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context2 = this.f98809g.f20431e;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((com.tencent.mm.plugin.finder.assist.j0) mVarC).fa((MMActivity) context2, intent, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshActivity$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
