package com.tencent.mm.plugin.backup.roambackup.ui.device;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qh1.a;
import qh1.b;
import qh1.c;
import qh1.d;
import qh1.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/device/AddNewDeviceListUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AddNewDeviceListUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final int f87344e = 16;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f87345f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f87346g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f87347h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f87348i;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxd;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("deviceId");
        if (!(stringExtra == null || stringExtra.length() == 0) && i16 == this.f87344e) {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new a(this));
        setMMTitle("");
        setActionbarColor(getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.f35332c);
        hideActionbarLine();
        setBounceEnabled(false);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87531y, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 6L;
        roamBackupRecoverReport28098Struct.f57143e = 1L;
        roamBackupRecoverReport28098Struct.k();
        View viewFindViewById = findViewById(R.id.mhj);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87345f = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.oxg);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87346g = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.mhk);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87347h = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.mhi);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87348i = (LinearLayout) viewFindViewById4;
        LinearLayout linearLayout = this.f87345f;
        if (linearLayout == null) {
            o.o("computerLl");
            throw null;
        }
        linearLayout.setOnClickListener(new b(this));
        LinearLayout linearLayout2 = this.f87346g;
        if (linearLayout2 == null) {
            o.o("usbDeviceLl");
            throw null;
        }
        linearLayout2.setOnClickListener(new c(this));
        LinearLayout linearLayout3 = this.f87347h;
        if (linearLayout3 == null) {
            o.o("netLocationLl");
            throw null;
        }
        linearLayout3.setOnClickListener(d.f336985d);
        LinearLayout linearLayout4 = this.f87348i;
        if (linearLayout4 != null) {
            linearLayout4.setOnClickListener(e.f336986d);
        } else {
            o.o("cloudLl");
            throw null;
        }
    }
}
