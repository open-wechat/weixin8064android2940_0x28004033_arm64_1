package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AttachDownloadPage f15972d;

    public e(AttachDownloadPage attachDownloadPage) {
        this.f15972d = attachDownloadPage;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AttachDownloadPage attachDownloadPage = this.f15972d;
        attachDownloadPage.D = 0;
        attachDownloadPage.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
