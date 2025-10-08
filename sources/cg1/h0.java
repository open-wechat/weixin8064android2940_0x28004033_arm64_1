package cg1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f23601d;

    public h0(y0 y0Var) {
        this.f23601d = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        y0 y0Var = this.f23601d;
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, y0Var.f23641d.getString(R.string.a8v));
        intent.putExtra("rawUrl", y0Var.f23641d.getString(R.string.a8u, k2.d()));
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", true);
        oq4.l.j(y0Var.f23641d, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
