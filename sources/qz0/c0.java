package qz0;

import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindLinkedInUI f340982d;

    public c0(BindLinkedInUI bindLinkedInUI) {
        this.f340982d = bindLinkedInUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BindLinkedInUI.F;
        this.f340982d.L6();
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
