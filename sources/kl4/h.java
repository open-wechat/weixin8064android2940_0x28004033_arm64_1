package kl4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.welab.ui.WelabMainUI;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.ArrayList;
import tq4.lf;

/* loaded from: classes.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WelabMainUI f291334d;

    public h(WelabMainUI welabMainUI) {
        this.f291334d = welabMainUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/welab/ui/WelabMainUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, view.getResources().getString(R.string.l_d));
        intent.putExtra("rawUrl", this.f291334d.getContext().getString(R.string.l_9, k2.d(), Integer.valueOf(lf.f366626g)));
        intent.putExtra("showShare", false);
        oq4.l.j(view.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/welab/ui/WelabMainUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
