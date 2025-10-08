package qs1;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.model.j1;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import gx.c2;
import hx.a2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f339500e;

    public w(GameCloudAppDownloadUI gameCloudAppDownloadUI, long j16) {
        this.f339499d = gameCloudAppDownloadUI;
        this.f339500e = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = GameCloudAppDownloadUI.f91857n;
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339499d;
        gameCloudAppDownloadUI.N6().f272315k.setVisibility(0);
        a2 a2Var = (a2) n0.c(a2.class);
        AppCompatActivity context = gameCloudAppDownloadUI.getContext();
        long j16 = this.f339500e;
        v vVar = new v();
        ((c2) a2Var).getClass();
        j1.f(context, j16, false, false, false, vVar);
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = gameCloudAppDownloadUI.f91861h;
        if (cloudGameAppInfoWrapper == null) {
            kotlin.jvm.internal.o.o("mAppInfoWrapper");
            throw null;
        }
        GameCloudAppDownloadUI.M6(gameCloudAppDownloadUI, cloudGameAppInfoWrapper.f91572g, cloudGameAppInfoWrapper.f91571f, cloudGameAppInfoWrapper.f91570e, false);
        rs1.s sVar = rs1.s.f348964a;
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper2 = gameCloudAppDownloadUI.f91861h;
        if (cloudGameAppInfoWrapper2 == null) {
            kotlin.jvm.internal.o.o("mAppInfoWrapper");
            throw null;
        }
        sVar.c(23L, cloudGameAppInfoWrapper2.f91570e, cloudGameAppInfoWrapper2.f91573h.f91556f, cloudGameAppInfoWrapper2.f91571f);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
