package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderRingtoneTimelineLoader;
import com.tencent.mm.plugin.finder.feed.nq;
import com.tencent.mm.plugin.finder.feed.oq;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderRingtoneTimelineLoader;", "Lcom/tencent/mm/plugin/finder/feed/oq;", "Lcom/tencent/mm/plugin/finder/feed/nq;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderRingtoneTimelineUI extends FinderLoaderFeedUI<FinderRingtoneTimelineLoader, oq, nq> {
    public BaseFinderFeed A;
    public final oh5.g B;
    public boolean C;
    public int D;
    public long E;
    public String F;
    public final int G;
    public String H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public final int f103771J;

    /* renamed from: u, reason: collision with root package name */
    public nq f103772u;

    /* renamed from: v, reason: collision with root package name */
    public oq f103773v;

    /* renamed from: w, reason: collision with root package name */
    public FinderRingtoneTimelineLoader f103774w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f103775x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f103776y = true;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f103777z = oh5.h.a(new oh(this));

    public FinderRingtoneTimelineUI() {
        oh5.h.a(new wh(this));
        this.B = oh5.h.a(new vh(this));
        this.F = "";
        this.G = 2;
        this.H = "";
        this.I = -1.0f;
        this.f103771J = ViewConfiguration.getTouchSlop();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderRingtoneTimelineLoader finderRingtoneTimelineLoader = this.f103774w;
        if (finderRingtoneTimelineLoader != null) {
            return finderRingtoneTimelineLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        nq nqVar = this.f103772u;
        if (nqVar != null) {
            return nqVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        oq oqVar = this.f103773v;
        if (oqVar != null) {
            return oqVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        this.E = getIntent().getLongExtra("feed_object_id", 0L);
        String stringExtra = getIntent().getStringExtra("feed_object_nonceId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.F = stringExtra;
        getIntent().getIntExtra("report_scene", 0);
        this.H = getIntent().getStringExtra("from_user");
        boolean z16 = true;
        this.C = this.E == 0;
        this.D = getIntent().getIntExtra("KEY_RINGTONE_LOADER_TYPE", 0);
        FinderItem finderItemH = cl2.k.f24702a.h(this.E);
        if (finderItemH != null) {
            StringBuilder sb6 = new StringBuilder("use cache cacheTime=");
            long j16 = 1000;
            sb6.append(qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, finderItemH.getTimestamps() / j16));
            sb6.append(", cacheTime=");
            sb6.append(finderItemH.getTimestamps());
            sb6.append(" current=");
            sb6.append(qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, nt0.kc.c() / j16));
            sb6.append(", urlValidDuration=");
            sb6.append(finderItemH.getFeedObject().getUrlValidDuration());
            sb6.append('s');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRingtoneTimelineUI", sb6.toString(), null);
            if (finderItemH.getTimestamps() <= 0 || nt0.kc.c() < finderItemH.getTimestamps() + (finderItemH.getFeedObject().getUrlValidDuration() * 1000)) {
                this.A = dl2.t.f214868a.p(finderItemH);
            }
        }
        if (this.A != null || this.C) {
            c7(false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRingtoneTimelineUI", "cache null.show progress", null);
            c7(true);
        }
        nq nqVar = new nq(this, this.C);
        nqVar.f102726y = this.A;
        nqVar.f102724w = new qh(this);
        nqVar.f102725x = new rh(this);
        this.f103772u = nqVar;
        FinderRingtoneTimelineLoader finderRingtoneTimelineLoader = new FinderRingtoneTimelineLoader(this.E, this.F, this.D, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderRingtoneTimelineLoader.initFromCache(getIntent());
        finderRingtoneTimelineLoader.setInitDone(new sh(this, finderRingtoneTimelineLoader));
        finderRingtoneTimelineLoader.f101771g = new th(this);
        this.f103774w = finderRingtoneTimelineLoader;
        nq nqVar2 = this.f103772u;
        if (nqVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        this.f103773v = new oq(this, nqVar2, this.G, ((Number) ((oh5.n) this.f103777z).getValue()).intValue());
        if (this.C && !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_RINGTONE_TIMELINE_MORE_VIDEO_BOOLEAN_SYNC, false)) {
            z16 = false;
        }
        this.f103776y = z16;
        if (z16) {
            View viewB7 = b7();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewB7, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB7.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB7, "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewB72 = b7();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewB72, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB72.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewB72, "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById = findViewById(R.id.opo);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f103775x = textView;
        textView.setText(getString(!this.C ? R.string.ixv : R.string.f46323sk));
        TextView textView2 = this.f103775x;
        if (textView2 != null) {
            textView2.setOnClickListener(new uh(this));
        } else {
            kotlin.jvm.internal.o.o("selectTv");
            throw null;
        }
    }

    public final View b7() {
        Object value = ((oh5.n) this.B).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void c7(boolean z16) {
        View viewFindViewById = findViewById(R.id.mst);
        if (viewFindViewById != null) {
            if (z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy2;
        ViewPropertyAnimator duration3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy3;
        ViewPropertyAnimator duration4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy4;
        ViewPropertyAnimator duration5;
        View view;
        View view2;
        View view3;
        kotlin.jvm.internal.o.g(event, "event");
        if (b7().getVisibility() == 0) {
            int action = event.getAction();
            if (action == 0) {
                this.I = event.getY();
            } else if (action == 1) {
                float y16 = this.I - event.getY();
                if (b7().getVisibility() == 0 && y16 > 0.0f && y16 > this.f103771J) {
                    View viewB7 = b7();
                    if (viewB7.getVisibility() == 0) {
                        float fB = is4.a.b(getContext(), 48);
                        oq oqVar = this.f103773v;
                        if (oqVar == null) {
                            kotlin.jvm.internal.o.o("viewCallback");
                            throw null;
                        }
                        androidx.recyclerview.widget.h3 h3VarO0 = oqVar.getRecyclerView().o0(0);
                        View viewFindViewById = (h3VarO0 == null || (view3 = h3VarO0.itemView) == null) ? null : view3.findViewById(R.id.f41053ee3);
                        View viewFindViewById2 = (h3VarO0 == null || (view2 = h3VarO0.itemView) == null) ? null : view2.findViewById(R.id.g1y);
                        View viewFindViewById3 = (h3VarO0 == null || (view = h3VarO0.itemView) == null) ? null : view.findViewById(R.id.dq6);
                        if (viewFindViewById != null && (viewPropertyAnimatorAnimate3 = viewFindViewById.animate()) != null && (viewPropertyAnimatorTranslationYBy4 = viewPropertyAnimatorAnimate3.translationYBy(fB)) != null && (duration5 = viewPropertyAnimatorTranslationYBy4.setDuration(250L)) != null) {
                            duration5.start();
                        }
                        if (viewFindViewById2 != null && (viewPropertyAnimatorAnimate2 = viewFindViewById2.animate()) != null && (viewPropertyAnimatorTranslationYBy3 = viewPropertyAnimatorAnimate2.translationYBy(fB)) != null && (duration4 = viewPropertyAnimatorTranslationYBy3.setDuration(250L)) != null) {
                            duration4.start();
                        }
                        if (viewFindViewById3 != null && (viewPropertyAnimatorAnimate = viewFindViewById3.animate()) != null && (viewPropertyAnimatorTranslationYBy2 = viewPropertyAnimatorAnimate.translationYBy(fB)) != null && (duration3 = viewPropertyAnimatorTranslationYBy2.setDuration(250L)) != null) {
                            duration3.start();
                        }
                        TextView textView = this.f103775x;
                        if (textView == null) {
                            kotlin.jvm.internal.o.o("selectTv");
                            throw null;
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate4 = textView.animate();
                        if (viewPropertyAnimatorAnimate4 != null && (viewPropertyAnimatorTranslationYBy = viewPropertyAnimatorAnimate4.translationYBy(fB)) != null && (duration2 = viewPropertyAnimatorTranslationYBy.setDuration(250L)) != null) {
                            duration2.start();
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate5 = viewB7.animate();
                        if (viewPropertyAnimatorAnimate5 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate5.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(250L)) != null && (listener = duration.setListener(new ph(viewB7))) != null) {
                            listener.start();
                        }
                    }
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_RINGTONE_TIMELINE_MORE_VIDEO_BOOLEAN_SYNC, Boolean.TRUE);
                    this.f103776y = true;
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b8a;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        ((q80.c1) bv4.n0.c(q80.c1.class)).getClass();
        set.add(com.tencent.mm.plugin.ringtone.uic.v.class);
        ((q80.c1) bv4.n0.c(q80.c1.class)).getClass();
        set.add(com.tencent.mm.plugin.ringtone.uic.b3.class);
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n5.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.c6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.l6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.e6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.m5.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.g6.class)));
    }
}
