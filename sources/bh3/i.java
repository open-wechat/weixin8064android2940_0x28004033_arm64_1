package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AttachDownloadPage f16020d;

    public i(AttachDownloadPage attachDownloadPage) {
        this.f16020d = attachDownloadPage;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AttachDownloadPage attachDownloadPage = this.f16020d;
        if (attachDownloadPage.B == 3) {
            AttachDownloadPage.K6(attachDownloadPage, attachDownloadPage.P6(false));
        } else {
            attachDownloadPage.Q6();
            attachDownloadPage.D = 0;
            attachDownloadPage.M6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
