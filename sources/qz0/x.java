package qz0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindLinkedInUI f341164d;

    public x(BindLinkedInUI bindLinkedInUI) {
        this.f341164d = bindLinkedInUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindLinkedInUI bindLinkedInUI = this.f341164d;
        if (!bindLinkedInUI.f68719i) {
            bindLinkedInUI.getClass();
            Intent intent = new Intent();
            intent.putExtra("rawUrl", "http://www.linkedin.com/bind/plugin/");
            intent.putExtra("geta8key_username", nt0.w1.s());
            if (bindLinkedInUI.f68720m) {
                intent.putExtra("geta8key_scene", 3);
            } else {
                intent.putExtra("geta8key_scene", 8);
            }
            oq4.l.n(bindLinkedInUI, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, 100);
        } else if (bindLinkedInUI.f68715e) {
            tw4.e1.t(bindLinkedInUI, bindLinkedInUI.getString(R.string.bee), null, new v(this), new w(this));
        } else {
            bindLinkedInUI.K6(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
