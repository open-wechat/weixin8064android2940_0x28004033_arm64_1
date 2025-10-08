package bh3;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.qqmail.ui.CompressPreviewUI;
import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class r0 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CompressPreviewUI f16099d;

    public r0(CompressPreviewUI compressPreviewUI) {
        this.f16099d = compressPreviewUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        CompressPreviewUI compressPreviewUI = this.f16099d;
        x0 item = compressPreviewUI.f145653r.getItem(i16);
        String str = item.f16144a;
        x0 x0Var = compressPreviewUI.f145653r.f16166d;
        if (str.equals(x0Var == null ? null : x0Var.f16144a)) {
            compressPreviewUI.L6(compressPreviewUI.f145653r.c());
            ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        boolean z16 = item.f16147d == 1;
        String str2 = item.f16144a;
        if (z16) {
            compressPreviewUI.L6(str2);
            ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (item.f16149f) {
            String[] strArr = {"mailid=" + compressPreviewUI.f145643e, "attachid=" + str2, "compressfilepath=" + compressPreviewUI.f145649n, "texttype=html"};
            Intent intent = new Intent(compressPreviewUI, (Class<?>) MailWebViewUI.class);
            intent.putExtra("uri", "/cgi-bin/viewdocument");
            intent.putExtra("params", strArr);
            intent.putExtra("baseurl", xg3.k0.c());
            intent.putExtra(oa.b.METHOD, "get");
            intent.putExtra("singleColumn", com.tencent.mm.sdk.platformtools.g1.a(item.f16145b));
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, compressPreviewUI.getString(R.string.hrp));
            CompressPreviewUI compressPreviewUI2 = this.f16099d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(compressPreviewUI2, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$1", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            compressPreviewUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(compressPreviewUI2, "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$1", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
