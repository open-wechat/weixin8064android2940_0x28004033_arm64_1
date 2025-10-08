package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f339501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339502e;

    public x(long j16, GameCloudAppDownloadUI gameCloudAppDownloadUI) {
        this.f339501d = j16;
        this.f339502e = gameCloudAppDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rs1.l.a(this.f339501d, false, null);
        rs1.s sVar = rs1.s.f348964a;
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = this.f339502e.f91861h;
        if (cloudGameAppInfoWrapper == null) {
            kotlin.jvm.internal.o.o("mAppInfoWrapper");
            throw null;
        }
        String str = cloudGameAppInfoWrapper.f91570e;
        if (cloudGameAppInfoWrapper == null) {
            kotlin.jvm.internal.o.o("mAppInfoWrapper");
            throw null;
        }
        String str2 = cloudGameAppInfoWrapper.f91573h.f91556f;
        if (cloudGameAppInfoWrapper == null) {
            kotlin.jvm.internal.o.o("mAppInfoWrapper");
            throw null;
        }
        sVar.c(44L, str, str2, cloudGameAppInfoWrapper.f91571f);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
