package com.tencent.mm.plugin.backup.roambackup.ui.permission;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ih1.d;
import kh1.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mh1.g;
import oh5.l;
import rd5.t0;
import rh1.c;
import rh1.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionRegainUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class PermissionRegainUI extends MMActivity {

    /* renamed from: e */
    public final String f87363e = "MicroMsg.PermissionRegainUI";

    /* renamed from: f */
    public d f87364f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxf;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 296 && i17 == -1) {
            if (!(intent == null)) {
                Uri data = intent.getData();
                o.d(data);
                m2.j(this.f87363e, "Selected uri = " + data, null);
                l lVarE = g.f304946a.e(data);
                if (lVarE == null) {
                    m2.e(this.f87363e, "Fail to parse uuid and path from uri, uri=" + data, null);
                    Context context = a3.f181960a;
                    int i18 = c4.f198366n;
                    b4 b4Var = new b4(context);
                    b4Var.f198353c = getString(R.string.mxs);
                    b4Var.b(R.raw.icons_filled_info);
                    b4Var.c();
                    return;
                }
                String str = (String) lVarE.f319907d;
                String str2 = (String) lVarE.f319908e;
                d dVar = this.f87364f;
                if (dVar == null) {
                    o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
                    throw null;
                }
                d dVarA = d.a(dVar, null, null, null, null, null, null, null, 127, null);
                o.g(str, "<set-?>");
                dVarA.f270026f = str;
                dVarA.d(str2);
                String string = data.toString();
                o.f(string, "toString(...)");
                dVarA.f270027g = string;
                m2.j(this.f87363e, "try to save old device async. targetDevice=" + dVarA + ", uri=" + data, null);
                String string2 = getString(R.string.mvy);
                o.f(string2, "getString(...)");
                ((t0) t0.f344539d).p(new f(data, dVarA, this, r3.g(this, string2, false, 3, null)));
                return;
            }
        }
        String str3 = this.f87363e;
        StringBuilder sb6 = new StringBuilder("requestCode=");
        sb6.append(i16);
        sb6.append(" resultCode=");
        sb6.append(i17);
        sb6.append(", dataIsNull=");
        sb6.append(intent == null);
        m2.s(str3, sb6.toString(), null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setResult(0);
        setBackBtn(new c(this));
        String stringExtra = getIntent().getStringExtra("actitity_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMMTitle(stringExtra);
        String stringExtra2 = getIntent().getStringExtra("deviceInfo");
        String str = stringExtra2 != null ? stringExtra2 : "";
        boolean z16 = str.length() == 0;
        String str2 = this.f87363e;
        if (z16) {
            m2.e(str2, "deviceId is empty", null);
            finish();
            return;
        }
        d dVarB = d.f270020i.b(str);
        if (dVarB == null) {
            m2.e(str2, "Fail to parse deviceInfo from str = ".concat(str), null);
            finish();
            return;
        }
        this.f87364f = dVarB;
        if (dVarB == null) {
            o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
            throw null;
        }
        if (dVarB.f270022b != ih1.g.f270036h) {
            StringBuilder sb6 = new StringBuilder("Device type error, type = ");
            d dVar = this.f87364f;
            if (dVar == null) {
                o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
                throw null;
            }
            sb6.append(dVar.f270022b);
            m2.e(str2, sb6.toString(), null);
            finish();
            return;
        }
        v vVar = v.f289500a;
        if (dVarB == null) {
            o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
            throw null;
        }
        if (vVar.f(dVarB)) {
            m2.e(str2, "New device need bind before reauthorization.", null);
            finish();
            return;
        }
        ((TextView) findViewById(R.id.rgi)).setText(R.string.mvk);
        TextView textView = (TextView) findViewById(R.id.rgg);
        textView.setVisibility(0);
        d dVar2 = this.f87364f;
        if (dVar2 == null) {
            o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
            throw null;
        }
        textView.setText(dVar2.f270025e);
        Button button = (Button) findViewById(R.id.rgf);
        button.setText(R.string.mvl);
        button.setOnClickListener(new rh1.d(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        v vVar = v.f289500a;
        d dVar = this.f87364f;
        if (dVar == null) {
            o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
            throw null;
        }
        d dVarE = vVar.e(dVar.f270021a);
        if (dVarE == null && (dVarE = this.f87364f) == null) {
            o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
            throw null;
        }
        this.f87364f = dVarE;
        if (g.f304946a.b(this, dVarE)) {
            finish();
        }
    }
}
