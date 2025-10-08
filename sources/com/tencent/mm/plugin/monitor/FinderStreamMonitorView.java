package com.tencent.mm.plugin.monitor;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PreloadProcessChangeEvent;
import com.tencent.mm.autogen.events.TestPreloadPreviewNotifyEvent;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.ru;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import dl.ry;
import dl.uo;
import f73.a0;
import f73.b0;
import f73.c0;
import f73.f0;
import f73.j0;
import f73.m0;
import f73.p;
import f73.q;
import f73.v;
import f73.w;
import fj2.f;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import na0.z;
import oa0.s;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.n0;
import rd5.t0;
import s64.r;
import sf2.j5;
import wk5.i0;
import wq4.q04;
import xm2.j7;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0005\u0018\u0019\u001a\u001b\u001cB\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0013\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0002R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/monitor/FinderStreamMonitorView;", "Landroid/widget/FrameLayout;", "", "getTranslateOffset", "Landroidx/recyclerview/widget/RecyclerView;", "d", "Loh5/g;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/widget/TextView;", "e", "getGlobalPreloadTv", "()Landroid/widget/TextView;", "globalPreloadTv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "f73/p", "f73/q", "f73/r", "f73/t", "f73/u", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderStreamMonitorView extends FrameLayout {
    public static final /* synthetic */ int B = 0;
    public final j0 A;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g recyclerView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g globalPreloadTv;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f140660f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f140661g;

    /* renamed from: h, reason: collision with root package name */
    public DataBuffer f140662h;

    /* renamed from: i, reason: collision with root package name */
    public j7 f140663i;

    /* renamed from: m, reason: collision with root package name */
    public long f140664m;

    /* renamed from: n, reason: collision with root package name */
    public int f140665n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f140666o;

    /* renamed from: p, reason: collision with root package name */
    public int f140667p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f140668q;

    /* renamed from: r, reason: collision with root package name */
    public final ConcurrentHashMap f140669r;

    /* renamed from: s, reason: collision with root package name */
    public final ConcurrentHashMap f140670s;

    /* renamed from: t, reason: collision with root package name */
    public final w f140671t;

    /* renamed from: u, reason: collision with root package name */
    public final b0 f140672u;

    /* renamed from: v, reason: collision with root package name */
    public final v f140673v;

    /* renamed from: w, reason: collision with root package name */
    public final q3 f140674w;

    /* renamed from: x, reason: collision with root package name */
    public long f140675x;

    /* renamed from: y, reason: collision with root package name */
    public int f140676y;

    /* renamed from: z, reason: collision with root package name */
    public int f140677z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderStreamMonitorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.recyclerView = h.a(new m0(this));
        this.globalPreloadTv = h.a(new c0(this));
        this.f140660f = a20.f118939a.p1();
        this.f140661g = ((Number) ((o32.g) ((n) a20.f119172p8).getValue()).p()).intValue() == 1;
        this.f140668q = new ArrayList();
        setId(R.id.o39);
        LayoutInflater.from(getContext()).inflate(R.layout.cyh, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.o38);
        View viewFindViewById2 = findViewById(R.id.dk6);
        View viewFindViewById3 = findViewById(R.id.dk8);
        View viewFindViewById4 = findViewById(R.id.che);
        viewFindViewById4.getLayoutParams().width = a3.f181964e.getDisplayMetrics().widthPixels;
        viewFindViewById4.requestLayout();
        View viewFindViewById5 = findViewById(R.id.chg);
        viewFindViewById5.getLayoutParams().width = a3.f181964e.getDisplayMetrics().widthPixels + ((int) a3.f181964e.getDimension(R.dimen.f36518cz));
        viewFindViewById5.requestLayout();
        viewFindViewById.getLayoutParams().width = a3.f181964e.getDisplayMetrics().widthPixels + ((int) a3.f181964e.getDimension(R.dimen.f36518cz));
        viewFindViewById.requestLayout();
        viewFindViewById.requestLayout();
        viewFindViewById2.setTag(Boolean.FALSE);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById3.setAlpha(((Float) arrayList.get(0)).floatValue());
        a.f(viewFindViewById3, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        getRecyclerView().setLayoutFrozen(true);
        viewFindViewById.post(new f73.o(viewFindViewById, this));
        a0 a0Var = new a0(viewFindViewById2, viewFindViewById3, viewFindViewById, this);
        viewFindViewById2.setOnClickListener(a0Var);
        viewFindViewById3.setOnClickListener(a0Var);
        this.f140669r = new ConcurrentHashMap();
        this.f140670s = new ConcurrentHashMap();
        this.f140671t = new w(this);
        this.f140672u = new b0(this);
        this.f140673v = new v(this);
        this.f140674w = new q3(Looper.getMainLooper());
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<TestPreloadPreviewNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.monitor.FinderStreamMonitorView$notifyListener$1
            {
                this.__eventId = 1434731824;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TestPreloadPreviewNotifyEvent event = (TestPreloadPreviewNotifyEvent) iEvent;
                o.g(event, "event");
                ry ryVar = event.f52228g;
                long j16 = ryVar.f214028c;
                FinderStreamMonitorView finderStreamMonitorView = this.f140679d;
                finderStreamMonitorView.f140675x = j16;
                finderStreamMonitorView.f140676y = ryVar.f214027b;
                int i16 = ryVar.f214026a;
                finderStreamMonitorView.f140677z = i16;
                if (i16 == 1) {
                    long j17 = ryVar.f214029d;
                    if (j17 != 0) {
                        finderStreamMonitorView.f140668q.add(Long.valueOf(j17));
                    }
                }
                FinderStreamMonitorView.f(finderStreamMonitorView);
                return true;
            }
        };
        new IListener<PreloadProcessChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.monitor.FinderStreamMonitorView$listener$1
            {
                this.__eventId = -106021740;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                PreloadProcessChangeEvent event = (PreloadProcessChangeEvent) iEvent;
                o.g(event, "event");
                uo uoVar = event.f51973g;
                String str = uoVar.f214274a;
                if (str != null) {
                    FinderStreamMonitorView finderStreamMonitorView = this.f140678d;
                    q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, str);
                    if (uoVar.f214276c == 2) {
                        qVarA.f226513g = uoVar.f214277d;
                    } else {
                        qVarA.f226508b = uoVar.f214275b;
                        qVarA.f226510d = 1;
                        qVarA.f226511e = uoVar.f214279f;
                        String.valueOf(uoVar.f214278e);
                        qVarA.getClass();
                        DataBuffer dataBuffer = finderStreamMonitorView.f140662h;
                        if (dataBuffer == null) {
                            o.o("data");
                            throw null;
                        }
                        Iterator<T> it = dataBuffer.iterator();
                        while (it.hasNext() && !o.b(FinderStreamMonitorView.c(finderStreamMonitorView, (j5) it.next()).getString(9), uoVar.f214274a)) {
                        }
                    }
                    FinderStreamMonitorView.f(finderStreamMonitorView);
                }
                return true;
            }
        };
        this.A = new j0(this);
    }

    public static final q a(FinderStreamMonitorView finderStreamMonitorView, String str) {
        ConcurrentHashMap concurrentHashMap = finderStreamMonitorView.f140669r;
        q qVar = (q) concurrentHashMap.get(str);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q();
        concurrentHashMap.put(str, qVar2);
        return qVar2;
    }

    public static final String b(FinderStreamMonitorView finderStreamMonitorView, j5 j5Var) {
        FinderItem feedObject;
        String description;
        finderStreamMonitorView.getClass();
        if (j5Var instanceof BaseFinderFeed) {
            String description2 = ((BaseFinderFeed) j5Var).getFeedObject().getDescription();
            if (description2 != null) {
                String strSubstring = description2.substring(0, Math.min(description2.length(), 3));
                o.f(strSubstring, "substring(...)");
                return strSubstring;
            }
        } else if (j5Var instanceof kr) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) n0.X(((kr) j5Var).f101354f);
            if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (description = feedObject.getDescription()) == null) {
                return "Card";
            }
            String strSubstring2 = description.substring(0, Math.min(description.length(), 3));
            o.f(strSubstring2, "substring(...)");
            return strSubstring2;
        }
        return "";
    }

    public static final q04 c(FinderStreamMonitorView finderStreamMonitorView, j5 j5Var) {
        FinderItem feedObject;
        LinkedList<q04> mediaList;
        q04 q04Var;
        finderStreamMonitorView.getClass();
        if (j5Var instanceof BaseFinderFeed) {
            q04 q04Var2 = (q04) n0.X(FeedData.Companion.a((BaseFinderFeed) j5Var).getMediaList());
            return q04Var2 == null ? new q04() : q04Var2;
        }
        if (!(j5Var instanceof kr)) {
            return new q04();
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) n0.X(((kr) j5Var).f101354f);
        return (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (mediaList = feedObject.getMediaList()) == null || (q04Var = (q04) n0.X(mediaList)) == null) ? new q04() : q04Var;
    }

    public static final String d(FinderStreamMonitorView finderStreamMonitorView, String str) {
        finderStreamMonitorView.getClass();
        String strR = i0.r(str, "finder_video_", "", false);
        int length = strR.length();
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                i16 = -1;
                break;
            }
            if (strR.charAt(i16) == '_') {
                break;
            }
            i16++;
        }
        return i16 >= 0 ? strR.subSequence(i16 + 1, strR.length()).toString() : str;
    }

    public static final void f(FinderStreamMonitorView finderStreamMonitorView) {
        finderStreamMonitorView.getClass();
        ((t0) t0.f344539d).g(new f0(finderStreamMonitorView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getTranslateOffset() {
        return ((float) getRecyclerView().getWidth()) <= 0.0f ? a3.f181964e.getDisplayMetrics().widthPixels : getRecyclerView().getWidth();
    }

    public final p g(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        ConcurrentHashMap concurrentHashMap = this.f140670s;
        p pVar = (p) concurrentHashMap.get(numValueOf);
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(i16, 0L, 0L, 0);
        concurrentHashMap.put(Integer.valueOf(i16), pVar2);
        return pVar2;
    }

    public final TextView getGlobalPreloadTv() {
        Object value = this.globalPreloadTv.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final RecyclerView getRecyclerView() {
        Object value = this.recyclerView.getValue();
        o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        dj2.g gVar;
        super.onDetachedFromWindow();
        if (this.f140666o) {
            j7 j7Var = this.f140663i;
            if (j7Var == null) {
                o.o("videoCore");
                throw null;
            }
            dj2.h hVar = j7Var.f424995i;
            if (hVar != null && (gVar = hVar.f211922d) != null) {
                ((f) gVar).D0(this.f140673v);
            }
            r rVarGa = ((z) ((s) bv4.n0.c(s.class))).ga();
            rVarGa.getClass();
            b0 callback = this.f140672u;
            o.g(callback, "callback");
            rVarGa.f352327e.remove(callback);
            ru ruVar = yx.E1;
            w callback2 = this.f140671t;
            o.g(callback2, "callback");
            yx.G1.remove(callback2);
            this.f140666o = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderStreamMonitorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.recyclerView = h.a(new m0(this));
        this.globalPreloadTv = h.a(new c0(this));
        this.f140660f = a20.f118939a.p1();
        this.f140661g = ((Number) ((o32.g) ((n) a20.f119172p8).getValue()).p()).intValue() == 1;
        this.f140668q = new ArrayList();
        setId(R.id.o39);
        LayoutInflater.from(getContext()).inflate(R.layout.cyh, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.o38);
        View viewFindViewById2 = findViewById(R.id.dk6);
        View viewFindViewById3 = findViewById(R.id.dk8);
        View viewFindViewById4 = findViewById(R.id.che);
        viewFindViewById4.getLayoutParams().width = a3.f181964e.getDisplayMetrics().widthPixels;
        viewFindViewById4.requestLayout();
        View viewFindViewById5 = findViewById(R.id.chg);
        viewFindViewById5.getLayoutParams().width = a3.f181964e.getDisplayMetrics().widthPixels + ((int) a3.f181964e.getDimension(R.dimen.f36518cz));
        viewFindViewById5.requestLayout();
        viewFindViewById.getLayoutParams().width = a3.f181964e.getDisplayMetrics().widthPixels + ((int) a3.f181964e.getDimension(R.dimen.f36518cz));
        viewFindViewById.requestLayout();
        viewFindViewById.requestLayout();
        viewFindViewById2.setTag(Boolean.FALSE);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById3.setAlpha(((Float) arrayList.get(0)).floatValue());
        a.f(viewFindViewById3, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        getRecyclerView().setLayoutFrozen(true);
        viewFindViewById.post(new f73.o(viewFindViewById, this));
        a0 a0Var = new a0(viewFindViewById2, viewFindViewById3, viewFindViewById, this);
        viewFindViewById2.setOnClickListener(a0Var);
        viewFindViewById3.setOnClickListener(a0Var);
        this.f140669r = new ConcurrentHashMap();
        this.f140670s = new ConcurrentHashMap();
        this.f140671t = new w(this);
        this.f140672u = new b0(this);
        this.f140673v = new v(this);
        this.f140674w = new q3(Looper.getMainLooper());
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<TestPreloadPreviewNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.monitor.FinderStreamMonitorView$notifyListener$1
            {
                this.__eventId = 1434731824;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TestPreloadPreviewNotifyEvent event = (TestPreloadPreviewNotifyEvent) iEvent;
                o.g(event, "event");
                ry ryVar = event.f52228g;
                long j16 = ryVar.f214028c;
                FinderStreamMonitorView finderStreamMonitorView = this.f140679d;
                finderStreamMonitorView.f140675x = j16;
                finderStreamMonitorView.f140676y = ryVar.f214027b;
                int i162 = ryVar.f214026a;
                finderStreamMonitorView.f140677z = i162;
                if (i162 == 1) {
                    long j17 = ryVar.f214029d;
                    if (j17 != 0) {
                        finderStreamMonitorView.f140668q.add(Long.valueOf(j17));
                    }
                }
                FinderStreamMonitorView.f(finderStreamMonitorView);
                return true;
            }
        };
        new IListener<PreloadProcessChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.monitor.FinderStreamMonitorView$listener$1
            {
                this.__eventId = -106021740;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                PreloadProcessChangeEvent event = (PreloadProcessChangeEvent) iEvent;
                o.g(event, "event");
                uo uoVar = event.f51973g;
                String str = uoVar.f214274a;
                if (str != null) {
                    FinderStreamMonitorView finderStreamMonitorView = this.f140678d;
                    q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, str);
                    if (uoVar.f214276c == 2) {
                        qVarA.f226513g = uoVar.f214277d;
                    } else {
                        qVarA.f226508b = uoVar.f214275b;
                        qVarA.f226510d = 1;
                        qVarA.f226511e = uoVar.f214279f;
                        String.valueOf(uoVar.f214278e);
                        qVarA.getClass();
                        DataBuffer dataBuffer = finderStreamMonitorView.f140662h;
                        if (dataBuffer == null) {
                            o.o("data");
                            throw null;
                        }
                        Iterator<T> it = dataBuffer.iterator();
                        while (it.hasNext() && !o.b(FinderStreamMonitorView.c(finderStreamMonitorView, (j5) it.next()).getString(9), uoVar.f214274a)) {
                        }
                    }
                    FinderStreamMonitorView.f(finderStreamMonitorView);
                }
                return true;
            }
        };
        this.A = new j0(this);
    }
}
