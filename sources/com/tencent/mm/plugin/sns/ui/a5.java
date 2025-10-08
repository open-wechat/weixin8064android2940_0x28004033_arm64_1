package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class a5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f157992d;

    public a5(b5 b5Var) {
        this.f157992d = b5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LinkWidget$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/LinkWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        b5 b5Var = this.f157992d;
        String str = b5Var.f158093h0;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.LinkWidget");
            boolean z16 = b5Var.f158124x;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.LinkWidget");
            if (!z16) {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.LinkWidget");
                boolean z17 = b5Var.f158126y;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.LinkWidget");
                if (!z17) {
                    SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.LinkWidget");
                    boolean z18 = b5Var.f158128z;
                    SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.LinkWidget");
                    if (!z18 && !b5Var.f159994d.getIntent().getBooleanExtra("KSnsUploadDisableLinkClick", false)) {
                        nt0.i2 i2VarC = nt0.k2.d().c(b5Var.K, true);
                        if (!i2VarC.a("_DATA_CENTER_ITEM_SHOW_TYPE")) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LinkWidget", "adlink url " + b5Var.f158090g, null);
                            Intent intent = new Intent();
                            intent.putExtra("rawUrl", b5Var.f158090g);
                            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent, b5Var.f159994d);
                            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/LinkWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LinkWidget$1");
                            return;
                        }
                        int iE = i2VarC.e("_DATA_CENTER_ITEM_SHOW_TYPE", -1);
                        int iE2 = i2VarC.e("_DATA_SHOW_NATIVE_PAGE", -1);
                        if (iE == 5 && iE == 16 && iE2 == 1 && b5Var.f159994d.getIntent().getBundleExtra("BizVideoDetailUIExtras") != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LinkWidget", "goto native video", null);
                            Intent intent2 = new Intent();
                            intent2.putExtras(b5Var.f159994d.getIntent().getBundleExtra("BizVideoDetailUIExtras"));
                            View viewFindViewById = view.findViewById(R.id.h9t);
                            if (viewFindViewById != null) {
                                int width = viewFindViewById.getWidth();
                                int height = viewFindViewById.getHeight();
                                int[] iArr = new int[2];
                                viewFindViewById.getLocationInWindow(iArr);
                                intent2.putExtra("img_gallery_width", width).putExtra("img_gallery_height", height).putExtra("img_gallery_left", iArr[0]).putExtra("img_gallery_top", iArr[1]);
                            }
                            intent2.addFlags(268435456);
                            oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "brandservice", ".ui.timeline.video.BizVideoDetailUI", intent2, null);
                            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/LinkWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LinkWidget$1");
                            return;
                        }
                        ((xb0.f4) ((yb0.l3) bv4.n0.c(yb0.l3.class))).getClass();
                        com.tencent.mm.sdk.platformtools.m6 m6Var = com.tencent.mm.pluginsdk.ui.tools.z8.f181549a;
                        Intent intent3 = new Intent();
                        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
                        String str2 = b5Var.f158090g;
                        ((rj1.f0) uVar).getClass();
                        if (!((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).M(b5Var.f159994d, rn0.f0.a(str2, 2, 10000, iCurrentTimeMillis), iE, true, 2, 10000, intent3)) {
                            intent3.putExtra("rawUrl", b5Var.f158090g);
                            oq4.l.j(b5Var.f159994d, "webview", ".ui.tools.WebViewUI", intent3, null);
                        }
                        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/LinkWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LinkWidget$1");
                        return;
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/LinkWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LinkWidget$1");
    }
}
