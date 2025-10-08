package qz0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactIntroUI;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindGoogleContactIntroUI f340972d;

    public b(BindGoogleContactIntroUI bindGoogleContactIntroUI) {
        this.f340972d = bindGoogleContactIntroUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindGoogleContactIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindGoogleContactIntroUI bindGoogleContactIntroUI = this.f340972d;
        Intent intent = new Intent(bindGoogleContactIntroUI, (Class<?>) BindGoogleContactUI.class);
        intent.putExtra("enter_scene", bindGoogleContactIntroUI.f68699p);
        BindGoogleContactIntroUI bindGoogleContactIntroUI2 = this.f340972d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(bindGoogleContactIntroUI2, arrayList2.toArray(), "com/tencent/mm/plugin/account/bind/ui/BindGoogleContactIntroUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        bindGoogleContactIntroUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(bindGoogleContactIntroUI2, "com/tencent/mm/plugin/account/bind/ui/BindGoogleContactIntroUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindGoogleContactIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
