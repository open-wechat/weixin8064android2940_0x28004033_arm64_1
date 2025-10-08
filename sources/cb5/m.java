package cb5;

import android.content.Context;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes10.dex */
public final class m {

    /* renamed from: a */
    public final View f21952a;

    /* renamed from: b */
    public final di5.p f21953b;

    /* renamed from: c */
    public final l f21954c;

    /* renamed from: d */
    public final float f21955d;

    /* renamed from: e */
    public final float f21956e;

    /* renamed from: f */
    public final f f21957f;

    /* renamed from: g */
    public wa5.l f21958g;

    /* renamed from: h */
    public wa5.l f21959h;

    /* renamed from: i */
    public VelocityTracker f21960i;

    /* renamed from: j */
    public int f21961j;

    /* renamed from: k */
    public int f21962k;

    /* renamed from: l */
    public boolean f21963l;

    /* renamed from: m */
    public boolean f21964m;

    /* renamed from: n */
    public wa5.l f21965n;

    /* renamed from: o */
    public int f21966o;

    /* renamed from: p */
    public Float f21967p;

    public m(View view, di5.p canDrag, l onGestureListener) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(canDrag, "canDrag");
        kotlin.jvm.internal.o.g(onGestureListener, "onGestureListener");
        this.f21952a = view;
        this.f21953b = canDrag;
        this.f21954c = onGestureListener;
        this.f21961j = -1;
        this.f21964m = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.f21955d = viewConfiguration.getScaledTouchSlop();
        this.f21956e = viewConfiguration.getScaledMinimumFlingVelocity();
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f21957f = new f(context, new d(new k(this), null, null, 6, null), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb5.m.a(android.view.MotionEvent):void");
    }
}
