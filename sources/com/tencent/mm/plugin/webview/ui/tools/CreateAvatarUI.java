package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import wq4.kc4;
import wq4.qc3;
import wq4.vl4;

/* loaded from: classes6.dex */
public class CreateAvatarUI extends MMActivity implements com.tencent.mm.modelbase.u0, a45.e {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f173532z = 0;

    /* renamed from: e, reason: collision with root package name */
    public InputMethodManager f173533e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f173534f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f173535g;

    /* renamed from: h, reason: collision with root package name */
    public String f173536h;

    /* renamed from: i, reason: collision with root package name */
    public String f173537i;

    /* renamed from: m, reason: collision with root package name */
    public String f173538m;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f173541p;

    /* renamed from: q, reason: collision with root package name */
    public volatile vk4.m f173542q;

    /* renamed from: r, reason: collision with root package name */
    public String f173543r;

    /* renamed from: u, reason: collision with root package name */
    public String f173546u;

    /* renamed from: n, reason: collision with root package name */
    public boolean f173539n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f173540o = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f173544s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f173545t = false;

    /* renamed from: v, reason: collision with root package name */
    public String f173547v = "";

    /* renamed from: w, reason: collision with root package name */
    public boolean f173548w = false;

    /* renamed from: x, reason: collision with root package name */
    public long f173549x = 0;

    /* renamed from: y, reason: collision with root package name */
    public long f173550y = 0;

    @Override // a45.e
    public void K5(String str) {
        tw4.e1.i(this, R.string.it9, R.string.itb);
    }

