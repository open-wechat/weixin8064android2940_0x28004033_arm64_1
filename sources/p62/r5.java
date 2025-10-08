package p62;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.o50;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class r5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325102d;

    public r5(l8 l8Var) {
        this.f325102d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f325102d;
        l8.b4(l8Var, 10, 0, 2, null);
        ob obVar = l8Var.f324936s1;
        rv1 rv1Var = obVar.f325028b;
        Integer numValueOf = rv1Var != null ? Integer.valueOf(rv1Var.getInteger(18)) : null;
        rv1 rv1Var2 = l8Var.f324924l1;
        if (rv1Var2 == null) {
            rv1Var2 = obVar.f325028b;
        }
        if (rv1Var2 != null) {
            ((o50) ((oh5.n) l8Var.W).getValue()).Q(rv1Var2, 1, new q5(numValueOf, l8Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
