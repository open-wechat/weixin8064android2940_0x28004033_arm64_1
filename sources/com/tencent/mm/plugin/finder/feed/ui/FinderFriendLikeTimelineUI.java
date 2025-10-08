package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFriendLikeLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderFriendLikeLoader;", "Lcom/tencent/mm/plugin/finder/feed/ob;", "Lcom/tencent/mm/plugin/finder/feed/nb;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFriendLikeTimelineUI extends FinderLoaderFeedUI<FinderFriendLikeLoader, com.tencent.mm.plugin.finder.feed.ob, com.tencent.mm.plugin.finder.feed.nb> {
    public static final /* synthetic */ int B = 0;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.nb f103434u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.ob f103435v;

    /* renamed from: w, reason: collision with root package name */
    public FinderFriendLikeLoader f103436w;

    /* renamed from: x, reason: collision with root package name */
    public final int f103437x = 2;

    /* renamed from: y, reason: collision with root package name */
    public String f103438y = "";

    /* renamed from: z, reason: collision with root package name */
    public String f103439z = "";
    public int A = 79;

    public static final void b7(FinderFriendLikeTimelineUI finderFriendLikeTimelineUI) {
        finderFriendLikeTimelineUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22010, finderFriendLikeTimelineUI.f103438y, 2);
        ql3.f.INSTANCE.idkeyStat(1279L, 0L, 1L, false);
        Intent intent = new Intent();
        String strRb = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(14, 10, 18, intent);
        intent.putExtra("KEY_FINDER_JUMP_FRIEND_TAB", true);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        AppCompatActivity context = finderFriendLikeTimelineUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a1Var.y(context, intent);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Fd(strRb, "Enter");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6, reason: from getter */
    public int getA() {
        return this.A;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderFriendLikeLoader finderFriendLikeLoader = this.f103436w;
        if (finderFriendLikeLoader != null) {
            return finderFriendLikeLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.nb nbVar = this.f103434u;
        if (nbVar != null) {
            return nbVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.ob obVar = this.f103435v;
        if (obVar != null) {
            return obVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        String stringExtra = getIntent().getStringExtra("KEY_USERNAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f103438y = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_NICKNAME");
        this.f103439z = stringExtra2 != null ? stringExtra2 : "";
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f103439z = dz0.pa.q4((dz0.pa) mVarC, this.f103438y, this.f103439z, false, 4, null);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = getContext();
        String string = getContext().getString(R.string.f1b, this.f103439z);
        ((w90.e) xVar).getClass();
        setMMTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        int i16 = this.f103437x;
        com.tencent.mm.plugin.finder.feed.nb nbVar = new com.tencent.mm.plugin.finder.feed.nb(this, i16);
        this.f103434u = nbVar;
        this.f103435v = new com.tencent.mm.plugin.finder.feed.ob(this, nbVar, i16, this.A);
        String str = this.f103438y;
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(this).a(jz.class)).J3();
        al2VarJ3.set(5, Integer.valueOf(al2VarJ3.getInteger(5)));
        FinderFriendLikeLoader finderFriendLikeLoader = new FinderFriendLikeLoader(str, al2VarJ3);
        finderFriendLikeLoader.initFromCache(getIntent());
        finderFriendLikeLoader.setInitDone(new j3(this, finderFriendLikeLoader));
        finderFriendLikeLoader.f101596f = new m3(this);
        finderFriendLikeLoader.f101595e = new p3(this);
        TextView textView = (TextView) findViewById(R.id.i1j);
        if (textView != null) {
            textView.setText(getString(R.string.f17));
        }
        this.f103436w = finderFriendLikeLoader;
        if (kotlin.jvm.internal.o.b(this.f103438y, nt0.w1.s())) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new q3(this));
            View viewFindViewById = findViewById(R.id.jqu);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeTimelineUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeTimelineUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = findViewById(R.id.jqu);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new r3(this));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aj7;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.A = getIntent().getIntExtra("KEY_COMMENT_SCENE", 79);
        super.onCreate(bundle);
    }
}
