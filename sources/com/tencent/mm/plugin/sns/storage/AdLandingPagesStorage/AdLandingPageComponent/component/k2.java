package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class k2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f155576a;

    /* renamed from: b, reason: collision with root package name */
    public final o9.i f155577b;

    /* renamed from: c, reason: collision with root package name */
    public final View f155578c;

    /* renamed from: d, reason: collision with root package name */
    public j2 f155579d;

    public k2(Context context, a2 a2Var, String str, String str2, String str3, boolean z16, boolean z17) throws Throwable {
        this.f155576a = context;
        if (a2Var == null || a2Var.v() == null) {
            return;
        }
        o9.i iVar = new o9.i(context, 0);
        this.f155577b = iVar;
        iVar.setCanceledOnTouchOutside(true);
        View viewInflate = View.inflate(context, R.layout.cpa, null);
        this.f155578c = viewInflate;
        if (viewInflate == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageBottomSheet", "mRootView init fail!", null);
            return;
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.c8x);
        View viewV = a2Var.v();
        if (viewV.getParent() != null) {
            ((ViewGroup) viewV.getParent()).removeView(viewV);
        }
        int i16 = (int) a2Var.m().f315130m;
        int i17 = (int) a2Var.m().f315131n;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        SnsMethodCalculate.markStartTimeMs("isSpecifiedLayoutSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
        boolean z18 = (i16 == Integer.MAX_VALUE || i17 == Integer.MAX_VALUE) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isSpecifiedLayoutSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
        if (z18) {
            layoutParams.width = i16;
            layoutParams.height = i17;
        }
        linearLayout.addView(viewV, layoutParams);
        ((TextView) viewInflate.findViewById(R.id.avh)).setText(str2);
        View viewFindViewById = viewInflate.findViewById(R.id.bz9);
        viewFindViewById.setOnClickListener(new e2(this));
        View viewFindViewById2 = viewInflate.findViewById(R.id.f40155av4);
        viewFindViewById2.setOnClickListener(new f2(this));
        if (!z17) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBottomSheet", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBaseComponent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBottomSheet", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBaseComponent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z16) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBottomSheet", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBaseComponent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBottomSheet", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBaseComponent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.oaf);
        imageView.setVisibility(8);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            return;
        }
        Bitmap bitmapH = mx3.t0.h(str3);
        if (bitmapH == null) {
            mx3.t0.c(str3, false, 0, 0, new g2(this, imageView));
        } else {
            imageView.setImageBitmap(bitmapH);
            imageView.setVisibility(0);
        }
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("tryHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
        o9.i iVar = this.f155577b;
        if (iVar != null) {
            iVar.dismiss();
        }
        SnsMethodCalculate.markEndTimeMs("tryHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
    }
}
