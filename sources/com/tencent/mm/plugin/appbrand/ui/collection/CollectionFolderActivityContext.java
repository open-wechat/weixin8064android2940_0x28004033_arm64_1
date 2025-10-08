package com.tencent.mm.plugin.appbrand.ui.collection;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.i2;
import bv4.n0;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.appusage.t5;
import com.tencent.mm.plugin.appbrand.appusage.v5;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.appbrand.task.f0;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherBlankPage;
import com.tencent.mm.plugin.appbrand.ui.launcher.FolderActivityContextWithLifecycle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import ht4.o0;
import ht4.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oc1.y;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/collection/CollectionFolderActivityContext;", "Lcom/tencent/mm/plugin/appbrand/ui/launcher/FolderActivityContextWithLifecycle;", "Lht4/o0;", "Lcom/tencent/mm/ui/MMActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "<init>", "(Lcom/tencent/mm/ui/MMActivity;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CollectionFolderActivityContext extends FolderActivityContextWithLifecycle implements o0 {

    /* renamed from: d */
    public final String f84418d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionFolderActivityContext(MMActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f84418d = "CollectionFolderActivityContext";
    }

    @Override // qc1.a
    public void D3(boolean z16) {
        Fragment appBrandCollectionDisplayVerticalList;
        String stringExtra;
        Intent intent;
        Intent intent2;
        if (a().isFinishing()) {
            return;
        }
        if ((z16 ? AppBrandCollectionDisplayVerticalList.class : AppBrandLauncherBlankPage.class).isInstance(a().getSupportFragmentManager().findFragmentById(R.id.content))) {
            return;
        }
        a().removeAllOptionMenu();
        if (z16) {
            a().showActionbarLine();
        } else {
            a().hideActionbarLine();
        }
        i2 i2VarBeginTransaction = a().getSupportFragmentManager().beginTransaction();
        if (z16) {
            appBrandCollectionDisplayVerticalList = new AppBrandCollectionDisplayVerticalList();
        } else {
            String string = a().getString(com.tencent.mm.R.string.q0);
            String string2 = a().getString(com.tencent.mm.R.string.kf);
            AppBrandLauncherBlankPage appBrandLauncherBlankPage = new AppBrandLauncherBlankPage();
            Bundle bundle = new Bundle(2);
            bundle.putString("extra_title", string);
            bundle.putString("extra_tip", string2);
            appBrandLauncherBlankPage.setArguments(bundle);
            appBrandCollectionDisplayVerticalList = appBrandLauncherBlankPage;
        }
        i2VarBeginTransaction.k(R.id.content, appBrandCollectionDisplayVerticalList, null);
        i2VarBeginTransaction.e();
        y5 y5Var = (y5) n0.c(y5.class);
        MMActivity mMActivityA = a();
        if (mMActivityA == null || (intent2 = mMActivityA.getIntent()) == null || (stringExtra = intent2.getStringExtra("extra_enter_scene_note")) == null) {
            stringExtra = "";
        }
        MMActivity mMActivityA2 = a();
        String str = this.f84418d;
        if (mMActivityA2 != null && (intent = mMActivityA2.getIntent()) != null) {
            int intExtra = intent.getIntExtra("extra_enter_scene", -1);
            m2.j(str, "EnterScene = " + intExtra, null);
            if (intExtra == 1 || intExtra == 3 || intExtra == 4) {
                s0.h(intExtra, stringExtra);
            }
        }
        if (z16) {
            y5Var.remove(this);
        } else {
            y5Var.add(str + ".WORKER", this);
        }
        if (z16) {
            f0 f0Var = com.tencent.mm.plugin.appbrand.task.s0.f83978h;
            com.tencent.mm.plugin.appbrand.task.s0 s0VarA = f0Var.a();
            LuggageServiceType luggageServiceType = LuggageServiceType.f29142e;
            r5 r5Var = r5.f83592p;
            s0VarA.O(luggageServiceType, r5Var);
            f0Var.a().O(LuggageServiceType.f29143f, r5Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.launcher.FolderActivityContextWithLifecycle
    public void b(Intent intent) {
        View viewFindViewById = a().findViewById(R.id.content);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(-855310);
        }
        D3(true);
        if (intent != null) {
            t5.a(v5.f72193a, intent.getIntExtra("extra_get_usage_reason", 7), intent.getIntExtra("extra_get_usage_prescene", 0), null, 4, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.launcher.FolderActivityContextWithLifecycle
    public void onActivityDidResume() {
        a().setMMTitle(com.tencent.mm.R.string.q0);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.launcher.FolderActivityContextWithLifecycle
    public void onActivityWillDestroy() {
        super.onActivityWillDestroy();
        ((y5) n0.c(y5.class)).remove(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (((y5) n0.c(y5.class)).getCount() > 0) {
            a().runOnUiThread(new y(this));
        }
    }
}
