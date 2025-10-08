package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChattingUIPhotoInfoEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.AnimationLayout;
import com.tencent.mm.view.ViewAnimHelper$ViewInfo;
import gl.s9;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(35)
/* loaded from: classes3.dex */
public class TranslationResultUI extends MMActivity {
    public static final /* synthetic */ int D = 0;
    public float A;
    public boolean B;
    public AnimationLayout C;

    /* renamed from: e, reason: collision with root package name */
    public String f150138e;

    /* renamed from: f, reason: collision with root package name */
    public long f150139f;

    /* renamed from: g, reason: collision with root package name */
    public String f150140g;

    /* renamed from: h, reason: collision with root package name */
    public int f150141h;

    /* renamed from: i, reason: collision with root package name */
    public String f150142i;

    /* renamed from: m, reason: collision with root package name */
    public String f150143m;

    /* renamed from: n, reason: collision with root package name */
    public s9 f150144n;

    /* renamed from: o, reason: collision with root package name */
    public Bitmap f150145o;

    /* renamed from: p, reason: collision with root package name */
    public f4 f150146p;

    /* renamed from: q, reason: collision with root package name */
    public MMGestureGallery f150147q;

    /* renamed from: r, reason: collision with root package name */
    public MultiTouchImageView f150148r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f150149s;

    /* renamed from: t, reason: collision with root package name */
    public View f150150t;

    /* renamed from: u, reason: collision with root package name */
    public View f150151u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f150152v;

    /* renamed from: w, reason: collision with root package name */
    public Rect f150153w;

    /* renamed from: x, reason: collision with root package name */
    public float f150154x;

    /* renamed from: y, reason: collision with root package name */
    public float f150155y;

    /* renamed from: z, reason: collision with root package name */
    public float f150156z;

    public final void K6() {
        Rect rect = this.f150153w;
        if (rect == null) {
            finish();
            overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
        } else {
            if (this.B) {
                return;
            }
            this.B = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TranslationResultUI", "runExitAnimation, thumbRect %s", rect);
            this.C.a(this.f150149s, this.f150151u, new ViewAnimHelper$ViewInfo(this.f150153w), new c4(this), new d4(this));
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bkl;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f150151u = findViewById(R.id.m7j);
        this.f150150t = findViewById(R.id.m9u);
        this.f150149s = (ImageView) findViewById(R.id.ght);
        this.C = (AnimationLayout) findViewById(R.id.f39792vf);
        this.f150152v = (TextView) findViewById(R.id.oje);
        this.f150138e = getIntent().getStringExtra("original_file_path");
        this.f150139f = getIntent().getLongExtra("msg_id", -1L);
        this.f150140g = getIntent().getStringExtra("msg_talker");
        this.f150141h = getIntent().getIntExtra("translate_source", 0);
        this.f150153w = (Rect) getIntent().getParcelableExtra("thumb_location");
        this.f150142i = getIntent().getStringExtra("fileid");
        this.f150143m = getIntent().getStringExtra("aeskey");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TranslationResultUI", "file path %s", this.f150138e);
        if (!w6.k(this.f150138e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TranslationResultUI", "translation original file not exist!", null);
        }
        View viewFindViewById = findViewById(R.id.m9o);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.bottomMargin += oj.j(this);
        viewFindViewById.setLayoutParams(layoutParams);
        getSupportActionBar().o();
        getController().W0(this, getResources().getColor(R.color.a9e));
        getController().F0(getResources().getColor(R.color.a9e));
        this.f150147q = (MMGestureGallery) findViewById(R.id.oji);
        f4 f4Var = new f4(this, null);
        this.f150146p = f4Var;
        this.f150147q.setAdapter((SpinnerAdapter) f4Var);
        this.f150147q.setSingleClickOverListener(new x3(this));
        s9 s9VarIa = ((com.tencent.mm.plugin.scanner.p0) ((com.tencent.mm.plugin.scanner.y) bv4.n0.c(com.tencent.mm.plugin.scanner.y.class))).Ia(this.f150138e);
        this.f150144n = s9VarIa;
        if (s9VarIa == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TranslationResultUI", "translation result not found!", null);
            K6();
            return;
        }
        Bitmap bitmap = this.f150145o;
        if (bitmap == null) {
            ot4.d.f322362a.a(new z3(this), "decode_translate_result_img", true);
        } else {
            f4 f4Var2 = this.f150146p;
            f4Var2.f150208d = bitmap;
            f4Var2.notifyDataSetChanged();
        }
        if (!x8.K0(this.f150144n.field_brand)) {
            this.f150152v.setText(this.f150144n.field_brand);
            this.f150152v.setVisibility(0);
        }
        this.f150150t.setOnClickListener(new a4(this));
        View view = this.f150150t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/TranslationResultUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/TranslationResultUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f150147q.setGalleryScaleListener(new b4(this));
        i8 i8VarCh = sn0.g0.ch(this.f150140g, this.f150139f);
        if (this.f150139f == -1 || i8VarCh == null) {
            return;
        }
        ChattingUIPhotoInfoEvent chattingUIPhotoInfoEvent = new ChattingUIPhotoInfoEvent();
        chattingUIPhotoInfoEvent.f51390g.f213120a = i8VarCh;
        chattingUIPhotoInfoEvent.e();
        Rect rect = new Rect();
        this.f150153w = rect;
        dl.j2 j2Var = chattingUIPhotoInfoEvent.f51391h;
        int i16 = j2Var.f213223a;
        rect.left = i16;
        int i17 = j2Var.f213224b;
        rect.top = i17;
        rect.right = j2Var.f213225c + i16;
        rect.bottom = j2Var.f213226d + i17;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f150145o = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        K6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().getDecorView().setBackgroundDrawable(null);
        getWindow().getDecorView().setSystemUiVisibility(5892);
    }
}
