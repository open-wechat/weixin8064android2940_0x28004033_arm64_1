package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class BakWaitingUI extends MMWizardActivity implements ng1.r {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f87083i = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f87084f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f87085g;

    /* renamed from: h, reason: collision with root package name */
    public final q3 f87086h = new q3(Looper.getMainLooper());

    @Override // ng1.q
    public void b(int i16) {
        this.f87086h.post(new d0(this, i16));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44275jj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.adf);
        if (this.f87085g) {
            View viewFindViewById = findViewById(R.id.f40047ac1);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakWaitingUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakWaitingUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = findViewById(R.id.f40047ac1);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakWaitingUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakWaitingUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        setBackBtn(new a0(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            return;
        }
        ng1.a.h().k().f311118d = this;
        this.f87084f = ng1.a.h().k().f311125n;
        this.f87085g = getIntent().getBooleanExtra("from_back_finish", false);
        m2.j("MicroMsg.BakWaitingUI", "BakWaitingUI onCreate nowCmd:%d isFromFinish:%b", Integer.valueOf(this.f87084f), Boolean.valueOf(this.f87085g));
        initView();
        int i16 = this.f87084f;
        if (6 == i16 || 1 == i16) {
            Intent intent = new Intent(this, (Class<?>) BakOperatingUI.class);
            intent.putExtra("cmd", this.f87084f);
            MMWizardActivity.O6(this, intent);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ng1.a.h().k().f311118d = null;
        m2.j("MicroMsg.BakWaitingUI", "BakWaitingUI onDestroy nowCmd:%d isFromFinish:%b", Integer.valueOf(this.f87084f), Boolean.valueOf(this.f87085g));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6(1);
        return true;
    }
}
