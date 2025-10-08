package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AttachDownloadPage f15964d;

    public d(AttachDownloadPage attachDownloadPage) {
        this.f15964d = attachDownloadPage;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AttachDownloadPage attachDownloadPage = this.f15964d;
        attachDownloadPage.B = 2;
        ((ug3.s) ((xg3.t) bv4.n0.c(xg3.t.class))).aa().b(attachDownloadPage.C);
        attachDownloadPage.C = 0L;
        attachDownloadPage.R6();
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
