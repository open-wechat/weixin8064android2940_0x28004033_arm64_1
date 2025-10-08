package oc1;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.l3;
import com.tencent.mm.plugin.appbrand.report.v0;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionVerticalSortList;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class r extends com.tencent.mm.plugin.appbrand.appusage.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionVerticalSortList f317819a;

    public r(AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList) {
        this.f317819a = appBrandCollectionVerticalSortList;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.r, com.tencent.mm.plugin.appbrand.appusage.f
    public void a(LocalUsageInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList = this.f317819a;
        Bundle arguments = appBrandCollectionVerticalSortList.getArguments();
        int i16 = arguments != null ? arguments.getInt("KEY_OPERATE_REPORT_SCENE") : 0;
        Bundle arguments2 = appBrandCollectionVerticalSortList.getArguments();
        v0.b(info, 7, i16, arguments2 != null ? arguments2.getString("KEY_OPERATE_REPORT_SCENE_ID") : null);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.f
    public void b(LocalUsageInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList = this.f317819a;
        Bundle arguments = appBrandCollectionVerticalSortList.getArguments();
        int i16 = arguments != null ? arguments.getInt("KEY_OPERATE_REPORT_SCENE") : 0;
        Bundle arguments2 = appBrandCollectionVerticalSortList.getArguments();
        v0.b(info, 6, i16, arguments2 != null ? arguments2.getString("KEY_OPERATE_REPORT_SCENE_ID") : null);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.r
    public void c() {
        m2.j("MicroMsg.AppBrandCollectionVerticalSortList", "[collection]reorder callback entered", null);
        ((com.tencent.mm.plugin.appbrand.appusage.l) n0.c(com.tencent.mm.plugin.appbrand.appusage.l.class)).ga(l3.f72099h);
        FragmentActivity activity = this.f317819a.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
