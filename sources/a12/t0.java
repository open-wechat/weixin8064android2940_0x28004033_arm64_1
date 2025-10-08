package a12;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f534d;

    public t0(FavVideoView favVideoView) {
        this.f534d = favVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavVideoView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b1 b1Var = this.f534d.E;
        if (b1Var != null) {
            b1Var.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
