package te2;

import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f364048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f364049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f364050f;

    public r(w wVar, MMActivity mMActivity, View view) {
        this.f364048d = wVar;
        this.f364049e = mMActivity;
        this.f364050f = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftSelectorPanel$1$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        us4.i.c(this.f364048d.f364096c, null, new q(this.f364049e, this.f364050f, null), 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftSelectorPanel$1$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
