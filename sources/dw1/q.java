package dw1;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.exdevice.ui.ExdeviceLikeUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f216823d;

    public q(s sVar) {
        this.f216823d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s sVar = this.f216823d;
        if (!x8.K0(sVar.f216829d) && !kotlin.jvm.internal.o.b("#", sVar.f216829d)) {
            Intent intent = new Intent(sVar.getActivity(), (Class<?>) ExdeviceLikeUI.class);
            String str = sVar.f216830e;
            if (str == null) {
                str = "";
            }
            intent.putExtra("app_username", str);
            String str2 = sVar.f216829d;
            intent.putExtra("rank_id", str2 != null ? str2 : "");
            intent.putExtra("key_is_like_read_only", true);
            AppCompatActivity activity = sVar.getActivity();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
