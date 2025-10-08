package p62;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325118d;

    public s5(l8 l8Var) {
        this.f325118d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f325118d;
        l8Var.V3().setIconColor(l8Var.getContext().getResources().getColor(R.color.Brand_100));
        l8Var.W3().setVisibility(0);
        int iA = pb.f325059a.a(l8Var.f324929p0);
        int i16 = l8Var.A1;
        if (i16 != iA) {
            l8Var.I3(false, i16);
        }
        l8Var.I3(true, iA);
        l8Var.A1 = iA;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
