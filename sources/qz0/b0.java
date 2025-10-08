package qz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindLinkedInUI f340973d;

    public b0(BindLinkedInUI bindLinkedInUI) {
        this.f340973d = bindLinkedInUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindLinkedInUI bindLinkedInUI = this.f340973d;
        tw4.e1.t(bindLinkedInUI, bindLinkedInUI.getString(R.string.beg), null, new z(this), new a0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
