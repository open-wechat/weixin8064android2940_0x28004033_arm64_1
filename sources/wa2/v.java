package wa2;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.tencent.mm.R;
import qb2.h4;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f390186d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(0);
        this.f390186d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        h4 h4VarG;
        w wVar = this.f390186d;
        k0 k0VarY = wVar.f390188b.Y();
        if (k0VarY != null && (h4VarG = k0VarY.G()) != null) {
            wVar.c().b(0);
            wVar.b().a(8);
            n nVarC = wVar.c();
            int i16 = h4VarG.f334440g;
            int i17 = h4VarG.f334441h;
            int i18 = h4VarG.f334446m;
            nVarC.f390168e = i16;
            nVarC.f390169f = i18;
            TextView textView = nVarC.f390167d;
            TextView textView2 = nVarC.f390166c;
            View view = nVarC.f390164a;
            if (i17 == 1) {
                textView2.setText(view.getContext().getString(R.string.f47385d70));
                nVarC.a();
                textView.setText(view.getContext().getString(R.string.lje));
            } else {
                textView2.setText(view.getContext().getString(R.string.f47385d70));
                nVarC.a();
                textView.setText(view.getContext().getString(R.string.ljg));
            }
        }
        wVar.c().f390164a.animate().translationX(0.0f).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(null).start();
        return oh5.f0.f319900a;
    }
}
