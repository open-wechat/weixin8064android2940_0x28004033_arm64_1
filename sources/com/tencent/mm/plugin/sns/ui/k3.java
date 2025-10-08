package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import wq4.q84;

/* loaded from: classes4.dex */
public class k3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f159640d;

    public k3(o3 o3Var) {
        this.f159640d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooter$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o3 o3Var = this.f159640d;
        if (o3.d(o3Var) != null) {
            d0 d0Var = (d0) o3.d(o3Var);
            d0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onSetBgFinish", "com.tencent.mm.plugin.sns.ui.ArtistBrowseUI$3");
            ArtistBrowseUI artistBrowseUI = d0Var.f158337a;
            q84 cntMedia = artistBrowseUI.f157061p.getCntMedia();
            if (cntMedia == null) {
                SnsMethodCalculate.markEndTimeMs("onSetBgFinish", "com.tencent.mm.plugin.sns.ui.ArtistBrowseUI$3");
            } else {
                tv0.w.d(723);
                if (com.tencent.mm.vfs.w6.k(com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), cntMedia.f408099d) + pw3.x0.L(cntMedia))) {
                    com.tencent.mm.plugin.sns.model.l4.Vc().p(cntMedia);
                    Intent intent = new Intent();
                    intent.setClass(artistBrowseUI, SettingSnsBackgroundUI.class);
                    intent.setFlags(536870912);
                    intent.addFlags(67108864);
                    ArtistBrowseUI artistBrowseUI2 = d0Var.f158337a;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(artistBrowseUI2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistBrowseUI$3", "onSetBgFinish", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    artistBrowseUI2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(artistBrowseUI2, "com/tencent/mm/plugin/sns/ui/ArtistBrowseUI$3", "onSetBgFinish", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    artistBrowseUI.finish();
                    SnsMethodCalculate.markEndTimeMs("onSetBgFinish", "com.tencent.mm.plugin.sns.ui.ArtistBrowseUI$3");
                } else {
                    SnsMethodCalculate.markEndTimeMs("onSetBgFinish", "com.tencent.mm.plugin.sns.ui.ArtistBrowseUI$3");
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooter$4");
    }
}
