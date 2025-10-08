package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.view.View;
import androidx.transition.ChangeTransform;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class q extends AnimatorListenerAdapter {

    /* renamed from: d */
    public boolean f308834d;

    /* renamed from: e */
    public final Matrix f308835e = new Matrix();

    /* renamed from: f */
    public final /* synthetic */ boolean f308836f;

    /* renamed from: g */
    public final /* synthetic */ Matrix f308837g;

    /* renamed from: h */
    public final /* synthetic */ View f308838h;

    /* renamed from: i */
    public final /* synthetic */ t f308839i;

    /* renamed from: m */
    public final /* synthetic */ s f308840m;

    /* renamed from: n */
    public final /* synthetic */ ChangeTransform f308841n;

    public q(ChangeTransform changeTransform, boolean z16, Matrix matrix, View view, t tVar, s sVar) {
        this.f308841n = changeTransform;
        this.f308836f = z16;
        this.f308837g = matrix;
        this.f308838h = view;
        this.f308839i = tVar;
        this.f308840m = sVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f308834d = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z16 = this.f308834d;
        t tVar = this.f308839i;
        View view = this.f308838h;
        if (!z16) {
            if (this.f308836f && this.f308841n.K) {
                Matrix matrix = this.f308835e;
                matrix.set(this.f308837g);
                view.setTag(R.id.oj9, matrix);
                tVar.getClass();
                String[] strArr = ChangeTransform.N;
                view.setTranslationX(tVar.f308850a);
                view.setTranslationY(tVar.f308851b);
                WeakHashMap weakHashMap = g4.o1.f235921a;
                g4.d1.w(view, tVar.f308852c);
                view.setScaleX(tVar.f308853d);
                view.setScaleY(tVar.f308854e);
                view.setRotationX(tVar.f308855f);
                view.setRotationY(tVar.f308856g);
                view.setRotation(tVar.f308857h);
            } else {
                view.setTag(R.id.oj9, null);
                view.setTag(R.id.kp3, null);
            }
        }
        w1.a(view, null);
        tVar.getClass();
        String[] strArr2 = ChangeTransform.N;
        view.setTranslationX(tVar.f308850a);
        view.setTranslationY(tVar.f308851b);
        WeakHashMap weakHashMap2 = g4.o1.f235921a;
        g4.d1.w(view, tVar.f308852c);
        view.setScaleX(tVar.f308853d);
        view.setScaleY(tVar.f308854e);
        view.setRotationX(tVar.f308855f);
        view.setRotationY(tVar.f308856g);
        view.setRotation(tVar.f308857h);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        Matrix matrix = this.f308840m.f308845a;
        Matrix matrix2 = this.f308835e;
        matrix2.set(matrix);
        View view = this.f308838h;
        view.setTag(R.id.oj9, matrix2);
        t tVar = this.f308839i;
        tVar.getClass();
        String[] strArr = ChangeTransform.N;
        view.setTranslationX(tVar.f308850a);
        view.setTranslationY(tVar.f308851b);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.d1.w(view, tVar.f308852c);
        view.setScaleX(tVar.f308853d);
        view.setScaleY(tVar.f308854e);
        view.setRotationX(tVar.f308855f);
        view.setRotationY(tVar.f308856g);
        view.setRotation(tVar.f308857h);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        String[] strArr = ChangeTransform.N;
        View view = this.f308838h;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.d1.w(view, 0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setRotation(0.0f);
    }
}
