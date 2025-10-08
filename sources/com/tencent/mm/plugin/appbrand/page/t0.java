package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.mm.protocal.protobuf.AppCommentModule;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppCommentModule f82001d;

    /* renamed from: e */
    public final /* synthetic */ String f82002e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandMenuHeader f82003f;

    public t0(AppBrandMenuHeader appBrandMenuHeader, AppCommentModule appCommentModule, String str) {
        this.f82003f = appBrandMenuHeader;
        this.f82001d = appCommentModule;
        this.f82002e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCommentModule appCommentModule = this.f82001d;
        String str = appCommentModule.more_appid;
        String str2 = appCommentModule.more_path;
        String str3 = appCommentModule.more_query;
        wt0.o0 o0Var = AppBrandMenuHeader.G;
        this.f82003f.b(str, str2, str3);
        com.tencent.mm.plugin.appbrand.report.s0.k(this.f82002e, 2, 1, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
