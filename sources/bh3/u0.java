package bh3;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import com.tencent.mm.plugin.qqmail.ui.CompressPreviewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class u0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CompressPreviewUI f16126d;

    public u0(CompressPreviewUI compressPreviewUI) {
        this.f16126d = compressPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        CompressPreviewUI compressPreviewUI = this.f16126d;
        Intent intent = new Intent(compressPreviewUI, (Class<?>) AttachDownloadPage.class);
        intent.putExtra("attach_name", compressPreviewUI.f145646h);
        intent.putExtra("mail_id", compressPreviewUI.f145643e);
        intent.putExtra("attach_id", compressPreviewUI.f145644f);
        intent.putExtra("total_size", compressPreviewUI.f145645g);
        intent.putExtra("is_preview", 0);
        intent.putExtra("is_compress", true);
        CompressPreviewUI compressPreviewUI2 = this.f16126d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(compressPreviewUI2, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$4", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        compressPreviewUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(compressPreviewUI2, "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$4", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
