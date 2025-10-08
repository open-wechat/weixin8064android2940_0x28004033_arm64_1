package com.tencent.mm.plugin.finder.member.preview;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.oj;

/* loaded from: classes2.dex */
public final class m0 {

    /* renamed from: a */
    public final AppCompatActivity f114333a;

    /* renamed from: b */
    public final int f114334b;

    /* renamed from: c */
    public final int f114335c;

    /* renamed from: d */
    public bo2.q f114336d;

    /* renamed from: e */
    public FinderPreviewFeedListFragment f114337e;

    /* renamed from: f */
    public FrameLayout f114338f;

    /* renamed from: g */
    public final String f114339g;

    public m0(AppCompatActivity context, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f114333a = context;
        this.f114334b = i16;
        this.f114335c = i17;
        if (this.f114336d == null) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setId(i16);
            frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.a9e));
            this.f114338f = frameLayout;
            float fK = (is4.a.k(context) + oj.p(context)) * eo2.a.f222480a.a(context);
            bo2.a aVar = new bo2.a();
            aVar.f17177d = fK;
            aVar.f17178e = new co2.g(context, 0, 0, 0, false, false, 62, null);
            FrameLayout frameLayout2 = this.f114338f;
            kotlin.jvm.internal.o.d(frameLayout2);
            aVar.f17179f = new co2.c(frameLayout2);
            aVar.a(new j0(this));
            aVar.b(new k0(this));
            aVar.f17180g = new co2.b(context, true);
            View viewFindViewById = context.findViewById(android.R.id.content);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            bo2.q qVarC = aVar.c((ViewGroup) viewFindViewById);
            this.f114336d = qVarC;
            qVarC.setContentReachTop(new l0(this));
        }
        this.f114339g = "";
    }

    public final void a() throws Resources.NotFoundException {
        bo2.q qVar = this.f114336d;
        if (qVar != null) {
            FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
        }
    }

    public final void b(int i16, String authorFinderUsername, String memberTicket, com.tencent.mm.protobuf.g gVar, long j16, String collectionName) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        kotlin.jvm.internal.o.g(memberTicket, "memberTicket");
        kotlin.jvm.internal.o.g(collectionName, "collectionName");
        i2 i2VarBeginTransaction = this.f114333a.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        if (this.f114337e == null || !kotlin.jvm.internal.o.b(this.f114339g, authorFinderUsername) || 0 != j16) {
            FrameLayout frameLayout = this.f114338f;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            this.f114337e = new FinderPreviewFeedListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_author_finder_name", authorFinderUsername);
            bundle.putString("key_finder_member_ticket", memberTicket);
            bundle.putInt("key_finder_feed_count", i16);
            bundle.putInt("key_finder_member_feed_type", this.f114335c);
            bundle.putLong("key_member_topic_id", j16);
            bundle.putString("key_member_collection_name", collectionName);
            bundle.putByteArray("key_member_last_buffer", gVar != null ? gVar.g() : null);
            FinderPreviewFeedListFragment finderPreviewFeedListFragment = this.f114337e;
            kotlin.jvm.internal.o.d(finderPreviewFeedListFragment);
            finderPreviewFeedListFragment.setArguments(bundle);
            FinderPreviewFeedListFragment finderPreviewFeedListFragment2 = this.f114337e;
            kotlin.jvm.internal.o.d(finderPreviewFeedListFragment2);
            i2VarBeginTransaction.k(this.f114334b, finderPreviewFeedListFragment2, null);
            i2VarBeginTransaction.f();
        }
        bo2.q qVar = this.f114336d;
        if (qVar != null) {
            FinderDraggableLayout.m(qVar, false, 1, null);
        }
    }
}