    public final void K6() {
        if (!this.f173548w && this.f173534f.getText().toString().equals(this.f173547v)) {
            finish();
            return;
        }
        final com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, true);
        i1Var.q(this.f173545t ? getContext().getResources().getString(R.string.lso) : getContext().getResources().getString(R.string.lsl), 17, 0);
        i1Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.webview.ui.tools.CreateAvatarUI$$a
            @Override // tw4.o4
            public final void onCreateMMMenu(tw4.g4 g4Var) {
                int i16 = CreateAvatarUI.f173532z;
                CreateAvatarUI createAvatarUI = this.f173551d;
                g4Var.d(0, createAvatarUI.getContext().getResources().getColor(R.color.f36314a31), createAvatarUI.getContext().getResources().getString(R.string.lsn));
                g4Var.f(1, createAvatarUI.getContext().getResources().getString(R.string.lsm));
            }
        };
        i1Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.webview.ui.tools.CreateAvatarUI$$b
            @Override // tw4.t4
            public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                int i17 = CreateAvatarUI.f173532z;
                CreateAvatarUI createAvatarUI = this.f173552d;
                createAvatarUI.getClass();
                int itemId = menuItem.getItemId();
                if (itemId == 0) {
                    createAvatarUI.finish();
                } else {
                    if (itemId != 1) {
                        return;
                    }
                    i1Var.t();
                }
            }
        };
        i1Var.u();
    }

    public final void L6(String str, String str2, String str3, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "doAddAvatar appid: %s", str);
        O6();
        rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.t0(str, str2, str3, i16));
        this.f173549x = System.currentTimeMillis();
    }

    public final void M6(String str, String str2) {
        O6();
        int intExtra = getIntent().getIntExtra("extra_edit_avatar_id", -1);
        String str3 = this.f173537i;
        if (str2 == null) {
            str2 = "";
        }
        rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.j1(intExtra, str3, str, str2, this.f173546u, this.f173548w));
    }

    public final boolean N6(int i16) {
        if (i16 == 1 || i16 == 2 || i16 == 7 || i16 == 8) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreateAvatarUI", "isNetworkAvailable false, errType = " + i16, null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreateAvatarUI", "isNetworkAvailable false, not connected", null);
        return false;
    }

    public final void O6() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173541p;
        if (r3Var == null || r3Var.isShowing()) {
            this.f173541p = tw4.e1.P(this, null, getString(R.string.blv), true, true, new k(this));
        } else {
            this.f173541p.show();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z16 = true;
        if (motionEvent.getAction() != 0) {
            return getWindow().superDispatchTouchEvent(motionEvent) || onTouchEvent(motionEvent);
        }
        View currentFocus = getCurrentFocus();
        if (currentFocus == null || !(currentFocus instanceof EditText)) {
            z16 = false;
        } else {
            int[] iArr = {0, 0};
            currentFocus.getLocationInWindow(iArr);
            int i16 = iArr[0];
            int i17 = iArr[1];
            int height = currentFocus.getHeight() + i17;
            int width = currentFocus.getWidth() + i16;
            if (motionEvent.getX() > i16 && motionEvent.getX() < width && motionEvent.getY() > i17 && motionEvent.getY() < height) {
                this.f173534f.setCursorVisible(true);
                z16 = false;
            }
        }
        if (z16) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            this.f173533e = inputMethodManager;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                this.f173534f.setCursorVisible(false);
                getWindow().getDecorView().requestFocus();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // a45.e
    public void f1(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        this.f173544s = true;
        boolean z16 = this.f173545t;
        vk4.l lVar = vk4.l.FAIL;
        vk4.l lVar2 = vk4.l.SUCCESS;
        if (z16) {
            if (this.f173542q != null && this.f173542q.f384067f == lVar2) {
                M6(str, this.f173543r);
                return;
            }
            if (this.f173542q != null && this.f173542q.f384067f == lVar) {
                O6();
                this.f173542q.a(this.f173536h, this.f173537i);
                return;
            } else if (this.f173542q == null) {
                M6(str, this.f173538m);
                return;
            } else {
                O6();
                return;
            }
        }
        if (!this.f173540o && this.f173542q != null && !this.f173539n) {
            if (this.f173542q.f384067f == lVar2) {
                L6(this.f173537i, str, this.f173543r, 1);
                return;
            } else if (this.f173542q.f384067f != lVar) {
                O6();
                return;
            } else {
                O6();
                this.f173542q.a(this.f173536h, this.f173537i);
                return;
            }
        }
        String str2 = this.f173538m;
        if (str2 != null && !str2.isEmpty()) {
            L6(this.f173537i, str, this.f173538m, 1);
            return;
        }
        Bitmap bitmapF0 = com.tencent.mm.sdk.platformtools.x.f0(com.tencent.mm.sdk.platformtools.x.X(R.raw.default_avatar), 500, 500, false);
        String str3 = this.f173537i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        com.tencent.mm.sdk.platformtools.x.h(bitmapF0, Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CreateAvatarUI", e16, "", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "doAddAvatar appid: %s", str3);
        O6();
        rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.t0(str3, str, byteArray, 0));
        this.f173549x = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a38;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.vfs.x1 x1VarM;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreateAvatarUI", "Get image from album failed", null);
            return;
        }
        if (i16 == 4) {
            if (intent == null) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.setClassName(this, "com.tencent.mm.plugin.gallery.picker.view.ImageCropUI");
            intent2.putExtra("CropImageMode", 1);
            intent2.putExtra("CropImage_Filter", true);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            intent2.putExtra("CropImage_OutputPath", com.tencent.mm.modelavatar.b1.da().f(nt0.w1.s() + ".crop", true, false));
            intent2.putExtra("CropImage_ImgPath", (String) null);
            intent2.putExtra("CropImage_from_scene", 3);
            com.tencent.mm.ui.tools.p0.a(this, intent, intent2, py2.a.a(), 5, null);
            return;
        }
        if (i16 == 5 && intent != null) {
            String stringExtra = intent.getStringExtra("CropImage_OutputPath");
            if (stringExtra == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreateAvatarUI", "crop picture failed", null);
                return;
            }
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(stringExtra);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = com.tencent.mm.vfs.e8.k(str, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "onActivityResult(CROP_PICTURE_FOR_AVATAR)  file:%s, size:%d", stringExtra, Long.valueOf((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L));
            this.f173536h = stringExtra;
            this.f173544s = false;
            this.f173539n = false;
            this.f173540o = false;
            this.f173548w = true;
            enableOptionMenu(true);
            this.f173535g.setImageBitmap(com.tencent.mm.graphics.e.c(stringExtra));
            if (this.f173542q == null) {
                this.f173542q = new vk4.m();
                this.f173542q.f384064c.observe(this, new j(this));
            }
            this.f173543r = null;
            this.f173542q.a(this.f173536h, this.f173537i);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            setMMTitle(getString(R.string.h87));
        } else {
            setMMTitle(stringExtra);
        }
        this.f173537i = getIntent().getStringExtra("0");
        this.f173538m = getIntent().getStringExtra("default_fileid");
        this.f173545t = getIntent().getBooleanExtra("extra_is_edit_page", false);
        this.f173534f = (EditText) findViewById(R.id.kbk);
        this.f173535g = (ImageView) findViewById(R.id.a_g);
        setBackBtn(new c(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new d(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(false);
        this.f173534f.setOnEditorActionListener(new e(this));
        this.f173534f.setOnKeyListener(new f(this));
        this.f173534f.setHintTextColor(getResources().getColor(R.color.f36062tk));
        this.f173534f.addTextChangedListener(new g(this));
        this.f173534f.setOnTouchListener(new h(this));
        findViewById(R.id.bu7).setOnClickListener(new i(this));
        if (this.f173545t) {
            this.f173547v = getIntent().getStringExtra("extra_edit_frefill_avatar_name");
            this.f173546u = getIntent().getStringExtra("extra_edit_frefill_avatar_icon");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f173547v)) {
                this.f173534f.setText(this.f173547v);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f173546u)) {
                getResources().getDimension(R.dimen.a9h);
                vu0.a.b().g(this.f173546u, this.f173535g);
            }
        }
        Intent intent = getIntent();
        if (intent == null || !intent.getBooleanExtra("extra_call_by_appbrand", false)) {
            return;
        }
        vk4.b.INSTANCE.c(4, "");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173541p;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.d().s(2500, this);
        rg0.j1.d().s(2785, this);
        rg0.j1.d().s(2667, this);
        rg0.j1.d().s(29251, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.d().a(2500, this);
        rg0.j1.d().a(2785, this);
        rg0.j1.d().a(2667, this);
        rg0.j1.d().a(29251, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16 = n1Var instanceof com.tencent.mm.plugin.webview.model.t0;
        vk4.b bVar = vk4.b.INSTANCE;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "onAddAvatarEnd errType:%d errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173541p;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                vl4 vl4Var = ((wq4.n3) ((com.tencent.mm.plugin.webview.model.t0) n1Var).f173043d.f66621b.f66604a).f405343d;
                Intent intent = new Intent();
                intent.putExtra(gl.d4.COL_ID, vl4Var.f412615d);
                intent.putExtra("nickname", vl4Var.f412616e);
                intent.putExtra("avatarurl", vl4Var.f412617f);
                setResult(-1, intent);
                finish();
            } else if (N6(i16)) {
                tw4.e1.r(this, str, getString(R.string.blo));
            } else {
                tw4.e1.r(this, getString(R.string.l8c), getString(R.string.blo));
            }
            bVar.b(6, (int) (System.currentTimeMillis() - this.f173549x), i17);
            return;
        }
        if (n1Var instanceof com.tencent.mm.plugin.webview.model.a1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "onGetRandomAvatarEnd errType:%d errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (i16 == 0 && i17 == 0) {
                qc3 qc3Var = (qc3) ((com.tencent.mm.plugin.webview.model.a1) n1Var).f172724d.f66621b.f66604a;
                wu0.f fVar = new wu0.f();
                fVar.f417294o = R.raw.default_avatar;
                fVar.f417300u = getResources().getDimension(R.dimen.a9h);
                fVar.f417299t = true;
                vu0.a.b().h(qc3Var.f408196e, this.f173535g, fVar.a());
                this.f173540o = true;
                this.f173539n = false;
                this.f173538m = qc3Var.f408197f;
                this.f173548w = true;
                enableOptionMenu(true);
            } else if (N6(i16)) {
                tw4.e1.r(this, str, getString(R.string.blq));
            } else {
                tw4.e1.r(this, getString(R.string.l8c), getString(R.string.blq));
            }
            bVar.b(5, (int) (System.currentTimeMillis() - this.f173550y), i17);
            return;
        }
        if (!(n1Var instanceof com.tencent.mm.plugin.webview.model.w0)) {
            if (n1Var instanceof com.tencent.mm.plugin.webview.model.j1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "onModAvatarEnd errType:%d errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f173541p;
                if (r3Var2 != null) {
                    r3Var2.dismiss();
                }
                if (i16 != 0 || i17 != 0) {
                    if (N6(i16)) {
                        tw4.e1.r(this, str, getString(R.string.lsp));
                        return;
                    } else {
                        tw4.e1.r(this, getString(R.string.l8c), getString(R.string.lsp));
                        return;
                    }
                }
                com.tencent.mm.modelbase.o oVar = ((com.tencent.mm.plugin.webview.model.j1) n1Var).f172919d;
                com.tencent.mm.protobuf.f fVar2 = oVar != null ? oVar.f66621b.f66604a : null;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ModAvatarResp");
                vl4 vl4Var2 = ((kc4) fVar2).f403034d;
                Intent intent2 = new Intent();
                intent2.putExtra(gl.d4.COL_ID, vl4Var2.f412615d);
                intent2.putExtra("nickname", vl4Var2.f412616e);
                intent2.putExtra("avatarurl", vl4Var2.f412617f);
                intent2.putExtra("desc", vl4Var2.f412618g);
                setResult(-1, intent2);
                finish();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "onGetCreateAvatarEnd errType:%d errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (this.f173542q == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreateAvatarUI", "uploadEngine == null, multi-Thread Error, thread name = " + Thread.currentThread().getName(), null);
            return;
        }
        vk4.m mVar = this.f173542q;
        mVar.getClass();
        com.tencent.mm.plugin.webview.model.w0 w0Var = (com.tencent.mm.plugin.webview.model.w0) n1Var;
        String str2 = w0Var.f173092f;
        boolean zEquals = str2.equals(mVar.f384066e);
        vk4.l lVar = vk4.l.SUCCESS;
        if (!zEquals) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VestImgUploadEngine", "currentPath=%s,callbackPath=%s, path updated after onSceneEnd", mVar.f384066e, str2);
        } else if (i16 == 0 && i17 == 0) {
            mVar.f384067f = lVar;
            wq4.l3 l3Var = (wq4.l3) w0Var.f173090d.f66621b.f66604a;
            mVar.f384064c.postValue(l3Var.f403704d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VestImgUploadEngine", "file id create success: %s", l3Var.f403704d);
        } else {
            mVar.f384067f = vk4.l.FAIL;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VestImgUploadEngine", "file id create failed: errType = %s, errCode = %s, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        }
        if (this.f173544s) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f173541p;
            if (r3Var3 != null) {
                r3Var3.dismiss();
            }
            if (this.f173542q.f384067f == lVar) {
                return;
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var4 = this.f173541p;
            if (r3Var4 != null) {
                r3Var4.dismiss();
            }
            if (N6(i16)) {
                tw4.e1.r(this, str, getString(R.string.blo));
                return;
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var5 = this.f173541p;
            if (r3Var5 != null) {
                r3Var5.dismiss();
            }
            tw4.e1.r(this, getString(R.string.l8c), getString(R.string.blo));
        }
    }

    @Override // a45.e
    public void z0(String str) {
        tw4.e1.i(this, R.string.it_, R.string.itb);
    }
}
