package com.tencent.mm.plugin.backup.roambackup.ui.permission;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import ih1.d;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kh1.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mh1.g;
import oh5.l;
import ph1.k1;
import rd5.t0;
import rh1.h;
import rh1.i;
import rh1.k;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionRequestUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class PermissionRequestUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final String f87365e = "MicroMsg.PermissionRequestUI";

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxl;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Object next;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 296 && i17 == -1) {
            if (!(intent == null)) {
                Uri data = intent.getData();
                o.d(data);
                m2.j(this.f87365e, "Selected uri = " + data, null);
                l lVarE = g.f304946a.e(data);
                if (lVarE != null) {
                    String str = (String) lVarE.f319907d;
                    String str2 = (String) lVarE.f319908e;
                    Iterator it = v.f289500a.b().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (o.b(((d) next).f270026f, str)) {
                                break;
                            }
                        }
                    }
                    d dVar = (d) next;
                    if (dVar != null) {
                        dVar.d(v.f289500a.d(str2, new mh1.d(data)));
                        m2.j(this.f87365e, "try to save new device async, device=" + dVar + '.', null);
                        String string = getString(R.string.mvy);
                        o.f(string, "getString(...)");
                        ((t0) t0.f344539d).p(new k(data, dVar, this, r3.g(this, string, false, 3, null)));
                        return;
                    }
                }
                m2.e(this.f87365e, "Fail to parse uuid and path from uri, uri=" + data, null);
                r1 r1Var = new r1(this);
                r1Var.t(getString(R.string.mxs));
                r1Var.g(getString(R.string.myh));
                r1Var.n(getString(R.string.f45681h));
                r1Var.l(new rh1.g(this));
                r1Var.o();
                return;
            }
        }
        String str3 = this.f87365e;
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
        setBackBtn(new h(this));
        setMMTitle("");
        int color = getColor(R.color.f35332c);
        setActionbarColor(color);
        setNavigationbarColor(color);
        boolean z16 = false;
        setResult(0);
        String stringExtra = getIntent().getStringExtra("deviceInfo");
        d dVar = null;
        if (stringExtra != null) {
            d dVarB = d.f270020i.b(stringExtra);
            String str = this.f87365e;
            if (dVarB == null) {
                m2.e(str, "Fail to parse deviceInfo from str = ".concat(stringExtra), null);
            } else {
                if (dVarB.f270022b != ih1.g.f270036h) {
                    m2.j(str, "Device type error, type = " + dVarB.f270022b, null);
                    finish();
                    return;
                }
                if (v.f289500a.f(dVarB)) {
                    z16 = true;
                } else {
                    hh1.l lVar = hh1.l.f261626a;
                }
                if (!z16) {
                    throw new IllegalArgumentException((dVarB + " is not a new device. Use PermissionRegainUI for reauthorizing.").toString());
                }
                dVar = dVarB;
            }
        }
        ((Button) findViewById(R.id.rzu)).setOnClickListener(new i(this, dVar));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        View view;
        super.onResume();
        m2.j("MicroMsg.RoamFloatWindowHelper", "Remove float window", null);
        WeakReference weakReference = k1.f327231b;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        Object systemService = a3.f181960a.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).removeView(view);
        k1.f327231b = null;
    }
}
