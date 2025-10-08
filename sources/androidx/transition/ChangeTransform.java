package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.HashMap;
import n5.m1;
import n5.o;
import n5.p;
import n5.t;
import n5.u0;
import n5.w1;
import org.xmlpull.v1.XmlPullParser;
import w3.r;

/* loaded from: classes12.dex */
public class ChangeTransform extends Transition {
    public static final String[] N = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    public static final Property P = new o(float[].class, "nonTranslations");
    public static final Property Q = new p(PointF.class, "translations");
    public static final boolean R = true;
    public final boolean K;
    public final boolean L;
    public final Matrix M;

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = true;
        this.L = true;
        this.M = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u0.f308865f);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.K = r.b(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.L = r.b(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void U(m1 m1Var) {
        View view = m1Var.f308818b;
        if (view.getVisibility() == 8) {
            return;
        }
        HashMap map = (HashMap) m1Var.f308817a;
        map.put("android:changeTransform:parent", view.getParent());
        map.put("android:changeTransform:transforms", new t(view));
        Matrix matrix = view.getMatrix();
        map.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.L) {
            Matrix matrix2 = new Matrix();
            w1.f308875a.b((ViewGroup) view.getParent(), matrix2);
            matrix2.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            map.put("android:changeTransform:parentMatrix", matrix2);
            map.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.oj9));
            map.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.f42598kp3));
        }
    }

    @Override // androidx.transition.Transition
    public void g(m1 m1Var) {
        U(m1Var);
    }

    @Override // androidx.transition.Transition
    public void j(m1 m1Var) {
        U(m1Var);
        if (R) {
            return;
        }
        ((ViewGroup) m1Var.f308818b.getParent()).startViewTransition(m1Var.f308818b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01df  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    @Override // androidx.transition.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator o(android.view.ViewGroup r26, n5.m1 r27, n5.m1 r28) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.o(android.view.ViewGroup, n5.m1, n5.m1):android.animation.Animator");
    }

    @Override // androidx.transition.Transition
    public String[] x() {
        return N;
    }
}
