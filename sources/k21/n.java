package k21;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandeEmbedSingleCloseCapsuleBar;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.ui.tc;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class n extends FrameLayout implements tc {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f285790e = 0;

    /* renamed from: d, reason: collision with root package name */
    public final k6 f285791d;

    /* JADX WARN: Removed duplicated region for block: B:45:0x02ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public n(android.content.Context r19, final com.tencent.mm.plugin.appbrand.k6 r20) {
        /*
            Method dump skipped, instructions count: 915
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k21.n.<init>(android.content.Context, com.tencent.mm.plugin.appbrand.k6):void");
    }

    public void c() {
        View rootView;
        k6 runtime = this.f285791d;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        l5 l5VarD0 = runtime.d0();
        View viewFindViewById = (l5VarD0 == null || (rootView = l5VarD0.getRootView()) == null) ? null : rootView.findViewById(R.id.w_);
        yc1.e eVar = viewFindViewById instanceof yc1.e ? (yc1.e) viewFindViewById : null;
        Activity activityU = runtime.U();
        if (activityU == null) {
            return;
        }
        cb1.h hVar = (cb1.h) runtime.V().a(activityU, cb1.h.class);
        if (eVar == null || hVar == null) {
            return;
        }
        AppBrandeEmbedSingleCloseCapsuleBar appBrandeEmbedSingleCloseCapsuleBar = new AppBrandeEmbedSingleCloseCapsuleBar((Context) activityU, false);
        View viewFindViewById2 = appBrandeEmbedSingleCloseCapsuleBar.findViewById(R.id.f43106mn5);
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/custom_loading/CustomLoadingSplashView", "attachHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/appbrand/custom_loading/CustomLoadingSplashView", "attachHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        appBrandeEmbedSingleCloseCapsuleBar.setTitle(runtime.a0().f72849e);
        appBrandeEmbedSingleCloseCapsuleBar.setWxaIconUrl(runtime.a0().f72850f);
        appBrandeEmbedSingleCloseCapsuleBar.setTitleClickListener(new r(runtime));
        eVar.b(hVar, null);
        eVar.a(appBrandeEmbedSingleCloseCapsuleBar.getView(), null);
        eVar.setExternalHeaderAnchor(runtime.f70478r);
        eVar.setExternalHeaderVisibility(0);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void m(String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void n(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setAppServiceType(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setCanShowHideAnimation(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void setProgress(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void y(di5.a aVar) {
    }
}
