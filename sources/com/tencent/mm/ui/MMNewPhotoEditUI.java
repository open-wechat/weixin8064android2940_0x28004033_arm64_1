package com.tencent.mm.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@tw4.a(19)
/* loaded from: classes13.dex */
public class MMNewPhotoEditUI extends MMActivity implements vj.m6 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f185326u = 0;

    /* renamed from: e, reason: collision with root package name */
    public vj.q9 f185327e;

    /* renamed from: f, reason: collision with root package name */
    public String f185328f;

    /* renamed from: g, reason: collision with root package name */
    public long f185329g;

    /* renamed from: h, reason: collision with root package name */
    public String f185330h;

    /* renamed from: i, reason: collision with root package name */
    public String f185331i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f185332m;

    /* renamed from: n, reason: collision with root package name */
    public int f185333n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f185334o;

    /* renamed from: q, reason: collision with root package name */
    public PhotoEditProxy f185336q;

    /* renamed from: s, reason: collision with root package name */
    public Dialog f185338s;

    /* renamed from: p, reason: collision with root package name */
    public final or4.k f185335p = new or4.k(this);

    /* renamed from: r, reason: collision with root package name */
    public final List f185337r = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f185339t = null;

    public static void K6(MMNewPhotoEditUI mMNewPhotoEditUI, String str) {
        mMNewPhotoEditUI.getClass();
        Intent intent = new Intent();
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 8);
        intent.putExtra("select_is_ret", true);
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("image_path", str);
        intent.putExtra("Retr_Msg_Type", 0);
        oq4.l.v(mMNewPhotoEditUI, ".ui.transmit.SelectConversationUI", intent, 1);
    }

    public static void L6(MMNewPhotoEditUI mMNewPhotoEditUI, int i16) {
        int i17 = mMNewPhotoEditUI.f185333n;
        int i18 = (i17 == 290 || i17 == 291) ? 1 : (i17 == 4 || i17 == 293) ? 2 : 0;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(13858, Integer.valueOf(i18), 1, 1, Integer.valueOf(i16));
        int iB = ((fs4.n) mMNewPhotoEditUI.f185327e.b()).b();
        int iE = ((fs4.n) mMNewPhotoEditUI.f185327e.b()).e();
        int iC = ((fs4.n) mMNewPhotoEditUI.f185327e.b()).c();
        int iA = ((fs4.n) mMNewPhotoEditUI.f185327e.b()).a();
        ((fs4.n) mMNewPhotoEditUI.f185327e.b()).getClass();
        ul.d dVar = (ul.d) ArtistCacheManager.a().c(gk.a.CROP_PHOTO);
        int i19 = (dVar != null && dVar.T(true) > 0) ? 1 : 0;
        boolean zH = ((fs4.n) mMNewPhotoEditUI.f185327e.b()).h();
        int iF = ((fs4.n) mMNewPhotoEditUI.f185327e.b()).f();
        Object[] objArr = new Object[8];
        objArr[0] = Integer.valueOf(iB);
        objArr[1] = Integer.valueOf(iE);
        objArr[2] = Integer.valueOf(iC);
        objArr[3] = Integer.valueOf(iA);
        objArr[4] = Integer.valueOf(i19);
        objArr[5] = Integer.valueOf(iF);
        objArr[6] = Integer.valueOf(mMNewPhotoEditUI.f185334o ? 5 : 4);
        objArr[7] = Boolean.valueOf(zH);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNewPhotoEditUI", "[reportPhotoEdit] emojiCount:%s,textCount:%s,mosaicCount:%s,penCount:%s,isCrop:%s,undoCount:%s,mSmallPreview:%s isRotaion:%s", objArr);
        Object[] objArr2 = new Object[11];
        objArr2[0] = 0;
        objArr2[1] = 1;
        objArr2[2] = Integer.valueOf(iB);
        objArr2[3] = Integer.valueOf(iE);
        objArr2[4] = Integer.valueOf(iC);
        objArr2[5] = Integer.valueOf(iA);
        objArr2[6] = Integer.valueOf(i19);
        objArr2[7] = Integer.valueOf(iF);
        objArr2[8] = 1;
        objArr2[9] = Integer.valueOf(mMNewPhotoEditUI.f185334o ? 5 : 4);
        objArr2[10] = Integer.valueOf(zH ? 1 : 0);
        g0Var.c(13857, objArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M6(com.tencent.mm.ui.MMNewPhotoEditUI r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.MMNewPhotoEditUI.M6(com.tencent.mm.ui.MMNewPhotoEditUI, java.lang.String):void");
    }

    public final void N6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNewPhotoEditUI", "[setProgress] isVisible:%s", Boolean.valueOf(z16));
        if (z16) {
            this.f185339t = com.tencent.mm.ui.widget.dialog.r3.g(this, getString(R.string.hly), true, 0, null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f185339t;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f185339t.dismiss();
        this.f185339t = null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c7q;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.cgi);
        ((k70.e) ((l70.e) bv4.n0.c(l70.e.class))).getClass();
        yi.l lVar = new yi.l();
        this.f185327e = lVar;
        vj.n9 n9Var = new vj.n9();
        int i16 = this.f185333n;
        n9Var.f383233b = (i16 == 291 || i16 == 293) ? false : true;
        n9Var.f383234c = true;
        n9Var.f383232a = vj.p9.PHOTO;
        n9Var.f383235d = this.f185328f;
        lVar.d(n9Var);
        vj.s sVarC = this.f185327e.c(getContext());
        sVarC.setActionBarCallback(this);
        frameLayout.addView(sVarC, new FrameLayout.LayoutParams(-1, -1));
        sVarC.setSelectedFeatureListener(new md(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || i16 != 1 || intent == null) {
            if (intent == null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f185331i) && this.f185333n == 291) {
                com.tencent.mm.vfs.w6.h(this.f185331i);
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        this.f185338s = tw4.e1.P(getContext(), "", getString(R.string.f48512hi3), true, false, null);
        String stringExtra2 = intent.getStringExtra("custom_send_text");
        PhotoEditProxy photoEditProxy = this.f185336q;
        photoEditProxy.sendImage(stringExtra2, this.f185331i, photoEditProxy.getSelfUsername(), stringExtra);
        Dialog dialog = this.f185338s;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (this.f185332m) {
            mt4.c.f(this.f185331i, this);
        } else {
            com.tencent.mm.vfs.w6.h(this.f185331i);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f185327e.e()) {
            return;
        }
        int i16 = this.f185333n;
        if (i16 == 290 || i16 == 291) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13859, 1, 2);
        } else if (i16 == 4 || i16 == 293) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13859, 2, 2);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13859, 0, 2);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        fullScreenNoTitleBar(true, 0L);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(67108864);
        t0.a(this, false);
        or4.k kVar = this.f185335p;
        this.f185336q = new PhotoEditProxy(kVar);
        kVar.a(new ld(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f185327e.f();
        this.f185335p.d();
    }

    @Override // vj.m6
    public void onFinish() {
        int i16 = this.f185333n;
        if (i16 == 290 || i16 == 291) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13859, 1, 1);
        } else if (i16 == 4 || i16 == 293) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13859, 2, 1);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13859, 0, 1);
        }
        int i17 = this.f185333n;
        if (i17 != 291 && i17 != 293) {
            N6(true);
            this.f185327e.g(new rd(this, -1), true);
            return;
        }
        AppCompatActivity context = getContext();
        LayoutInflater.from(context);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, false);
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        nd ndVar = new nd(this);
        qd qdVar = new qd(this);
        AppCompatActivity context2 = getContext();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            tw4.h4 h4Var = (tw4.h4) ((MenuItem) it.next());
            h4Var.f367668x = null;
            h4Var.f367669y = null;
        }
        arrayList.clear();
        tw4.g4 g4Var = new tw4.g4(context);
        ndVar.onCreateMMMenu(g4Var);
        if (g4Var.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = ndVar;
            i1Var.f198469q = qdVar;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        tw4.e1.a(context2, null);
    }
}
