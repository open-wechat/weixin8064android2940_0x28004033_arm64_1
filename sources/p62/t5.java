package p62;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325142d;

    public t5(l8 l8Var) {
        this.f325142d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f325142d;
        l8Var.U3().setIconColor(l8Var.getContext().getResources().getColor(R.color.Brand_100));
        l8Var.V3().setIconColor(l8Var.getContext().getResources().getColor(R.color.aby));
        l8Var.W3().setVisibility(4);
        l8.D3(l8Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
