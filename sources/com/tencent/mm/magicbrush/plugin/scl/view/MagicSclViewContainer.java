package com.tencent.mm.magicbrush.plugin.scl.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import cl0.a;
import cl0.b;
import cl0.c;
import cl0.d;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import j23.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nk0.x;
import ok0.s;
import ok0.u;
import pk0.f0;
import pk0.r;
import wk0.i;
import wk0.m;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001 B'\b\u0007\u0012\u0006\u0010C\u001a\u00020B\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D\u0012\b\b\u0002\u0010G\u001a\u00020F\u00a2\u0006\u0004\bH\u0010IJ\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0005\u001a\u00020\u0001H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R(\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.RK\u00109\u001a6\u0012\u0004\u0012\u000201\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\b0200j\u001a\u0012\u0004\u0012\u000201\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\b02`48\u0006\u00a2\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R*\u0010A\u001a\u0002012\u0006\u0010:\u001a\u0002018\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@\u00a8\u0006J"}, d2 = {"Lcom/tencent/mm/magicbrush/plugin/scl/view/MagicSclViewContainer;", "Landroid/widget/FrameLayout;", "Lj23/f;", "Lcl0/a;", "getCustomViewContainer", "getCoverViewHolder", "Lok0/u;", "containerDelegate", "Loh5/f0;", "setContainerDelegate", "Lnk0/x;", "<set-?>", "d", "Lnk0/x;", "getFrameSet", "()Lnk0/x;", "frameSet", "f", "Landroid/widget/FrameLayout;", "getCoverViewRoot", "()Landroid/widget/FrameLayout;", "setCoverViewRoot", "(Landroid/widget/FrameLayout;)V", "coverViewRoot", "", "g", "Z", "getUnbindFrameSetOnDetach", "()Z", "setUnbindFrameSetOnDetach", "(Z)V", "unbindFrameSetOnDetach", "Lcl0/b;", "h", "Lcl0/b;", "getViewState", "()Lcl0/b;", "setViewState", "(Lcl0/b;)V", "viewState", "", "i", "J", "getActiveTime", "()J", "setActiveTime", "(J)V", "activeTime", "Ljava/util/HashMap;", "", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "Lkotlin/collections/HashMap;", "m", "Ljava/util/HashMap;", "getOnTouchListeners", "()Ljava/util/HashMap;", "onTouchListeners", "value", "n", "Ljava/lang/String;", "getBizName", "()Ljava/lang/String;", "setBizName", "(Ljava/lang/String;)V", "bizName", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mb-plugin-scl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class MagicSclViewContainer extends FrameLayout implements f {

    /* renamed from: d, reason: from kotlin metadata */
    public x frameSet;

    /* renamed from: e */
    public final a f64667e;

    /* renamed from: f, reason: from kotlin metadata */
    public FrameLayout coverViewRoot;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean unbindFrameSetOnDetach;

    /* renamed from: h, reason: from kotlin metadata */
    public b viewState;

    /* renamed from: i, reason: from kotlin metadata */
    public long activeTime;

    /* renamed from: m, reason: from kotlin metadata */
    public final HashMap onTouchListeners;

    /* renamed from: n, reason: from kotlin metadata */
    public String bizName;

    /* renamed from: o */
    public String f64674o;

    /* renamed from: p */
    public int f64675p;

    /* renamed from: q */
    public u f64676q;

    /* renamed from: r */
    public wk0.u f64677r;

    /* renamed from: s */
    public Runnable f64678s;

    /* renamed from: t */
    public Runnable f64679t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MagicSclViewContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void a(f0 root) {
        o.g(root, "root");
        if (this.f64674o.length() == 0) {
            throw new IllegalStateException("frameSet name not set, forgot call resetFrameSet(name)?");
        }
        x xVar = (x) root.d(this.f64674o).f319907d;
        xVar.h(this);
        xVar.f312509p = this.f64675p;
        this.frameSet = xVar;
        StringBuilder sb6 = new StringBuilder();
        x xVar2 = this.frameSet;
        sb6.append(xVar2 != null ? xVar2.hashCode() : 0);
        sb6.append(" bind:");
        sb6.append(root);
        sb6.append(' ');
        sb6.append(this.frameSet);
        m2.j("MicroMsg.MagicSclViewContainer", sb6.toString(), null);
        c cVar = new c(this);
        this.f64679t = cVar;
        postDelayed(cVar, 1000L);
        this.f64678s = new d(this, root);
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addView(android.view.View r3, int r4, android.view.ViewGroup.LayoutParams r5) {
        /*
            r2 = this;
            super.addView(r3, r4, r5)
            wk0.u r4 = r2.f64677r
            if (r4 == 0) goto L38
            android.widget.ImageView r5 = r4.f392744e
            boolean r0 = r5.isAttachedToWindow()
            if (r0 == 0) goto L12
            r5.bringToFront()
        L12:
            android.view.View r5 = r4.f392745f
            if (r5 == 0) goto L1e
            boolean r0 = r5.isAttachedToWindow()
            r1 = 1
            if (r0 != r1) goto L1e
            goto L1f
        L1e:
            r1 = 0
        L1f:
            if (r1 == 0) goto L26
            if (r5 == 0) goto L26
            r5.bringToFront()
        L26:
            boolean r5 = r3 instanceof com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub
            if (r5 == 0) goto L38
            com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub r3 = (com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub) r3
            r4.f392753n = r3
            if (r3 == 0) goto L38
            wk0.q r5 = new wk0.q
            r5.<init>(r4)
            r3.setSurfaceUpdateListener(r5)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer.addView(android.view.View, int, android.view.ViewGroup$LayoutParams):void");
    }

    public final void b() {
        if (getWidth() == 0) {
            return;
        }
        x xVar = this.frameSet;
        if (xVar != null) {
            xVar.f312499f = dk0.b.a(Integer.valueOf(getWidth()));
        }
        x xVar2 = this.frameSet;
        if (xVar2 != null) {
            xVar2.f312500g = dk0.b.a(Integer.valueOf(getHeight()));
        }
        Runnable runnable = this.f64678s;
        if (runnable != null) {
            runnable.run();
            this.f64678s = null;
        }
    }

    public final void c() {
        m2.j("MicroMsg.MagicSclViewContainer", hashCode() + " invalidate " + this.frameSet, null);
        this.frameSet = null;
    }

    public final void d(String name) {
        o.g(name, "name");
        this.f64674o = name;
        wk0.u uVar = this.f64677r;
        if (uVar != null) {
            uVar.f392742c = name;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            Iterator it = this.onTouchListeners.entrySet().iterator();
            while (it.hasNext()) {
                ((l) ((Map.Entry) it.next()).getValue()).invoke(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        u uVar;
        m2.j("MicroMsg.MagicSclViewContainer", hashCode() + " unbind " + this.frameSet, null);
        x xVar = this.frameSet;
        if (xVar != null && (uVar = this.f64676q) != null) {
            String frameSetId = xVar.f312495b;
            o.g(frameSetId, "frameSetId");
            s sVar = ((r) uVar).f327932a.A;
            if (sVar != null) {
                sVar.X1(frameSetId);
            }
        }
        x xVar2 = this.frameSet;
        if (xVar2 != null) {
            xVar2.i();
        }
        this.frameSet = null;
    }

    public final long getActiveTime() {
        return this.activeTime;
    }

    public final String getBizName() {
        return this.bizName;
    }

    @Override // j23.f
    public FrameLayout getCoverViewHolder() {
        FrameLayout frameLayout = this.coverViewRoot;
        o.d(frameLayout);
        return frameLayout;
    }

    public final FrameLayout getCoverViewRoot() {
        return this.coverViewRoot;
    }

    /* renamed from: getCustomViewContainer, reason: from getter */
    public final a getF64667e() {
        return this.f64667e;
    }

    public final x getFrameSet() {
        return this.frameSet;
    }

    public final HashMap<String, l> getOnTouchListeners() {
        return this.onTouchListeners;
    }

    public final boolean getUnbindFrameSetOnDetach() {
        return this.unbindFrameSetOnDetach;
    }

    public final b getViewState() {
        return this.viewState;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onAttachedToWindow#");
        x xVar = this.frameSet;
        sb6.append(xVar != null ? xVar.f312495b : null);
        m2.j("MicroMsg.MagicSclViewContainer", sb6.toString(), null);
        b bVar = this.viewState;
        this.viewState = b.f24607d;
        this.activeTime = System.currentTimeMillis();
        u uVar = this.f64676q;
        if (uVar != null) {
            ((r) uVar).a(true, bVar);
        }
        x xVar2 = this.frameSet;
        if (xVar2 != null) {
            xVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        u uVar;
        super.onDetachedFromWindow();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onDetachedFromWindow#");
        x xVar = this.frameSet;
        sb6.append(xVar != null ? xVar.f312495b : null);
        sb6.append(' ');
        sb6.append(this.unbindFrameSetOnDetach);
        m2.j("MicroMsg.MagicSclViewContainer", sb6.toString(), null);
        x xVar2 = this.frameSet;
        if (xVar2 != null) {
            xVar2.c();
        }
        b bVar = this.viewState;
        b bVar2 = b.f24608e;
        if (bVar != bVar2) {
            this.viewState = bVar2;
            if (this.frameSet != null && (uVar = this.f64676q) != null) {
                ((r) uVar).a(false, bVar);
            }
        }
        if (this.unbindFrameSetOnDetach) {
            e();
        }
        wk0.u uVar2 = this.f64677r;
        if (uVar2 != null) {
            uVar2.f392743d.removeCallbacks(uVar2.f392751l);
        }
        Runnable runnable = this.f64679t;
        if (runnable == null || getHandler() == null) {
            return;
        }
        getHandler().removeCallbacks(runnable);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        StringBuilder sb6 = new StringBuilder();
        x xVar = this.frameSet;
        sb6.append(xVar != null ? xVar.hashCode() : 0);
        sb6.append(" onLayout: ");
        sb6.append(this.frameSet);
        sb6.append(" width: &");
        sb6.append(getWidth());
        sb6.append(" height:");
        sb6.append(getHeight());
        sb6.append(" left:");
        sb6.append(i16);
        sb6.append(" top:");
        sb6.append(i17);
        sb6.append(" right:");
        sb6.append(i18);
        sb6.append(" bottom:");
        sb6.append(i19);
        sb6.append(" visibility:");
        sb6.append(getVisibility());
        m2.j("MicroMsg.MagicSclViewContainer", sb6.toString(), null);
        b();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int i16) {
        u uVar;
        u uVar2;
        o.g(changedView, "changedView");
        super.onVisibilityChanged(changedView, i16);
        boolean z16 = false;
        if (i16 != 0) {
            if (i16 == 4 || i16 == 8) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(hashCode());
                sb6.append(" onVisibilityChanged detach#");
                x xVar = this.frameSet;
                sb6.append(xVar != null ? xVar.f312495b : null);
                m2.j("MicroMsg.MagicSclViewContainer", sb6.toString(), null);
                x xVar2 = this.frameSet;
                if (!(xVar2 != null && xVar2.f312508o) || xVar2 == null || (uVar2 = this.f64676q) == null) {
                    return;
                }
                ((r) uVar2).a(false, this.viewState);
                return;
            }
            return;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(hashCode());
        sb7.append(" onVisibilityChanged attach#");
        x xVar3 = this.frameSet;
        sb7.append(xVar3 != null ? xVar3.f312495b : null);
        m2.j("MicroMsg.MagicSclViewContainer", sb7.toString(), null);
        x xVar4 = this.frameSet;
        if (xVar4 != null && !xVar4.f312508o) {
            z16 = true;
        }
        if (!z16 || xVar4 == null || (uVar = this.f64676q) == null) {
            return;
        }
        ((r) uVar).a(true, this.viewState);
    }

    public final void setActiveTime(long j16) {
        this.activeTime = j16;
    }

    public final void setBizName(String value) {
        o.g(value, "value");
        this.bizName = value;
        boolean zFa = ((m) ((i) n0.c(i.class))).fa(this.bizName);
        m2.j("MicroMsg.MagicSclViewContainer", "bizName: " + value + ", supportCover: " + zFa, null);
        if (zFa) {
            this.f64677r = new wk0.u(value, this);
        }
    }

    public void setContainerDelegate(u containerDelegate) {
        o.g(containerDelegate, "containerDelegate");
        this.f64676q = containerDelegate;
    }

    public final void setCoverViewRoot(FrameLayout frameLayout) {
        this.coverViewRoot = frameLayout;
    }

    public final void setUnbindFrameSetOnDetach(boolean z16) {
        this.unbindFrameSetOnDetach = z16;
    }

    public final void setViewState(b bVar) {
        o.g(bVar, "<set-?>");
        this.viewState = bVar;
    }

    public /* synthetic */ MagicSclViewContainer(Context context, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicSclViewContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.unbindFrameSetOnDetach = true;
        this.viewState = b.f24607d;
        this.onTouchListeners = new HashMap();
        this.bizName = "";
        this.f64674o = "";
        setBackgroundColor(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.coverViewRoot = frameLayout;
        this.f64667e = new a(frameLayout);
        addView(this.coverViewRoot, new FrameLayout.LayoutParams(-1, -1));
    }
}
