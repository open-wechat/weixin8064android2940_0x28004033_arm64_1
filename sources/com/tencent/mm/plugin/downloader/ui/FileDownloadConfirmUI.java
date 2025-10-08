package com.tencent.mm.plugin.downloader.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.widget.dialog.f0;
import com.tencent.mm.ui.widget.dialog.g0;
import eo.h;
import qs1.b;
import qs1.c;
import tw4.a;

@a(7)
/* loaded from: classes9.dex */
public class FileDownloadConfirmUI extends MMBaseActivity {

    /* renamed from: f, reason: collision with root package name */
    public g0 f91856f = null;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.a8u);
        if (h.c(21)) {
            getWindow().setStatusBarColor(0);
        }
        long longExtra = getIntent().getLongExtra("extra_download_id", -1L);
        qs1.a aVar = new qs1.a(this, longExtra);
        b bVar = new b(this);
        c cVar = new c(this);
        os1.a aVarC = m0.c(longExtra);
        f0 f0Var = new f0(this);
        f0Var.f198396b.f198315a = "";
        if (aVarC == null || aVarC.field_fileType != 5) {
            f0Var.d(R.string.ceg);
        } else {
            f0Var.d(R.string.nda);
        }
        f0Var.f(R.string.f46580zu);
        f0Var.f198396b.E = aVar;
        f0Var.e(R.string.f46474wx);
        com.tencent.mm.ui.widget.dialog.a aVar2 = f0Var.f198396b;
        aVar2.F = bVar;
        aVar2.H = cVar;
        g0 g0VarA = f0Var.a();
        this.f91856f = g0VarA;
        g0VarA.show();
        if (aVarC != null) {
            ns1.c cVar2 = new ns1.c();
            cVar2.a(aVarC);
            ns1.b.c(19, cVar2);
        }
        m2.j("MicroMsg.FileDownloadConfirmUI", "Confirm Dialog", null);
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        m2.j("MicroMsg.FileDownloadConfirmUI", "onNewIntent", null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f91856f.dismiss();
    }
}
