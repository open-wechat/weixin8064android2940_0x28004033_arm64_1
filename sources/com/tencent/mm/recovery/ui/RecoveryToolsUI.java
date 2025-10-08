package com.tencent.mm.recovery.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.recovery.wx.R;
import gr4.f;
import gr4.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import ph5.z;
import sh5.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/recovery/ui/RecoveryToolsUI;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "recovery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RecoveryToolsUI extends AppCompatActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f181721m = 0;

    /* renamed from: e, reason: collision with root package name */
    public final g f181722e = h.a(new gr4.h(this));

    /* renamed from: f, reason: collision with root package name */
    public Button f181723f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressBar f181724g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f181725h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f181726i;

    public final void F6() {
        ProgressBar progressBar = this.f181724g;
        if (progressBar == null) {
            o.o("saveLogToDownloadDirProgressBar");
            throw null;
        }
        progressBar.setVisibility(0);
        b.a(false, false, null, "recovery-io", 0, new l(this), 23, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_recovery_tools_ui);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        ((Button) findViewById(R.id.btn_forward_logs)).setOnClickListener(new f((ProgressBar) findViewById(R.id.pb_forward_logs_pending), this, (TextView) findViewById(R.id.tv_forward_logs_status), (TextView) findViewById(R.id.tv_forward_logs_error)));
        View viewFindViewById = findViewById(R.id.btn_save_logs_to_download_dir);
        o.f(viewFindViewById, "findViewById(...)");
        this.f181723f = (Button) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.pb_save_logs_to_download_dir_pending);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f181724g = (ProgressBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_save_logs_to_download_dir_status);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f181725h = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tv_save_logs_to_download_dir_error);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f181726i = (TextView) viewFindViewById4;
        Button button = this.f181723f;
        if (button != null) {
            button.setOnClickListener(new gr4.g(this));
        } else {
            o.o("saveLogToDownloadDirButton");
            throw null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        if (i16 != 1) {
            super.onRequestPermissionsResult(i16, permissions, grantResults);
            return;
        }
        Integer numK = z.K(grantResults);
        if (numK != null && numK.intValue() == 0) {
            F6();
            return;
        }
        TextView textView = this.f181725h;
        if (textView != null) {
            textView.setText(getString(R.string.recovery_msg_no_permission_write_download_dir));
        } else {
            o.o("saveLogToDownloadDirStatus");
            throw null;
        }
    }
}
