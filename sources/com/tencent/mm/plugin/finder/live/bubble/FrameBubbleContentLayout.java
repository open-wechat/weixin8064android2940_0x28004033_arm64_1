package com.tencent.mm.plugin.finder.live.bubble;

import ah0.v;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import fd2.d;
import fd2.e;
import g62.c;
import g62.g;
import g62.h;
import g62.i;
import g62.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import n5.g1;
import n5.j0;
import uh5.a;
import uh5.f;
import v52.j5;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B#\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010#\u001a\u00020\u0005\u00a2\u0006\u0004\b!\u0010$J\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0006\u0010\n\u001a\u00020\tR\u001a\u0010\u000f\u001a\u00020\u00008\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\u00020\u00188B@\u0002X\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/bubble/FrameBubbleContentLayout;", "Landroid/widget/FrameLayout;", "", "Ln5/j0;", "getTargetScene", "", "visibility", "Loh5/f0;", "setVisibility", "Landroid/view/ViewGroup;", "getTargetLayout", "o", "Lcom/tencent/mm/plugin/finder/live/bubble/FrameBubbleContentLayout;", "getSceneRoot", "()Lcom/tencent/mm/plugin/finder/live/bubble/FrameBubbleContentLayout;", "sceneRoot", "Lg62/h;", "p", "Lg62/h;", "getSceneStateListener", "()Lg62/h;", "setSceneStateListener", "(Lg62/h;)V", "sceneStateListener", "", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class FrameBubbleContentLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final j0 f105665d;

    /* renamed from: e, reason: collision with root package name */
    public final j0 f105666e;

    /* renamed from: f, reason: collision with root package name */
    public final String f105667f;

    /* renamed from: g, reason: collision with root package name */
    public Bundle f105668g;

    /* renamed from: h, reason: collision with root package name */
    public Bundle f105669h;

    /* renamed from: i, reason: collision with root package name */
    public int f105670i;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f105671m;

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f105672n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final FrameBubbleContentLayout sceneRoot;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public h sceneStateListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameBubbleContentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: Failed to check method usage
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.MethodNode.getTopParentClass()" because "m" is null
    	at jadx.core.codegen.ClassGen.lambda$skipMethod$4(ClassGen.java:364)
    	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:178)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1708)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
    	at java.base/java.util.stream.ReduceOps$ReduceOp.evaluateSequential(ReduceOps.java:921)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.base/java.util.stream.ReferencePipeline.collect(ReferencePipeline.java:682)
    	at jadx.core.codegen.ClassGen.skipMethod(ClassGen.java:365)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:327)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
     */
    public static final /* synthetic */ String a(FrameBubbleContentLayout frameBubbleContentLayout) {
        return frameBubbleContentLayout.getTAG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTAG() {
        return "FrameBubbleContentLayout_" + this.f105667f + '@' + hashCode();
    }

    public final void b() {
        setVisibility(8);
        e();
    }

    public void c() {
        m2.j(getTAG(), "requestBubbleHide: " + getVisibility(), null);
        ViewParent parent = getParent();
        LinearBubbleAnimateContainer linearBubbleAnimateContainer = parent instanceof LinearBubbleAnimateContainer ? (LinearBubbleAnimateContainer) parent : null;
        if (linearBubbleAnimateContainer != null) {
            v.V(new i(this, linearBubbleAnimateContainer));
        }
    }

    public void d() {
        m2.j(getTAG(), "requestBubbleShow: " + getVisibility(), null);
        ViewParent parent = getParent();
        LinearBubbleAnimateContainer linearBubbleAnimateContainer = parent instanceof LinearBubbleAnimateContainer ? (LinearBubbleAnimateContainer) parent : null;
        if (linearBubbleAnimateContainer != null) {
            v.V(new j(this, linearBubbleAnimateContainer));
        }
    }

    public final void e() {
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("setToSourceScene: ");
        sb6.append(this.f105670i);
        sb6.append(" visibility: ");
        ViewGroup viewGroup = this.f105672n;
        if (viewGroup == null) {
            o.o("targetLayout");
            throw null;
        }
        sb6.append(viewGroup.getVisibility());
        m2.j(tag, sb6.toString(), null);
        if (this.f105670i != 1) {
            ViewGroup viewGroup2 = this.f105671m;
            if (viewGroup2 == null) {
                o.o("sourceLayout");
                throw null;
            }
            if (viewGroup == null) {
                o.o("targetLayout");
                throw null;
            }
            viewGroup2.setVisibility(viewGroup.getVisibility());
            j0 j0Var = this.f105665d;
            if (j0Var != null) {
                g1.c(j0Var, new d(0L, 1, null));
            } else {
                o.o("sourceScene");
                throw null;
            }
        }
    }

    public final void f() {
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("setToTargetScene: ");
        sb6.append(this.f105670i);
        sb6.append(" visibility: ");
        ViewGroup viewGroup = this.f105671m;
        if (viewGroup == null) {
            o.o("sourceLayout");
            throw null;
        }
        sb6.append(viewGroup.getVisibility());
        m2.j(tag, sb6.toString(), null);
        if (this.f105670i != 2) {
            ViewGroup viewGroup2 = this.f105672n;
            if (viewGroup2 == null) {
                o.o("targetLayout");
                throw null;
            }
            if (viewGroup == null) {
                o.o("sourceLayout");
                throw null;
            }
            viewGroup2.setVisibility(viewGroup.getVisibility());
            j0 j0Var = this.f105666e;
            if (j0Var == null) {
                o.o("targetScene");
                throw null;
            }
            e eVar = new e(null);
            eVar.Z(0L);
            g1.c(j0Var, eVar);
        }
    }

    public final Object g(Continuation continuation) {
        h hVar = this.sceneStateListener;
        if (!(hVar != null && hVar.e())) {
            return Boolean.FALSE;
        }
        r rVar = new r(f.b(continuation), 1);
        rVar.j();
        ViewGroup viewGroup = this.f105672n;
        if (viewGroup == null) {
            o.o("targetLayout");
            throw null;
        }
        viewGroup.setVisibility(0);
        m2.j(getTAG(), "startTransition", null);
        j0 j0Var = this.f105666e;
        if (j0Var == null) {
            o.o("targetScene");
            throw null;
        }
        g1.c(j0Var, new e(new g(rVar)));
        Object objI = rVar.i();
        a aVar = a.f373049d;
        return objI;
    }

    public final FrameBubbleContentLayout getSceneRoot() {
        return this.sceneRoot;
    }

    public final h getSceneStateListener() {
        return this.sceneStateListener;
    }

    public final ViewGroup getTargetLayout() {
        ViewGroup viewGroup = this.f105672n;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("targetLayout");
        throw null;
    }

    public final j0 getTargetScene() {
        j0 j0Var = this.f105666e;
        if (j0Var != null) {
            return j0Var;
        }
        o.o("targetScene");
        throw null;
    }

    public final void setSceneStateListener(h hVar) {
        this.sceneStateListener = hVar;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        m2.j(getTAG(), "setVisibility visibility: " + i16, null);
    }

    @Override // android.view.View
    public String toString() {
        return "bubbleName: " + this.f105667f + " sceneMode: " + this.f105670i + " visibility: " + getVisibility() + ' ';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameBubbleContentLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f105667f = "";
        this.sceneRoot = this;
        setClipChildren(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j5.f378533j, i16, 0);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, -1);
            String string = typedArrayObtainStyledAttributes.getString(0);
            this.f105667f = string == null ? "Default" : string;
            View viewInflate = LayoutInflater.from(context).inflate(resourceId, (ViewGroup) this, false);
            o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            this.f105671m = viewGroup;
            viewGroup.setVisibility(8);
            View viewInflate2 = LayoutInflater.from(context).inflate(resourceId2, (ViewGroup) this, false);
            o.e(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) viewInflate2;
            this.f105672n = viewGroup2;
            viewGroup2.setVisibility(8);
            j0 j0Var = new j0(this, viewGroup);
            j0Var.f308806e = new c(this);
            j0Var.f308807f = new g62.d(this);
            this.f105665d = j0Var;
            j0 j0Var2 = new j0(this, viewGroup2);
            j0Var2.f308806e = new g62.e(this);
            j0Var2.f308807f = new g62.f(this);
            this.f105666e = j0Var2;
            typedArrayObtainStyledAttributes.recycle();
        }
        b();
    }
}
