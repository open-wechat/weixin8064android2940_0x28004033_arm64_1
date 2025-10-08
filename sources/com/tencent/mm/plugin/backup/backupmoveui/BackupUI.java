package com.tencent.mm.plugin.backup.backupmoveui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import bg1.d;
import bv4.n0;
import cg1.j1;
import cg1.k1;
import cg1.l1;
import com.tencent.mm.R;
import com.tencent.mm.app.g2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import hg1.i;
import ur.a;
import zf1.f;
import zf1.l;

/* loaded from: classes14.dex */
public class BackupUI extends MMWizardActivity {

    /* renamed from: i */
    public static boolean f87033i;

    /* renamed from: f */
    public Button f87034f;

    /* renamed from: g */
    public TextView f87035g;

    /* renamed from: h */
    public final e4 f87036h = new e4(Looper.getMainLooper(), (d4) new l1(this), true);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.jd;
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            return;
        }
        setMMTitle(R.string.a7n);
        g0 g0Var = g0.INSTANCE;
        g0Var.c(11788, 1);
        i.Y();
        this.f87035g = (TextView) findViewById(R.id.abf);
        this.f87034f = (Button) findViewById(R.id.ab_);
        d.i();
        SharedPreferences.Editor editorEdit = f.d().edit();
        editorEdit.putInt("BACKUP_MOVE_CHOOSE_SELECT_TIME_MODE", 0);
        editorEdit.putInt("BACKUP_MOVE_CHOOSE_SELECT_CONTENT_TYPE", 0);
        editorEdit.putLong("BACKUP_MOVE_CHOOSE_SELECT_START_TIME", 0L);
        editorEdit.putLong("BACKUP_MOVE_CHOOSE_SELECT_END_TIME", 0L);
        editorEdit.commit();
        e4 e4Var = d.i().l().f345622i;
        if (e4Var != null) {
            e4Var.d();
        }
        if (d.i().l().f345615f) {
            d.i().l().k();
        } else {
            d.i().l().d(true);
        }
        if (x8.K0(l.A(this))) {
            this.f87035g.setText(R.string.acc);
            this.f87035g.setTextColor(getResources().getColor(R.color.ek));
            this.f87034f.setEnabled(false);
            f87033i = false;
            g0Var.c(11788, 2);
        } else {
            this.f87035g.setText(R.string.acd);
            this.f87035g.setTextColor(getResources().getColor(R.color.el));
            this.f87034f.setEnabled(true);
            f87033i = true;
        }
        this.f87034f.setOnClickListener(new j1(this));
        setBackBtn(new k1(this));
        ((a) ((g2) n0.c(g2.class))).da();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        d.i().l().e();
        d.i().l().f();
        ((a) ((g2) n0.c(g2.class))).aa();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f87036h.c(5000L, 5000L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f87036h.d();
    }
}
