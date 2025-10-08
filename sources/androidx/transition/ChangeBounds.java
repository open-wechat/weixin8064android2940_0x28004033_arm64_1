package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import g4.a1;
import g4.o1;
import g4.z0;
import java.util.HashMap;
import java.util.WeakHashMap;
import n5.a;
import n5.b;
import n5.c;
import n5.d;
import n5.e;
import n5.f;
import n5.i0;
import n5.m1;
import n5.u0;
import w3.r;

/* loaded from: classes12.dex */
public class ChangeBounds extends Transition {
    public static final String[] L = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property M;
    public static final Property N;
    public static final Property P;
    public static final Property Q;
    public static final Property R;
    public static final i0 S;
    public boolean K;

    static {
        new a(PointF.class, "boundsOrigin");
        M = new b(PointF.class, "topLeft");
        N = new c(PointF.class, "bottomRight");
        P = new d(PointF.class, "bottomRight");
        Q = new e(PointF.class, "topLeft");
        R = new f(PointF.class, "position");
        S = new i0();
    }

    public ChangeBounds() {
        this.K = false;
    }

    public final void U(m1 m1Var) {
        View view = m1Var.f308818b;
        WeakHashMap weakHashMap = o1.f235921a;
        if (!a1.c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = (HashMap) m1Var.f308817a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", m1Var.f308818b.getParent());
        if (this.K) {
            map.put("android:changeBounds:clip", z0.a(view));
        }
    }

    @Override // androidx.transition.Transition
    public void g(m1 m1Var) {
        U(m1Var);
    }

    @Override // androidx.transition.Transition
    public void j(m1 m1Var) {
        U(m1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x01b7  */
    @Override // androidx.transition.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator o(android.view.ViewGroup r21, n5.m1 r22, n5.m1 r23) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeBounds.o(android.view.ViewGroup, n5.m1, n5.m1):android.animation.Animator");
    }

    @Override // androidx.transition.Transition
    public String[] x() {
        return L;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u0.f308862c);
        boolean zB = r.b(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        this.K = zB;
    }
}
