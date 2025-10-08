package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveBgChangeEvent;
import com.tencent.mm.autogen.events.FinderLiveBgPositionChangeEvent;
import com.tencent.mm.autogen.events.FinderLiveBgVisibleChangeEvent;
import com.tencent.mm.autogen.events.FinderLiveFinishEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.fluent.ViewFluentTransparentActivity;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI2;", "Lcom/tencent/mm/ui/fluent/ViewFluentTransparentActivity;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes3.dex */
public class OccupyFinderUI2 extends ViewFluentTransparentActivity {

    /* renamed from: h, reason: collision with root package name */
    public ImageView f103846h;

    /* renamed from: i, reason: collision with root package name */
    public int f103847i;

    /* renamed from: m, reason: collision with root package name */
    public final OccupyFinderUI2$leftMarginChangeListener$1 f103848m;

    /* renamed from: n, reason: collision with root package name */
    public final OccupyFinderUI2$visibleChangeListener$1 f103849n;

    /* renamed from: o, reason: collision with root package name */
    public final OccupyFinderUI2$listener$1 f103850o;

    /* renamed from: p, reason: collision with root package name */
    public final OccupyFinderUI2$finishListener$1 f103851p;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2$leftMarginChangeListener$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2$visibleChangeListener$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2$listener$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2$finishListener$1] */
    public OccupyFinderUI2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f103848m = new IListener<FinderLiveBgPositionChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2$leftMarginChangeListener$1
            {
                this.__eventId = 1194680346;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveBgPositionChangeEvent event = (FinderLiveBgPositionChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("receive FinderLiveBgLeftPositionChangeEvent5 leftMargin:");
                dl.ob obVar = event.f51630g;
                sb6.append(obVar.f213755a);
                sb6.append(" topMargin:");
                sb6.append(obVar.f213756b);
                com.tencent.mm.sdk.platformtools.m2.j("ViewFluentTransparentActivity", sb6.toString(), null);
                OccupyFinderUI2 occupyFinderUI2 = this.f103853d;
                ImageView imageView = occupyFinderUI2.f103846h;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("bgView");
                    throw null;
                }
                imageView.setTranslationX(obVar.f213755a);
                ImageView imageView2 = occupyFinderUI2.f103846h;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("bgView");
                    throw null;
                }
                imageView2.setTranslationY(obVar.f213756b);
                ImageView imageView3 = occupyFinderUI2.f103846h;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("bgView");
                    throw null;
                }
                imageView3.setScaleX(obVar.f213757c);
                ImageView imageView4 = occupyFinderUI2.f103846h;
                if (imageView4 != null) {
                    imageView4.setScaleY(obVar.f213757c);
                    return false;
                }
                kotlin.jvm.internal.o.o("bgView");
                throw null;
            }
        };
        this.f103849n = new IListener<FinderLiveBgVisibleChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2$visibleChangeListener$1
            {
                this.__eventId = -398527073;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveBgVisibleChangeEvent event = (FinderLiveBgVisibleChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("receive FinderLiveBgVisibleChangeEvent visible:");
                dl.pb pbVar = event.f51631g;
                sb6.append(pbVar.f213827a);
                com.tencent.mm.sdk.platformtools.m2.j("ViewFluentTransparentActivity", sb6.toString(), null);
                ImageView imageView = this.f103855d.f103846h;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("bgView");
                    throw null;
                }
                Boolean visible = pbVar.f213827a;
                kotlin.jvm.internal.o.f(visible, "visible");
                imageView.setAlpha(visible.booleanValue() ? 1.0f : 0.0f);
                return false;
            }
        };
        this.f103850o = new IListener<FinderLiveBgChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2$listener$1
            {
                this.__eventId = 1009303043;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveBgChangeEvent event = (FinderLiveBgChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                OccupyFinderUI2 occupyFinderUI2 = this.f103854d;
                ImageView imageView = occupyFinderUI2.f103846h;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("bgView");
                    throw null;
                }
                imageView.setVisibility(0);
                ImageView imageView2 = occupyFinderUI2.f103846h;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("bgView");
                    throw null;
                }
                dl.nb nbVar = event.f51629g;
                imageView2.setImageDrawable(nbVar.f213657a);
                int i16 = nbVar.f213658b;
                com.tencent.mm.sdk.platformtools.m2.j("ViewFluentTransparentActivity", "receive FinderLiveBgChangeEvent bindActivityHashCode :" + i16 + " targetActivityHash: " + occupyFinderUI2.f103847i, null);
                if (occupyFinderUI2.f103847i == 0) {
                    occupyFinderUI2.f103847i = i16;
                }
                return false;
            }
        };
        this.f103851p = new IListener<FinderLiveFinishEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2$finishListener$1
            {
                this.__eventId = 1975731205;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveFinishEvent event = (FinderLiveFinishEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.qb qbVar = event.f51632g;
                int i16 = qbVar.f213908a;
                Boolean bool = qbVar.f213909b;
                OccupyFinderUI2 occupyFinderUI2 = this.f103852d;
                if (i16 == occupyFinderUI2.f103847i && !bool.booleanValue()) {
                    View decorView = occupyFinderUI2.getWindow().getDecorView();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList);
                    ie0.a.d(decorView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI2$finishListener$1", "callback", "(Lcom/tencent/mm/autogen/events/FinderLiveFinishEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    decorView.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(decorView, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI2$finishListener$1", "callback", "(Lcom/tencent/mm/autogen/events/FinderLiveFinishEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    com.tencent.mm.sdk.platformtools.m2.j("ViewFluentTransparentActivity", "FinderLiveFinishEvent to finish", null);
                    occupyFinderUI2.finish();
                }
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.fluent.ViewFluentTransparentActivity
    public boolean B6(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        boolean z16 = wk5.i0.l(simpleName, "FinderLiveVisitorWithoutAffinityUI", false) || wk5.i0.l(simpleName, "FinderLiveVisitorAffinityUI", false) || wk5.i0.l(simpleName, "FinderLiveVisitorTopStoryAffinityUI", false);
        if (z16) {
            this.f103847i = activity.hashCode();
        }
        return z16;
    }

    @Override // com.tencent.mm.ui.fluent.ViewFluentTransparentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (com.tencent.mm.ui.oj.C()) {
            setTheme(R.style.f49893la);
        } else {
            setTheme(R.style.f49893la);
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            kotlin.jvm.internal.o.f(attributes, "getAttributes(...)");
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.b();
        }
        ImageView imageView = new ImageView(this);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f103846h = imageView;
        viewGroup.addView(imageView, 0, new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView2 = this.f103846h;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("bgView");
            throw null;
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = this.f103846h;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("bgView");
            throw null;
        }
        imageView3.setImageDrawable(new ColorDrawable(-16777216));
        alive();
        alive();
        alive();
        alive();
        com.tencent.mm.sdk.platformtools.m2.j("ViewFluentTransparentActivity", "OccupyFinderUI2 create: " + hashCode(), null);
    }

    @Override // com.tencent.mm.ui.fluent.ViewFluentTransparentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        dead();
        dead();
        dead();
        dead();
    }
}
