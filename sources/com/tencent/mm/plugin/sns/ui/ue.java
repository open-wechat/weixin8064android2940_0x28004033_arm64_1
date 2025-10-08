package com.tencent.mm.plugin.sns.ui;

import android.graphics.BitmapFactory;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMViewPager;
import java.io.IOException;

/* loaded from: classes4.dex */
public class ue implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsBrowseUI f160696d;

    public ue(SnsBrowseUI snsBrowseUI) {
        this.f160696d = snsBrowseUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() throws NumberFormatException, IOException {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4");
        SnsBrowseUI snsBrowseUI = this.f160696d;
        snsBrowseUI.f157061p.getViewTreeObserver().removeOnPreDrawListener(this);
        int width = snsBrowseUI.f157061p.getWidth();
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        snsBrowseUI.f157075l1 = width;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        int height = snsBrowseUI.f157061p.getHeight();
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        snsBrowseUI.f157077p1 = height;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        int width2 = snsBrowseUI.f157061p.getWidth();
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        snsBrowseUI.f157085x0 = width2;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        int height2 = snsBrowseUI.f157061p.getHeight();
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        snsBrowseUI.f157087y0 = height2;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        com.tencent.mm.plugin.sns.model.l4.Na();
        String strR = com.tencent.mm.plugin.sns.model.i1.r(snsBrowseUI.f157061p.getCntMedia());
        if (strR != null) {
            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(strR);
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            int i17 = snsBrowseUI.f157085x0;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            snsBrowseUI.f157087y0 = (int) ((i17 / optionsJ0.outWidth) * optionsJ0.outHeight);
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            int i18 = snsBrowseUI.f157087y0;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            if (i18 > snsBrowseUI.f157061p.getHeight()) {
                int height3 = snsBrowseUI.f157061p.getHeight();
                SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                snsBrowseUI.f157087y0 = height3;
                SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            }
        }
        com.tencent.mm.ui.tools.n3 n3Var = snsBrowseUI.f157081t1;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        int i19 = snsBrowseUI.f157085x0;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        int i26 = snsBrowseUI.f157087y0;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        n3Var.f197277f = i19;
        n3Var.f197278g = i26;
        com.tencent.mm.ui.tools.n3 n3Var2 = snsBrowseUI.f157081t1;
        SnsInfoFlip snsInfoFlip = snsBrowseUI.f157061p;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        ImageView imageView = snsBrowseUI.f157078q1;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        n3Var2.c(snsInfoFlip, imageView, new te(this));
        SnsMethodCalculate.markStartTimeMs("runDragAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        MMViewPager gallery = snsBrowseUI.f157061p.getGallery();
        gallery.setGalleryScaleListener(new ye(snsBrowseUI, gallery));
        SnsMethodCalculate.markEndTimeMs("runDragAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4");
        return true;
    }
}
