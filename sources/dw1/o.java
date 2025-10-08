package dw1;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.exdevice.ui.ExdeviceProfileUI;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes7.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f216820d;

    public o(s sVar) {
        this.f216820d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s sVar = this.f216820d;
        if (sVar.getActivity() instanceof ExdeviceProfileUI) {
            AppCompatActivity activity = sVar.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.exdevice.ui.ExdeviceProfileUI");
            ExdeviceProfileUI exdeviceProfileUI = (ExdeviceProfileUI) activity;
            m14.g.a(17);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(exdeviceProfileUI.f93761f);
            j1.n().f345592b.g(new tv1.h(arrayList2, exdeviceProfileUI.I));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
