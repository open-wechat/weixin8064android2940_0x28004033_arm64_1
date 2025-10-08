package qs1;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import gx.c2;
import hx.a2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f339494e;

    public q(GameCloudAppDownloadUI gameCloudAppDownloadUI, long j16) {
        this.f339493d = gameCloudAppDownloadUI;
        this.f339494e = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = GameCloudAppDownloadUI.f91857n;
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339493d;
        gameCloudAppDownloadUI.N6().f272315k.setVisibility(8);
        ((c2) ((a2) n0.c(a2.class))).aa(gameCloudAppDownloadUI.getContext(), this.f339494e, true, true, new p());
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
