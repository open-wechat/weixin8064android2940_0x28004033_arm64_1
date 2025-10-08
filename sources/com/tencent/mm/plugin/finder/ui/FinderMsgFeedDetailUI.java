package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderMsgFeedDetailUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/a9;", "Lcom/tencent/mm/plugin/finder/feed/z8;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMsgFeedDetailUI extends FinderBaseFeedUI<com.tencent.mm.plugin.finder.feed.a9, com.tencent.mm.plugin.finder.feed.z8> {
    public boolean A;
    public BaseFinderFeed B;
    public boolean F;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.z8 f120977s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.a9 f120978t;

    /* renamed from: u, reason: collision with root package name */
    public long f120979u;

    /* renamed from: v, reason: collision with root package name */
    public int f120980v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f120981w;

    /* renamed from: z, reason: collision with root package name */
    public boolean f120984z;

    /* renamed from: r, reason: collision with root package name */
    public final String f120976r = "Finder.FinderMsgFeedDetailUI";

    /* renamed from: x, reason: collision with root package name */
    public long f120982x = -1;

    /* renamed from: y, reason: collision with root package name */
    public int f120983y = -1;
    public final oh5.g C = oh5.h.a(new na(this));
    public final oh5.g D = oh5.h.a(new fa(this));
    public final FinderMsgFeedDetailUI$feedDeleteListener$1 E = new IListener<FeedDeleteEvent>() { // from class: com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI$feedDeleteListener$1
        {
            super(this.f120985d);
            this.__eventId = -108499199;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
            kotlin.jvm.internal.o.g(event, "event");
            ah0.v.V(new ea(event, this.f120985d));
            return false;
        }
    };

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        int intExtra = getIntent().getIntExtra("from_scene", 2);
        if (intExtra == 350) {
            return intExtra;
        }
        return intExtra == 1 ? 7 : 5;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI
    public com.tencent.mm.plugin.finder.feed.l0 T6() {
        com.tencent.mm.plugin.finder.feed.z8 z8Var = this.f120977s;
        if (z8Var != null) {
            return z8Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI
    public com.tencent.mm.plugin.finder.feed.r0 U6() {
        com.tencent.mm.plugin.finder.feed.a9 a9Var = this.f120978t;
        if (a9Var != null) {
            return a9Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI
    public void V6() {
        setMMTitle(R.string.f8e);
        WeImageView weImageView = (WeImageView) findViewById(R.id.f40037aa4);
        if (weImageView != null) {
            weImageView.setIconColor(getResources().getColor(R.color.f36081u4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b6  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void W6() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI.W6():void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b3h;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set setU0 = ph5.n0.U0(super.importUIComponents());
        setU0.add(xo2.f.class);
        return setU0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.tencent.mm.plugin.finder.feed.a9 a9Var = this.f120978t;
        if (a9Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        if (!a9Var.j().q()) {
            super.onBackPressed();
            return;
        }
        com.tencent.mm.plugin.finder.feed.a9 a9Var2 = this.f120978t;
        if (a9Var2 != null) {
            a9Var2.j().u();
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderMsgFeedDetailUI)).sd(this, qq1.a.Finder);
        this.F = false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        dead();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0157  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI.onResume():void");
    }
}
