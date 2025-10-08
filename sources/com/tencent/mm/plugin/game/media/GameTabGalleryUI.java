package com.tencent.mm.plugin.game.media;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.commlib.i;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import g70.f;
import h70.j;
import java.io.IOException;
import ji1.h0;
import org.json.JSONArray;
import org.json.JSONException;
import rv2.j2;
import rv2.k2;
import rv2.l2;
import rv2.w2;
import tw4.e1;

/* loaded from: classes3.dex */
public class GameTabGalleryUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public w2 f131640e;

    public final void K6() throws JSONException, IOException {
        this.f131640e = new w2(getContext(), 38531);
        boolean booleanExtra = getIntent().getBooleanExtra("game_haowan_ignore_video_preview", true);
        int intExtra = getIntent().getIntExtra("game_haowan_source_scene_id", 0);
        w2 w2Var = this.f131640e;
        w2Var.f350012o = booleanExtra;
        w2Var.f350013p = intExtra;
        String stringExtra = getIntent().getStringExtra("game_haowan_local_albums_info");
        JSONArray jSONArray = new JSONArray();
        if (!x8.K0(stringExtra)) {
            try {
                jSONArray = new JSONArray(stringExtra);
            } catch (JSONException unused) {
            }
        }
        if (jSONArray.length() == 0) {
            jSONArray = i.d();
        }
        this.f131640e.setLocalAlbumInfos(jSONArray);
        setContentView(this.f131640e);
        setMMTitle(R.string.fm7);
        setBackBtn(new j2(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 38531 && i17 == -1) {
            setResult(i17, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, IOException {
        super.onCreate(bundle);
        if (((f) ((j) n0.c(j.class))).ga(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 145, getString(R.string.hht), getString(Build.VERSION.SDK_INT < 33 ? R.string.fm9 : R.string.msl))) {
            K6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        h0.b();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws JSONException, IOException {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.GameTabGalleryUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.GameTabGalleryUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 145) {
            return;
        }
        if (iArr[0] == 0) {
            K6();
        } else {
            e1.B(this, getString(R.string.fot), getString(R.string.hht), getString(R.string.g6z), getString(R.string.fic), false, new k2(this), new l2(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        h0.a(true, true, true);
    }
}
