package com.tencent.mm.plugin.vlog.ui.widget;

import ab4.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.w2;
import cc4.b1;
import cc4.c1;
import cc4.r;
import cc4.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tb4.c0;
import u3.e;
import u3.j;
import uc4.p;
import uc4.s;
import uc4.t;
import uc4.u;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002 \u0010B\u001d\b\u0007\u0012\u0006\u00108\u001a\u000207\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u00a2\u0006\u0004\b;\u0010<R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u00100\u001a\u00020(2\u0006\u0010)\u001a\u00020(8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00106\u001a\u0004\u0018\u0001012\b\u0010)\u001a\u0004\u0018\u0001018F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/widget/VLogThumbView;", "Landroid/widget/FrameLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "d", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "w", "I", "getScrollCount", "()I", "setScrollCount", "(I)V", "scrollCount", "Luc4/u;", "x", "Luc4/u;", "getSortCallback", "()Luc4/u;", "setSortCallback", "(Luc4/u;)V", "sortCallback", "Ltb4/c0;", "z", "Ltb4/c0;", "getAudioSeekable", "()Ltb4/c0;", "setAudioSeekable", "(Ltb4/c0;)V", "audioSeekable", "Luc4/t;", "L", "Luc4/t;", "getOnSelectCallback", "()Luc4/t;", "setOnSelectCallback", "(Luc4/t;)V", "onSelectCallback", "", "value", "M", "J", "getProgress", "()J", "setProgress", "(J)V", "progress", "Lcc4/s0;", "getThumbFetcherFactory", "()Lcc4/s0;", "setThumbFetcherFactory", "(Lcc4/s0;)V", "thumbFetcherFactory", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class VLogThumbView extends FrameLayout {
    public boolean A;
    public boolean B;
    public final LinkedList C;
    public boolean D;
    public long E;
    public long F;
    public long G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final int f166074J;
    public final int K;

    /* renamed from: L, reason: from kotlin metadata */
    public t onSelectCallback;

    /* renamed from: M, reason: from kotlin metadata */
    public long progress;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final RecyclerView recyclerView;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f166076e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayoutManager f166077f;

    /* renamed from: g, reason: collision with root package name */
    public final r f166078g;

    /* renamed from: h, reason: collision with root package name */
    public int f166079h;

    /* renamed from: i, reason: collision with root package name */
    public long f166080i;

    /* renamed from: m, reason: collision with root package name */
    public long f166081m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f166082n;

    /* renamed from: o, reason: collision with root package name */
    public int f166083o;

    /* renamed from: p, reason: collision with root package name */
    public int f166084p;

    /* renamed from: q, reason: collision with root package name */
    public float f166085q;

    /* renamed from: r, reason: collision with root package name */
    public Runnable f166086r;

    /* renamed from: s, reason: collision with root package name */
    public final c1 f166087s;

    /* renamed from: t, reason: collision with root package name */
    public final c1 f166088t;

    /* renamed from: u, reason: collision with root package name */
    public float f166089u;

    /* renamed from: v, reason: collision with root package name */
    public float f166090v;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public int scrollCount;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public u sortCallback;

    /* renamed from: y, reason: collision with root package name */
    public c0 f166093y;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public c0 audioSeekable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VLogThumbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f166079h = 1;
        this.f166082n = true;
        this.f166085q = 1.0f;
        b1 b1Var = c1.f22851o;
        this.f166087s = b1Var.a(0);
        this.f166088t = b1Var.a(0);
        ViewConfiguration.get(context).getScaledTouchSlop();
        this.C = new LinkedList();
        this.H = -1;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
                VLogThumbView vLogThumbView = this;
                int i17 = vLogThumbView.f166084p + i16;
                if (vLogThumbView.H < 0 || !vLogThumbView.I) {
                    return super.scrollHorizontallyBy(i16, w2Var, e3Var);
                }
                float f16 = vLogThumbView.F * 1.0f;
                float f17 = vLogThumbView.E;
                float f18 = vLogThumbView.f166079h;
                float f19 = i17;
                if (f19 <= Float.valueOf(((((float) vLogThumbView.G) * 1.0f) / f17) * f18).floatValue() && f19 >= Float.valueOf((f16 / f17) * f18).floatValue()) {
                    return super.scrollHorizontallyBy(i16, w2Var, e3Var);
                }
                return 0;
            }
        };
        this.f166077f = linearLayoutManager;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f2178a);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            Object obj = j.f369215a;
            drawable = e.b(context, R.drawable.b97);
        }
        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 63);
        this.f166074J = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 112);
        typedArrayObtainStyledAttributes.recycle();
        RecyclerView recyclerView = new RecyclerView(context, null);
        this.recyclerView = recyclerView;
        recyclerView.setLayoutManager(linearLayoutManager);
        r rVar = new r();
        this.f166078g = rVar;
        recyclerView.setAdapter(rVar);
        recyclerView.setItemAnimator(null);
        recyclerView.setHorizontalFadingEdgeEnabled(true);
        recyclerView.setVerticalFadingEdgeEnabled(false);
        recyclerView.setFadingEdgeLength(getResources().getDimensionPixelSize(R.dimen.f36550dv));
        addView(recyclerView, new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.f36535df), 16));
        ImageView imageView = new ImageView(context);
        this.f166076e = imageView;
        imageView.setImageDrawable(drawable);
        imageView.setVisibility(4);
        addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        setFocusableInTouchMode(false);
        setFocusable(false);
        recyclerView.f(new uc4.o(this));
        recyclerView.P(new p(this));
        new f1(new uc4.r(this)).h(recyclerView);
        rVar.f22895h = new s(this);
    }

    public final void a(int i16, long j16, long j17) {
        m2.j("MicroMsg.VLogThumbView", "selectTrack:" + i16, null);
        this.H = i16;
        this.F = j16;
        this.G = j17;
        if (i16 == -1) {
            clearFocus();
        } else {
            this.f166078g.w(i16);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        super.clearFocus();
        this.f166078g.w(-1);
    }

    public final c0 getAudioSeekable() {
        return this.audioSeekable;
    }

    public final t getOnSelectCallback() {
        return this.onSelectCallback;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final int getScrollCount() {
        return this.scrollCount;
    }

    public final u getSortCallback() {
        return this.sortCallback;
    }

    public final s0 getThumbFetcherFactory() {
        return this.f166078g.f22896i;
    }

    public final void setAudioSeekable(c0 c0Var) {
        this.audioSeekable = c0Var;
    }

    public final void setOnSelectCallback(t tVar) {
        this.onSelectCallback = tVar;
    }

    public final void setProgress(long j16) {
        this.progress = j16;
        if (this.f166082n) {
            if (j16 != this.f166080i) {
                this.recyclerView.a1(((int) ((((j16 - r0) * this.f166079h) * 1.0f) / this.E)) - this.f166084p, 0, null);
                return;
            }
            LinearLayoutManager linearLayoutManager = this.f166077f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView", "setProgress", "(J)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            a.f(linearLayoutManager, "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView", "setProgress", "(J)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            this.f166084p = 0;
        }
    }

    public final void setScrollCount(int i16) {
        this.scrollCount = i16;
    }

    public final void setSortCallback(u uVar) {
        this.sortCallback = uVar;
    }

    public final void setThumbFetcherFactory(s0 s0Var) {
        this.f166078g.f22896i = s0Var;
    }
}
