package wa2;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import qb2.h4;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f390185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar) {
        super(0);
        this.f390185d = wVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        h4 h4VarG;
        w wVar = this.f390185d;
        k0 k0VarY = wVar.f390188b.Y();
        if (k0VarY != null && (h4VarG = k0VarY.G()) != null) {
            wVar.b().a(0);
            wVar.c().b(8);
            if (h4VarG.f334438e == 5) {
                m mVarB = wVar.b();
                mVarB.f390158e.setVisibility(0);
                mVarB.f390159f.setVisibility(8);
                mVarB.f390156c.setVisibility(4);
                mVarB.f390155b.setVisibility(4);
            } else {
                m mVarB2 = wVar.b();
                mVarB2.f390158e.setVisibility(8);
                mVarB2.f390159f.setVisibility(0);
                mVarB2.f390156c.setVisibility(0);
                mVarB2.f390155b.setVisibility(0);
            }
            m mVarB3 = wVar.b();
            int i16 = h4VarG.f334440g;
            int i17 = h4VarG.f334441h;
            int i18 = h4VarG.f334446m;
            mVarB3.f390162i = i16;
            mVarB3.f390163j = i18;
            TextView textView = mVarB3.f390160g;
            View view = mVarB3.f390154a;
            if (i16 == 2 && i18 == 0) {
                String string = view.getContext().getResources().getString(R.string.dzo);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                textView.setText(string);
            } else {
                String string2 = view.getContext().getResources().getString(R.string.d6r);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                textView.setText(string2);
            }
            TextView textView2 = mVarB3.f390157d;
            TextView textView3 = mVarB3.f390155b;
            if (i17 == 1) {
                mVarB3.b();
                textView3.setText(view.getContext().getString(R.string.f47387d72));
                textView2.setText(view.getContext().getString(R.string.lje));
            } else {
                mVarB3.b();
                textView3.setText(view.getContext().getString(R.string.f47387d72));
                textView2.setText(view.getContext().getString(R.string.ljg));
            }
            View view2 = mVarB3.f390161h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget$AcceptViewHolder", "onBindBattleMode", "(III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget$AcceptViewHolder", "onBindBattleMode", "(III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(0);
        }
        wVar.b().f390154a.animate().translationX(0.0f).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(null).start();
        return oh5.f0.f319900a;
    }
}
