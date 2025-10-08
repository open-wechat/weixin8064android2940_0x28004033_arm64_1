package com.tencent.mm.plugin.facedetectaction.ui;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.facedetectlight.ui.PreviewFrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMTextureView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import lq2.c;
import rz1.i;
import rz1.u;
import sz1.j;
import sz1.k;
import sz1.l;
import sz1.m;
import sz1.n;
import tw4.a;
import uz1.q;

@a(3)
/* loaded from: classes13.dex */
public class FaceActionUI extends MMActivity {
    public static final /* synthetic */ int K = 0;
    public q A;
    public i B;
    public int C;
    public int D;
    public int E;
    public long F;
    public long G;
    public int H;

    /* renamed from: e, reason: collision with root package name */
    public RelativeLayout f94638e;

    /* renamed from: f, reason: collision with root package name */
    public RelativeLayout f94639f;

    /* renamed from: g, reason: collision with root package name */
    public RelativeLayout f94640g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f94641h;

    /* renamed from: i, reason: collision with root package name */
    public PreviewFrameLayout f94642i;

    /* renamed from: m, reason: collision with root package name */
    public FaceActionMask f94643m;

    /* renamed from: n, reason: collision with root package name */
    public MMTextureView f94644n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f94645o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f94646p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f94647q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f94648r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f94649s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f94650t;

    /* renamed from: u, reason: collision with root package name */
    public Button f94651u;

    /* renamed from: v, reason: collision with root package name */
    public Button f94652v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f94653w;

    /* renamed from: y, reason: collision with root package name */
    public int f94655y;

    /* renamed from: z, reason: collision with root package name */
    public String f94656z;

    /* renamed from: x, reason: collision with root package name */
    public boolean f94654x = false;
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public int f94637J = 0;

    public void K6(String str, int i16, String str2, String str3) {
        m2.j("MicroMsg.FaceActionUI", "callbackDetectFailed\uff08\uff09", null);
        Bundle bundle = new Bundle();
        bundle.putString("token", str2);
        bundle.putString("serial_id", str3);
        L6(str, i16, bundle, Boolean.valueOf(this.f94654x));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L6(java.lang.String r8, int r9, android.os.Bundle r10, java.lang.Boolean r11) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI.L6(java.lang.String, int, android.os.Bundle, java.lang.Boolean):void");
    }

    public final void M6() {
        this.f94638e = (RelativeLayout) findViewById(R.id.do8);
        this.f94642i = (PreviewFrameLayout) findViewById(R.id.f40874do2);
        MMTextureView mMTextureView = (MMTextureView) findViewById(R.id.f40873do1);
        this.f94644n = mMTextureView;
        mMTextureView.setVisibility(4);
        this.f94643m = (FaceActionMask) findViewById(R.id.f40875do3);
        ImageView imageView = (ImageView) findViewById(R.id.dme);
        this.f94648r = imageView;
        imageView.post(new k(this));
        TextView textView = (TextView) findViewById(R.id.f40876do4);
        this.f94646p = textView;
        textView.post(new l(this));
        ((TextView) findViewById(R.id.dmd)).setOnClickListener(new m(this));
        this.f94637J = 0;
    }

    public final void N6() {
        m2.j("MicroMsg.FaceActionUI", "preview", null);
        q qVar = this.A;
        if (qVar != null) {
            qVar.f377049q = true;
            m2.j("MicroMsg.FaceActionUI", "mCamera \uff01= null", null);
        }
        this.f94646p.setText(R.string.c7o);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a_w;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f94637J == 3) {
            K6("fail", this.C, "", this.I);
        } else {
            u.B.a();
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.FaceActionUI", "onCreate()", null);
        super.onCreate(bundle);
        c.c().f53415e = 1L;
        c.j("enter");
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(2097280);
        this.D = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.E = 0;
        this.F = SystemClock.elapsedRealtime();
        this.H = 4;
        getWindow().getDecorView().setSystemUiVisibility(1280);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        this.f94645o = (ImageView) findViewById(R.id.aar);
        M6();
        this.f94639f = (RelativeLayout) findViewById(R.id.dox);
        this.f94640g = (RelativeLayout) findViewById(R.id.doy);
        this.f94641h = (RelativeLayout) findViewById(R.id.dow);
        this.f94639f.setVisibility(4);
        this.f94640g.setVisibility(4);
        this.f94641h.setVisibility(4);
        this.f94647q = (ImageView) findViewById(R.id.dna);
        this.f94649s = (ImageView) findViewById(R.id.dn6);
        this.f94650t = (ImageView) findViewById(R.id.dng);
        this.f94653w = (TextView) findViewById(R.id.dne);
        this.f94651u = (Button) findViewById(R.id.dnc);
        this.f94652v = (Button) findViewById(R.id.dnd);
        if (x8.K0(u.B.f351116i)) {
            this.f94652v.setVisibility(8);
        } else {
            this.f94652v.setText(u.B.f351116i);
            this.f94652v.setOnClickListener(new n(this));
        }
        if (!s0.b(this)) {
            m2.j("MicroMsg.FaceActionUI", "carson: no camera permission. request permission", null);
            return;
        }
        m2.j("MicroMsg.FaceActionUI", "carson: checkFacePermissionAnd Request true and do init ", null);
        this.B = new sz1.c(this);
        u uVar = u.B;
        uVar.f351122r = new j(this);
        uVar.f351123s = this;
        uVar.c(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.FaceActionUI", "onDestroy", null);
        u.B.b(true);
        u.B.f351123s = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRequestPermissionsResult(int r10, java.lang.String[] r11, int[] r12) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        N6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        q qVar = this.A;
        if (qVar != null) {
            qVar.f(this.f94644n);
            this.A.g();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        m2.j("MicroMsg.FaceActionUI", "onStop", null);
        super.onStop();
        q qVar = this.A;
        if (qVar != null) {
            qVar.f377050r = false;
        }
    }
}
