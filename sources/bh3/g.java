package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AttachDownloadPage f15991d;

    public g(AttachDownloadPage attachDownloadPage) {
        this.f15991d = attachDownloadPage;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AttachDownloadPage.E;
        AttachDownloadPage attachDownloadPage = this.f15991d;
        AttachDownloadPage.K6(attachDownloadPage, attachDownloadPage.P6(false));
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
