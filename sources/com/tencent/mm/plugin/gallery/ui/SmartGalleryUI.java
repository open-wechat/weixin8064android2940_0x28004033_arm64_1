package com.tencent.mm.plugin.gallery.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import ft2.m2;
import ft2.n2;
import ft2.p0;
import ft2.x0;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import qt2.a6;
import qt2.c6;
import qt2.g5;
import qt2.h5;
import qt2.i5;
import qt2.j5;
import qt2.k5;
import qt2.l5;
import qt2.m5;
import qt2.s5;
import qt2.t5;
import qt2.u5;
import qt2.v5;
import rd5.f;
import st2.a0;
import tw4.a;

@a(19)
/* loaded from: classes10.dex */
public class SmartGalleryUI extends MMActivity {

    /* renamed from: x */
    public static final /* synthetic */ int f130218x = 0;

    /* renamed from: e */
    public RecyclerView f130219e;

    /* renamed from: f */
    public EditText f130220f;

    /* renamed from: g */
    public s5 f130221g;

    /* renamed from: h */
    public a6 f130222h;

    /* renamed from: i */
    public v5 f130223i;

    /* renamed from: m */
    public c6 f130224m;

    /* renamed from: n */
    public Button f130225n;

    /* renamed from: o */
    public int f130226o;

    /* renamed from: p */
    public int f130227p;

    /* renamed from: q */
    public String f130228q;

    /* renamed from: s */
    public ProgressDialog f130230s;

    /* renamed from: t */
    public i0 f130231t;

    /* renamed from: r */
    public boolean f130229r = false;

    /* renamed from: u */
    public boolean f130232u = true;

    /* renamed from: v */
    public final t5 f130233v = new m5(this);

    /* renamed from: w */
    public boolean f130234w = false;

    public static void K6(SmartGalleryUI smartGalleryUI, String str, boolean z16) throws Throwable {
        smartGalleryUI.f130229r = true;
        if (z16) {
            smartGalleryUI.hideVKB();
            smartGalleryUI.f130220f.clearFocus();
        }
        smartGalleryUI.f130219e.R0(smartGalleryUI.f130231t);
        smartGalleryUI.f130223i.f340070d = str;
        x0 x0VarM = p0.m();
        v5 v5Var = smartGalleryUI.f130223i;
        ExecutorService executorService = x0VarM.f233552f;
        if (executorService != null) {
            ((f) executorService).execute(v5Var);
        }
    }

    public final void L6() {
        Uri uri = n2.f233458e;
        int size = ((ArrayList) m2.f233455a.f233462d).size();
        if (size > 0) {
            this.f130225n.setEnabled(true);
        } else {
            this.f130225n.setEnabled(false);
        }
        this.f130225n.setText(a0.i(this, this.f130226o, size, this.f130227p, this.f130228q, false, null, true, false));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.co4;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "requestCode: %d, resultCode: %d.", Integer.valueOf(i16), Integer.valueOf(i17));
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("send_raw_img", false);
            this.f130234w = booleanExtra;
            intent.putExtra("send_raw_img", booleanExtra);
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str : extras.keySet()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "key: %s, value: %s.", str, extras.get(str));
                }
            }
        }
        if (1 == i16) {
            if (-2 == i17 || i17 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "just back from AlbumPreviewUI.", null);
                L6();
            } else {
                setResult(i17, intent);
                finish();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        this.f130226o = getIntent().getIntExtra("query_source_type", 3);
        this.f130227p = getIntent().getIntExtra("max_select_count", 9);
        this.f130228q = getIntent().getStringExtra("album_business_tag");
        this.f130234w = getIntent().getBooleanExtra("send_raw_img", false);
        r3 r3VarD = r3.d(this, getString(R.string.zq), true, 0, null);
        this.f130230s = r3VarD;
        r3VarD.show();
        setActionbarColor(getResources().getColor(R.color.rn));
        setNavigationbarColor(getResources().getColor(R.color.rn));
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.b8, (ViewGroup) new LinearLayout(this), false);
        viewInflate.findViewById(R.id.n0m).setOnClickListener(new g5(this));
        EditText editText = (EditText) viewInflate.findViewById(R.id.n0o);
        this.f130220f = editText;
        editText.setOnTouchListener(new h5(this));
        this.f130220f.setOnEditorActionListener(new i5(this));
        this.f130220f.addTextChangedListener(new j5(this));
        this.f130225n = (Button) viewInflate.findViewById(R.id.n0p);
        L6();
        this.f130225n.setOnClickListener(new k5(this));
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.I(new ColorDrawable(getContext().getResources().getColor(android.R.color.transparent)));
            supportActionBar.F(false);
            supportActionBar.B(false);
            supportActionBar.E(false);
            supportActionBar.D(true);
            supportActionBar.y(viewInflate);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SmartGalleryUI", "actionbar is null.", null);
        }
        i0 i0Var = new i0(this, 1);
        this.f130231t = i0Var;
        i0Var.h(getResources().getDrawable(R.drawable.b0n));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.n0n);
        this.f130219e = recyclerView;
        recyclerView.f(new l5(this));
        this.f130219e.N(this.f130231t);
        s5 s5Var = new s5(this);
        this.f130221g = s5Var;
        t5 t5Var = this.f130233v;
        s5Var.f340032f = t5Var;
        a6 a6Var = new a6(this);
        this.f130222h = a6Var;
        a6Var.f339729f = t5Var;
        this.f130219e.setLayoutManager(new LinearLayoutManager(this));
        this.f130219e.setAdapter(this.f130221g);
        c6 c6Var = new c6(this.f130219e, this.f130222h);
        this.f130224m = c6Var;
        this.f130223i = new v5(c6Var);
        x0 x0VarM = p0.m();
        u5 u5Var = new u5(this.f130221g, this.f130230s, this.f130220f);
        ExecutorService executorService = x0VarM.f233552f;
        if (executorService != null) {
            ((f) executorService).execute(u5Var);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Uri uri = n2.f233458e;
        n2 n2Var = m2.f233455a;
        n2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "clearSelectedMediaPath", null);
        ((ArrayList) n2Var.f233462d).clear();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (4 != i16 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        if (!x8.J0(this.f130220f.getText())) {
            this.f130220f.setText("");
            return true;
        }
        setResult(-2, getIntent().putExtra("send_raw_img", this.f130234w));
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f130220f.clearFocus();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        L6();
    }
}
