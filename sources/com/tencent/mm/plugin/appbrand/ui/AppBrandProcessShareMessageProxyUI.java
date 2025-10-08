package com.tencent.mm.plugin.appbrand.ui;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;

@tw4.a(7)
/* loaded from: classes7.dex */
public class AppBrandProcessShareMessageProxyUI extends MMActivity {

    /* renamed from: e */
    public com.tencent.mm.ui.widget.dialog.g0 f84175e;

    /* renamed from: f */
    public s6 f84176f;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String str;
        String str2;
        int i16;
        Bundle bundle2;
        boolean z16;
        super.onCreate(bundle);
        boolean z17 = false;
        overridePendingTransition(0, 0);
        com.tencent.mm.ui.n9.e(getWindow());
        com.tencent.mm.ui.n9.c(getWindow(), false);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        if (getIntent() == null) {
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("key_dialog_touser");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            HashMap map = (HashMap) getIntent().getSerializableExtra("key_dialog_params");
            boolean zA = nt0.qc.a(map.get("is_video"), false);
            int iB = nt0.qc.b(map.get("type"), 1);
            String strC = nt0.qc.c(map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE), "");
            String strC2 = nt0.qc.c(map.get("img_url"), null);
            if (iB == 2 || iB == 3) {
                int iB2 = nt0.qc.b(map.get("pkg_type"), 0);
                int iB3 = nt0.qc.b(map.get("pkg_version"), 0);
                String strC3 = nt0.qc.c(map.get(ConstantsKinda.INTENT_LITEAPP_APPID), null);
                String strC4 = nt0.qc.c(map.get("cache_key"), null);
                String strC5 = nt0.qc.c(map.get(ConstantsKinda.INTENT_LITEAPP_PATH), null);
                String strC6 = nt0.qc.c(map.get("delay_load_img_path"), null);
                String strC7 = nt0.qc.c(map.get("nickname"), "");
                boolean zA2 = nt0.qc.a(map.get("is_dynamic"), false);
                int iB4 = nt0.qc.b(map.get("biz"), 2);
                if (rn0.o.b(iB4)) {
                    String strC8 = nt0.qc.c(map.get("tail_lang"), "");
                    str = strC2;
                    String strC9 = nt0.qc.c(map.get("icon_url"), "");
                    str2 = "pkg_version";
                    bundle2 = new Bundle();
                    i16 = iB3;
                    bundle2.putInt("key_biz", iB4);
                    bundle2.putString("key_footer_text_default", strC7);
                    bundle2.putString("key_footer_text", rn0.o.a(iB4, strC8, getContext()));
                    bundle2.putString("key_footer_icon", strC9);
                } else {
                    str = strC2;
                    str2 = "pkg_version";
                    i16 = iB3;
                    if (zA) {
                        bundle2 = new Bundle();
                        bundle2.putBoolean("is_video", true);
                        String strC10 = nt0.qc.c(map.get("footer_icon"), "");
                        String strC11 = nt0.qc.c(map.get("footer_text"), "");
                        bundle2.putString("key_footer_icon", strC10);
                        bundle2.putString("key_footer_text", strC11);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandProcessShareMessageProxyUI", "fake native share msg biz invalidate, biz: %d.", Integer.valueOf(iB4));
                        bundle2 = null;
                    }
                }
                View viewAa = ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).aa(this, bundle2, false, null);
                String strA = zc1.l0.a(this);
                Bundle bundle3 = new Bundle();
                bundle3.putString(ConstantsKinda.INTENT_LITEAPP_APPID, strC3);
                bundle3.putString("msg_id", String.format("%d-%d", Integer.valueOf(iB2), Integer.valueOf(i16)));
                bundle3.putInt("msg_pkg_type", iB2);
                bundle3.putInt(str2, i16);
                bundle3.putString("image_url", str);
                bundle3.putBoolean("is_dynamic_page", zA2);
                bundle3.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strC);
                bundle3.putString("cache_key", strC4);
                bundle3.putString("msg_path", strC5);
                bundle3.putString("delay_load_img_path", strC6);
                if (zA) {
                    String strC12 = nt0.qc.c(map.get("video_path"), "");
                    String strC13 = nt0.qc.c(map.get("video_thumb_path"), "");
                    z16 = true;
                    bundle3.putBoolean("is_video", true);
                    bundle3.putString("video_path", strC12);
                    bundle3.putString("video_thumb_path", strC13);
                } else {
                    z16 = true;
                }
                v6 v6Var = new v6(this, this);
                v6Var.f85053h = new n6(this, strA, viewAa);
                ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).sa(strA, viewAa, bundle3, new o6(this, v6Var));
                this.f84176f = new s6(this);
                qo4.o1 o1Var = (qo4.o1) bv4.n0.c(qo4.o1.class);
                String string = getResources().getString(R.string.a4x);
                p6 p6Var = new p6(this, v6Var);
                ((xp4.j1) o1Var).getClass();
                xp4.h1 h1Var = new xp4.h1(this);
                h1Var.l(stringExtra);
                h1Var.c(viewAa);
                h1Var.g(Boolean.TRUE);
                h1Var.h(false);
                h1Var.f425981d = string;
                h1Var.a(p6Var);
                com.tencent.mm.ui.widget.dialog.g0 g0Var = h1Var.f425980c;
                this.f84175e = g0Var;
                g0Var.setOnDismissListener(new q6(this, strA, viewAa));
                this.f84175e.setOnKeyListener(new r6(this, v6Var));
                this.f84175e.show();
            } else {
                z16 = true;
            }
            z17 = z16;
        }
        if (z17) {
            return;
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        supportRequestWindowFeature(1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f84175e;
        if (g0Var == null || !g0Var.isShowing()) {
            return;
        }
        this.f84175e.dismiss();
        this.f84175e = null;
        this.f84176f = null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        int intExtra = getIntent().getIntExtra("orientation", -1);
        if (intExtra != -1) {
            setRequestedOrientation(intExtra);
        }
    }
}
