package b45;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.tools.ShowImageUI;
import com.tencent.mm.ui.transmit.ShareImageSelectorUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class b7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareImageSelectorUI f11993d;

    public b7(ShareImageSelectorUI shareImageSelectorUI) {
        this.f11993d = shareImageSelectorUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/ShareImageSelectorUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ShareImageSelectorUI.f197674n;
        ShareImageSelectorUI shareImageSelectorUI = this.f11993d;
        shareImageSelectorUI.getClass();
        Intent intent = new Intent(shareImageSelectorUI, (Class<?>) ShowImageUI.class);
        intent.putExtra("key_image_path", shareImageSelectorUI.f197675e);
        intent.putExtra("show_menu", false);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(shareImageSelectorUI, arrayList2.toArray(), "com/tencent/mm/ui/transmit/ShareImageSelectorUI", "showImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        shareImageSelectorUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(shareImageSelectorUI, "com/tencent/mm/ui/transmit/ShareImageSelectorUI", "showImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/ui/transmit/ShareImageSelectorUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
