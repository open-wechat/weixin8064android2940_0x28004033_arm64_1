package kl4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.welab.ui.WelabAppInfoUI;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WelabAppInfoUI f291330d;

    public e(WelabAppInfoUI welabAppInfoUI) {
        this.f291330d = welabAppInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/welab/ui/WelabAppInfoUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = view.getTag().toString();
        Intent intent = new Intent();
        intent.putExtra("nowUrl", string);
        WelabAppInfoUI welabAppInfoUI = this.f291330d;
        intent.putExtra("urlList", (String[]) ((f) welabAppInfoUI.f177894o.getAdapter()).f291331d.toArray(new String[0]));
        Intent intent2 = new Intent();
        intent2.putExtras(intent.getExtras());
        if (intent.getFlags() != 0) {
            intent2.addFlags(intent.getFlags());
        }
        oq4.l.j(welabAppInfoUI, "subapp", ".ui.gallery.GestureGalleryUI", intent2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
