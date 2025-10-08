package dw1;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.exdevice.ui.SportHistoryUI;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f216821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f216822e;

    public p(s sVar, String str) {
        this.f216821d = sVar;
        this.f216822e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s sVar = this.f216821d;
        sVar.getClass();
        Intent intent = new Intent(sVar.getActivity(), (Class<?>) SportHistoryUI.class);
        intent.putExtra(d4.COL_USERNAME, this.f216822e);
        AppCompatActivity activity = sVar.getActivity();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC", "startSportHistoryActivity", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC", "startSportHistoryActivity", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
