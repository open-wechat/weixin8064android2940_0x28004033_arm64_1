package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import gl.p3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p3 f339505e;

    public z(GameCloudAppDownloadUI gameCloudAppDownloadUI, p3 p3Var) {
        this.f339504d = gameCloudAppDownloadUI;
        this.f339505e = p3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rs1.l.d(this.f339504d.getContext(), this.f339505e.field_appId, y.f339503a);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
