package com.tencent.mm.plugin.game.media;

import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.game.report.l;
import com.tencent.mm.plugin.game.commlib.i;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import ft2.p0;
import g70.f;
import h70.j;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import je0.c;
import ji1.h0;
import org.json.JSONArray;
import org.json.JSONException;
import rv2.a2;
import rv2.l1;
import rv2.m1;
import rv2.n1;
import rv2.o1;
import rv2.p1;
import rv2.q1;
import rv2.t;
import rv2.w0;
import tw4.e1;
import x10.y;
import y10.k0;

/* loaded from: classes6.dex */
public class GamePublishGalleryUI extends MMActivity {

    /* renamed from: e */
    public TextViewWithBottomLine f131626e;

    /* renamed from: f */
    public TextViewWithBottomLine f131627f;

    /* renamed from: g */
    public ViewPager f131628g;

    /* renamed from: h */
    public GameLocalGalleryView f131629h;

    /* renamed from: i */
    public a2 f131630i;

    /* renamed from: m */
    public int f131631m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    public final void K6() throws JSONException, Resources.NotFoundException, IOException {
        int i16;
        View view;
        ?? r26;
        TextView textView;
        getController().W0(this, getResources().getColor(R.color.aaw));
        TextViewWithBottomLine textViewWithBottomLine = (TextViewWithBottomLine) findViewById(R.id.gnq);
        this.f131626e = textViewWithBottomLine;
        textViewWithBottomLine.setOnClickListener(new l1(this));
        TextViewWithBottomLine textViewWithBottomLine2 = (TextViewWithBottomLine) findViewById(R.id.gn7);
        this.f131627f = textViewWithBottomLine2;
        textViewWithBottomLine2.setOnClickListener(new m1(this));
        ((TextView) findViewById(R.id.glb)).setOnClickListener(new n1(this));
        this.f131628g = (ViewPager) findViewById(R.id.gpk);
        ArrayList arrayList = new ArrayList();
        int intExtra = getIntent().getIntExtra("query_media_type", 3);
        boolean booleanExtra = getIntent().getBooleanExtra("game_haowan_force_select", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("game_straight_to_publish", false);
        this.f131631m = getIntent().getIntExtra("game_haowan_source_scene_id", 0);
        GameGalleryFragment gameGalleryFragment = new GameGalleryFragment();
        int i17 = r4.H(t.b("game_haowan_mmkv_key")).getInt("game_last_choose_gallery", 0);
        if (intExtra == 1) {
            gameGalleryFragment.f131614d = new FrameLayout(this);
            i16 = 1;
        } else {
            int intExtra2 = getIntent().getIntExtra("game_media_default_type", 0);
            if (intExtra2 == 1 || intExtra2 == 2) {
                i17 = intExtra2;
            }
            i16 = (i17 != 1 && i17 == 2) ? 1 : 0;
            this.f131630i = new a2(this);
            getIntent().getBooleanExtra("game_haowan_ignore_video_preview", true);
            a2 a2Var = this.f131630i;
            int i18 = this.f131631m;
            a2Var.f349748r = booleanExtra;
            if (booleanExtra && (view = a2Var.f349744n) != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "setConfig", "(ZZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(view, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "setConfig", "(ZZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            a2Var.f349749s = booleanExtra2;
            a2Var.f349750t = i18;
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
            this.f131630i.setLocalAlbumInfos(jSONArray);
            this.f131630i.setBackgroundColor(getResources().getColor(R.color.aaw));
            gameGalleryFragment.f131614d = this.f131630i;
        }
        arrayList.add(gameGalleryFragment);
        GameGalleryFragment gameGalleryFragment2 = new GameGalleryFragment();
        GameLocalGalleryView gameLocalGalleryView = new GameLocalGalleryView(this);
        this.f131629h = gameLocalGalleryView;
        int i19 = this.f131631m;
        gameLocalGalleryView.f131622m = booleanExtra;
        if (booleanExtra && (textView = gameLocalGalleryView.f131618f) != null) {
            textView.setVisibility(8);
        }
        gameLocalGalleryView.f131623n = booleanExtra2;
        gameLocalGalleryView.f131624o = i19;
        this.f131629h.setQueryType(intExtra);
        this.f131629h.setSelectLimitCount(getIntent().getIntExtra("max_select_count", 9));
        gameGalleryFragment2.f131614d = this.f131629h;
        arrayList.add(gameGalleryFragment2);
        this.f131628g.setAdapter(new w0(getSupportFragmentManager(), arrayList));
        this.f131628g.addOnPageChangeListener(new o1(this));
        pv2.i iVar = pv2.i.f331122a;
        if (!(pv2.i.b() != 4)) {
            r26 = 1;
            if (i16 % 2 != 1) {
                this.f131626e.setSelected(true);
                this.f131627f.setSelected(false);
                L6(i16, false);
            }
            l.c(a3.f181960a, 87, 8767, 0, 1, 87, xd0.a.c(new HashMap()));
        }
        r26 = 1;
        this.f131626e.setSelected(false);
        this.f131627f.setSelected(r26);
        L6(r26, false);
        l.c(a3.f181960a, 87, 8767, 0, 1, 87, xd0.a.c(new HashMap()));
    }

    public void L6(int i16, boolean z16) throws Resources.NotFoundException {
        a2 a2Var;
        int i17 = i16 % 2;
        if (i17 != 0 || (a2Var = this.f131630i) == null) {
            GameLocalGalleryView gameLocalGalleryView = this.f131629h;
            if (!gameLocalGalleryView.f131621i) {
                gameLocalGalleryView.c(0, 1, null);
            }
            gameLocalGalleryView.f131621i = true;
            a2 a2Var2 = this.f131630i;
            if (a2Var2 != null) {
                a2Var2.f349746p.dismiss();
                e4 e4Var = a2Var2.f349752v;
                if (e4Var != null) {
                    e4Var.d();
                }
            }
        } else {
            if (!a2Var.f349747q) {
                a2Var.f(0, 1, new HashMap());
            }
            a2Var.f349747q = true;
            this.f131630i.d();
        }
        this.f131628g.setCurrentItem(i16);
        if (z16) {
            l.c(a3.f181960a, 87, i17 == 0 ? 8762 : 8767, 0, 1, this.f131631m, vd0.a.a(7, new HashMap()));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bgb;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x019c A[RETURN] */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r23, int r24, android.content.Intent r25) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.media.GamePublishGalleryUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException, IOException {
        super.onCreate(bundle);
        if (((f) ((j) n0.c(j.class))).ga(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 145, getString(R.string.hht), getString(Build.VERSION.SDK_INT < 33 ? R.string.fm9 : R.string.msl))) {
            K6();
        }
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        supportRequestWindowFeature(10);
        supportRequestWindowFeature(1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        TextViewWithBottomLine textViewWithBottomLine = this.f131626e;
        if (textViewWithBottomLine == null || !textViewWithBottomLine.isSelected()) {
            t.g(2);
        } else {
            t.g(1);
        }
        super.onDestroy();
        GameLocalGalleryView gameLocalGalleryView = this.f131629h;
        if (gameLocalGalleryView != null) {
            gameLocalGalleryView.getClass();
            ((y) ((k0) n0.c(k0.class))).getClass();
            p0.j().f(gameLocalGalleryView);
        }
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        h0.b();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws JSONException, Resources.NotFoundException, IOException {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.GamePublishGalleryUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.GamePublishGalleryUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 145) {
            return;
        }
        if (iArr[0] == 0) {
            K6();
        } else {
            e1.B(this, getString(R.string.fot), getString(R.string.hht), getString(R.string.g6z), getString(R.string.fic), false, new p1(this), new q1(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        h0.a(true, true, true);
    }
}
