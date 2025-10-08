package dw1;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.exdevice.ui.ExdeviceFollowsUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f216819d;

    public n(s sVar) {
        this.f216819d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s sVar = this.f216819d;
        Intent intent = new Intent(sVar.getActivity(), (Class<?>) ExdeviceFollowsUI.class);
        AppCompatActivity activity = sVar.getActivity();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
