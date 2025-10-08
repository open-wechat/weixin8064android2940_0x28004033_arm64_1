package d75;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ int f208677d;

    /* renamed from: e */
    public final /* synthetic */ View f208678e;

    /* renamed from: f */
    public final /* synthetic */ i f208679f;

    /* renamed from: g */
    public final /* synthetic */ h3 f208680g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i16, View view, i iVar, h3 h3Var) {
        super(1);
        this.f208677d = i16;
        this.f208678e = view;
        this.f208679f = iVar;
        this.f208680g = h3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue() - this.f208677d;
        View view = this.f208678e;
        if (view != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.translationY(iIntValue).alpha(0.0f);
            i iVar = this.f208679f;
            viewPropertyAnimatorAlpha.setDuration(iVar.f7810d).setInterpolator(iVar.f208683u).setListener(new f(iVar, this.f208680g, viewPropertyAnimatorAnimate, view)).start();
        }
        return f0.f319900a;
    }
}
