package iy3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.SnsUserUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import q90.t4;
import r90.p4;

/* loaded from: classes4.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f275109d;

    public f(g gVar, i iVar) {
        this.f275109d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumTimelineHolder$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/album/SnsAlbumAdapter$SnsAlbumTimelineHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f275109d.f275110d;
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("goMyTimeline", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        ((t4) ((p4) n0.c(p4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("jumpToFlutterSnsUserUI", "com.tencent.mm.feature.sns.SnsFeatureService");
        Context context = iVar.f275119e;
        kotlin.jvm.internal.o.g(context, "context");
        String userName = iVar.f275122h;
        kotlin.jvm.internal.o.g(userName, "userName");
        SnsMethodCalculate.markStartTimeMs("useFlutter", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markEndTimeMs("useFlutter", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markEndTimeMs("jumpToFlutterSnsUserUI", "com.tencent.mm.feature.sns.SnsFeatureService");
        Intent intent = new Intent(context, (Class<?>) SnsUserUI.class);
        intent.putExtra("sns_userName", userName);
        intent.putExtra("sns_rpt_scene", 21);
        Context context2 = iVar.f275119e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/album/SnsAlbumAdapter", "goMyTimeline", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/sns/ui/album/SnsAlbumAdapter", "goMyTimeline", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("goMyTimeline", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/album/SnsAlbumAdapter$SnsAlbumTimelineHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumTimelineHolder$1");
    }
}
