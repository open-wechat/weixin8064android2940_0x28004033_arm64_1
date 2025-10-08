package ip0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.AdjustSeekBar;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f271799d;

    /* renamed from: e */
    public final /* synthetic */ a f271800e;

    public d(g gVar, a aVar) {
        this.f271799d = gVar;
        this.f271800e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/subpanels/color/ColorAdjPanel$setupViews$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f271799d;
        a aVar = gVar.T;
        a aVar2 = this.f271800e;
        if (!o.b(aVar, aVar2)) {
            ViewGroup viewGroup = gVar.M;
            if (viewGroup == null) {
                o.o("seekbarContainer");
                throw null;
            }
            viewGroup.setVisibility(0);
            ViewGroup viewGroup2 = gVar.M;
            if (viewGroup2 == null) {
                o.o("seekbarContainer");
                throw null;
            }
            viewGroup2.setEnabled(true);
            a aVar3 = gVar.T;
            if (aVar3 != null) {
                aVar3.f271791b.setSelected(false);
            }
            aVar2.f271791b.setSelected(true);
            gVar.T = aVar2;
            gVar.L(aVar2.f271793d);
            AdjustSeekBar adjustSeekBar = gVar.N;
            if (adjustSeekBar == null) {
                o.o("seekbar");
                throw null;
            }
            adjustSeekBar.setProgress(aVar2.f271793d);
            AdjustSeekBar adjustSeekBar2 = gVar.N;
            if (adjustSeekBar2 == null) {
                o.o("seekbar");
                throw null;
            }
            adjustSeekBar2.getOnProgressChangedCallback().clear();
            AdjustSeekBar adjustSeekBar3 = gVar.N;
            if (adjustSeekBar3 == null) {
                o.o("seekbar");
                throw null;
            }
            adjustSeekBar3.getOnProgressChangedCallback().add(new c(aVar2, gVar));
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/subpanels/color/ColorAdjPanel$setupViews$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
