package d75;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ View f208655d;

    /* renamed from: e */
    public final /* synthetic */ int f208656e;

    /* renamed from: f */
    public final /* synthetic */ i f208657f;

    /* renamed from: g */
    public final /* synthetic */ h3 f208658g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view, int i16, i iVar, h3 h3Var) {
        super(1);
        this.f208655d = view;
        this.f208656e = i16;
        this.f208657f = iVar;
        this.f208658g = h3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        View view = this.f208655d;
        if (view != null) {
            view.setTranslationY(iIntValue - this.f208656e);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.translationY(0.0f).alpha(1.0f);
            i iVar = this.f208657f;
            viewPropertyAnimatorAlpha.setDuration(iVar.f7809c).setInterpolator(iVar.f208683u).setListener(new a(iVar, this.f208658g, view, viewPropertyAnimatorAnimate)).start();
        }
        return f0.f319900a;
    }
}
