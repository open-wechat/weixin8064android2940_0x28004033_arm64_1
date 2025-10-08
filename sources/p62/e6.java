package p62;

import android.view.View;
import java.util.ArrayList;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class e6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f324716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f324717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x62.h f324718f;

    public e6(l8 l8Var, rv1 rv1Var, x62.h hVar) {
        this.f324716d = l8Var;
        this.f324717e = rv1Var;
        this.f324718f = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initView$9$2$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x62.h hVar = this.f324718f;
        this.f324716d.J3(this.f324717e, hVar.M.getText().toString());
        hVar.z();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initView$9$2$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
