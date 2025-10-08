package com.tencent.mm.plugin.forcenotify.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import as2.h;
import as2.i;
import as2.j;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.o3;
import cs2.a;
import g70.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw4.m9;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/forcenotify/ui/ForceNotifyAcceptUI;", "Lcom/tencent/mm/ui/MMBaseActivity;", "<init>", "()V", "as2/h", "plugin-force-notify_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ForceNotifyAcceptUI extends MMBaseActivity {

    /* renamed from: g, reason: collision with root package name */
    public static h f129133g;

    /* renamed from: h, reason: collision with root package name */
    public static o3 f129134h;

    /* renamed from: f, reason: collision with root package name */
    public final int f129135f = 1234;

    public final void F6() {
        Bundle extras;
        if (getIntent() == null || (extras = getIntent().getExtras()) == null) {
            return;
        }
        o3 o3Var = new o3(this, 1, 2, false);
        o3Var.q(extras.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, getString(R.string.f48004ff4)));
        View viewInflate = ad.b(this).inflate(R.layout.bbh, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.gcm);
        if (textView != null) {
            textView.setText(extras.getString("warning_content"));
        }
        o3Var.j(viewInflate);
        String string = getString(eo.h.c(23) ? R.string.feo : R.string.fez);
        o.f(string, "getString(...)");
        o3Var.m(getString(R.string.fem), string);
        o3Var.o(0);
        i iVar = new i(this);
        j jVar = new j(this);
        o3Var.D = iVar;
        o3Var.E = jVar;
        f129134h = o3Var;
        o3Var.A();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        h hVar = f129133g;
        if (hVar == null) {
            finish();
            return;
        }
        if (i16 == this.f129135f) {
            if (((f) ((h70.j) n0.c(h70.j.class))).ya(a3.f181960a)) {
                h hVar2 = f129133g;
                if (hVar2 != null) {
                    m2.s("MicroMsg.ForceNotifyPermissionUtil", "checkPermission permission granted", null);
                    finish();
                    ((a) hVar2).f205717a.a(true);
                }
            } else {
                h hVar3 = f129133g;
                if (hVar3 != null) {
                    m2.s("MicroMsg.ForceNotifyPermissionUtil", "checkPermission permission refused", null);
                    finish();
                    ((a) hVar3).f205717a.a(false);
                }
            }
        } else {
            m2.s("MicroMsg.ForceNotifyPermissionUtil", "checkPermission permission refused", null);
            finish();
            ((a) hVar).f205717a.a(false);
        }
        f129133g = null;
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setTheme(R.style.f49921m2);
        F6();
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        o3 o3Var = f129134h;
        if (o3Var != null) {
            if (o3Var != null) {
                o3Var.z();
            }
            f129134h = null;
        }
        F6();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m9.a(false, null);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m9.a(true, null);
    }
}
