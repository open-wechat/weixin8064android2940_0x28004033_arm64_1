package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class s3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68582d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(LaunchAAUI launchAAUI) {
        super(false);
        this.f68582d = launchAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ImageView imageView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "click switch button", null);
        LaunchAAUI launchAAUI = this.f68582d;
        launchAAUI.hideTenpayKB();
        launchAAUI.hideVKB();
        int i16 = LaunchAAUI.K1;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) launchAAUI.getContext(), 1, false);
        View viewInflate = launchAAUI.getLayoutInflater().inflate(R.layout.bnm, (ViewGroup) null);
        oj.o0(((TextView) viewInflate.findViewById(R.id.htn)).getPaint(), 0.8f);
        viewInflate.findViewById(R.id.f43524od4).setImportantForAccessibility(2);
        ((ImageView) viewInflate.findViewById(R.id.aa_)).setOnClickListener(new v4(launchAAUI, i1Var));
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.hto);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.htp);
        viewGroup.setAccessibilityDelegate(new w4(launchAAUI));
        viewGroup.setOnClickListener(new x4(launchAAUI, imageView2, i1Var));
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.htq);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(R.id.htr);
        viewGroup2.setOnClickListener(new y4(launchAAUI, imageView3, i1Var));
        viewGroup2.setAccessibilityDelegate(new z4(launchAAUI));
        ViewGroup viewGroup3 = (ViewGroup) viewInflate.findViewById(R.id.hts);
        View viewFindViewById = viewInflate.findViewById(R.id.htt);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.htu);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "aaPayCustomizeOpen switch is \uff1a%s", Boolean.TRUE);
        if (launchAAUI.Z6()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "!isOpenAAPayCustomize() || fromThirdParty()\uff0cdont show cumstomize", null);
            viewGroup3.setVisibility(8);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            imageView = imageView4;
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/LaunchAAUI", "showAAPaySelectDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/aa/ui/LaunchAAUI", "showAAPaySelectDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            imageView = imageView4;
        }
        viewGroup3.setOnClickListener(new a5(launchAAUI, imageView, i1Var));
        viewGroup3.setAccessibilityDelegate(new b5(launchAAUI));
        i1Var.f198461i = new d5(launchAAUI, i1Var, viewInflate);
        if (launchAAUI.f68322i == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 1);
            imageView2.setVisibility(0);
            imageView3.setVisibility(4);
            imageView.setVisibility(4);
        } else if (launchAAUI.f68324m == 4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 8, 1);
            imageView2.setVisibility(4);
            imageView3.setVisibility(4);
            imageView.setVisibility(0);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 3, 1);
            imageView2.setVisibility(4);
            imageView3.setVisibility(0);
            imageView.setVisibility(4);
        }
        i1Var.f198455e = new e5(launchAAUI, viewInflate);
        i1Var.e(true);
        i1Var.u();
    }
}
