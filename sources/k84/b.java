package k84;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import vj.aa;

/* loaded from: classes9.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f287694d;

    public b(f fVar) {
        this.f287694d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/playapp/basic/minimize/TingPlayAppMinimizeHelper$onCoverClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f287694d;
        m2.j(fVar.f287700p, "TingBaseFloatBallHelper onFloatBallCoverClick %s", fVar.f287701q);
        fVar.k2(aa.f382942e);
        q74.a aVarG2 = fVar.g2();
        if (aVarG2 != null) {
            aVarG2.setOnCoverClickListener(null);
        }
        fVar.f287698n.k();
        ie0.a.h(this, "com/tencent/mm/plugin/ting/playapp/basic/minimize/TingPlayAppMinimizeHelper$onCoverClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
