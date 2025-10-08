package bh3;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import com.tencent.mm.plugin.qqmail.ui.CompressPreviewUI;
import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AttachDownloadPage f15984d;

    public f(AttachDownloadPage attachDownloadPage) {
        this.f15984d = attachDownloadPage;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AttachDownloadPage attachDownloadPage = this.f15984d;
        if (attachDownloadPage.f145611u) {
            Intent intent = new Intent(attachDownloadPage.getContext(), (Class<?>) CompressPreviewUI.class);
            intent.putExtra("mail_id", attachDownloadPage.f145613w);
            intent.putExtra("attach_id", attachDownloadPage.f145614x);
            intent.putExtra("attach_size", attachDownloadPage.f145616z);
            intent.putExtra("attach_name", attachDownloadPage.f145612v);
            AppCompatActivity context = attachDownloadPage.getContext();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "previewAttach", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "previewAttach", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            String[] strArr = {"mailid=" + attachDownloadPage.f145613w, "attachid=" + attachDownloadPage.f145614x, "texttype=html"};
            Intent intent2 = new Intent();
            intent2.putExtra("uri", "/cgi-bin/viewdocument");
            intent2.putExtra("params", strArr);
            intent2.putExtra("baseurl", xg3.k0.c());
            intent2.putExtra(oa.b.METHOD, "get");
            intent2.putExtra("singleColumn", com.tencent.mm.sdk.platformtools.g1.a(attachDownloadPage.f145612v));
            intent2.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, attachDownloadPage.f145612v);
            intent2.setClass(attachDownloadPage, MailWebViewUI.class);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            ie0.a.d(attachDownloadPage, arrayList3.toArray(), "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "previewAttach", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            attachDownloadPage.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(attachDownloadPage, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "previewAttach", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
