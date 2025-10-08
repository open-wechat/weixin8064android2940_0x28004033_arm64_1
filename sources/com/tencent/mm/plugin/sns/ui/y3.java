package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import wq4.q84;

/* loaded from: classes4.dex */
public class y3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f161717d;

    public y3(p3 p3Var) {
        this.f161717d = p3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$8");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooterNew$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p3 p3Var = this.f161717d;
        if (p3.d(p3Var) != null) {
            c0 c0Var = (c0) p3.d(p3Var);
            c0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onSetBgFinish", "com.tencent.mm.plugin.sns.ui.ArtistBrowseUI$2");
            ArtistBrowseUI artistBrowseUI = c0Var.f158250a;
            q84 cntMedia = artistBrowseUI.f157061p.getCntMedia();
            if (cntMedia == null) {
                SnsMethodCalculate.markEndTimeMs("onSetBgFinish", "com.tencent.mm.plugin.sns.ui.ArtistBrowseUI$2");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ArtistBrowseUI", "set bg the meida id " + cntMedia.f408099d + " path:", null);
                tv0.w.d(723);
                if (com.tencent.mm.vfs.w6.k(com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), cntMedia.f408099d) + pw3.x0.L(cntMedia))) {
                    com.tencent.mm.plugin.sns.model.l4.Vc().p(cntMedia);
                    Intent intent = new Intent();
                    intent.setClass(artistBrowseUI, SettingSnsBackgroundUI.class);
                    intent.setFlags(536870912);
                    intent.addFlags(67108864);
                    ArtistBrowseUI artistBrowseUI2 = c0Var.f158250a;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(artistBrowseUI2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistBrowseUI$2", "onSetBgFinish", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    artistBrowseUI2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(artistBrowseUI2, "com/tencent/mm/plugin/sns/ui/ArtistBrowseUI$2", "onSetBgFinish", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    artistBrowseUI.finish();
                    SnsMethodCalculate.markEndTimeMs("onSetBgFinish", "com.tencent.mm.plugin.sns.ui.ArtistBrowseUI$2");
                } else {
                    SnsMethodCalculate.markEndTimeMs("onSetBgFinish", "com.tencent.mm.plugin.sns.ui.ArtistBrowseUI$2");
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$8");
    }
}
