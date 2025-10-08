package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.RoamSelectContactUI;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sh1.a3;
import sh1.y2;
import th1.b2;
import th1.c2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/RoamSelectContactUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RoamSelectContactUI extends BaseMvvmActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f87426f = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f87427e;

    public RoamSelectContactUI() {
        oh5.h.a(new a3(this));
    }

    public final void L6() {
        finish();
        if (this.f87427e) {
            overridePendingTransition(R.anim.f34574q, R.anim.f34702dd);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ecw;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f87427e) {
            L6();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hideActionbarLine();
        ft4.f stateCenter = getStateCenter();
        if (stateCenter != null) {
            setMMTitle(((b2) stateCenter.getState()).f364421e);
            stateCenter.r(this, new y2(this));
            stateCenter.v(new th1.d(th1.e.f364443d, null));
        }
        setNavigationbarColor(getColor(R.color.af_));
        boolean booleanExtra = getIntent().getBooleanExtra("contactListPushDownAnim", false);
        this.f87427e = booleanExtra;
        if (booleanExtra) {
            setBackBtnVisible(false);
            getController().y0(getString(R.string.mvh), new Runnable() { // from class: sh1.z2
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = RoamSelectContactUI.f87426f;
                    this.f356459d.L6();
                }
            });
        }
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(c2.class);
    }
}
