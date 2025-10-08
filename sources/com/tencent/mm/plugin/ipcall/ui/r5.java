package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class r5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f134522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IPCallUserProfileUI f134523e;

    public r5(IPCallUserProfileUI iPCallUserProfileUI, TextView textView) {
        this.f134523e = iPCallUserProfileUI;
        this.f134522d = textView;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12766, 4);
            com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, null, this.f134522d.getText().toString(), null);
            Toast.makeText(this.f134523e, R.string.f48177g43, 0).show();
        }
    }
}
