package com.tencent.mm.plugin.facedetect.ui;

import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.model.FaceDetectReporter;
import com.tencent.mm.plugin.facedetect.model.b0;
import com.tencent.mm.plugin.facedetect.model.n0;
import com.tencent.mm.plugin.facedetect.model.y;
import com.tencent.mm.plugin.facedetect.service.FaceDetectProcessService;
import com.tencent.mm.plugin.facedetect.views.FaceDetectCameraView;
import com.tencent.mm.plugin.facedetect.views.FaceDetectView;
import com.tencent.mm.plugin.facedetect.views.FaceScanRect;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gu4.f0;
import java.util.ArrayList;
import java.util.Collections;
import kz1.b;
import kz1.c;
import kz1.e;
import lz1.h;
import lz1.i;
import lz1.l;
import nz1.a0;
import nz1.p;
import nz1.q;
import nz1.r;
import nz1.w;
import ot4.d;
import oz1.s;
import pz1.m;
import pz1.x;
import pz1.z;
import tw4.a;
import vn.d1;

@a(3)
/* loaded from: classes13.dex */
public class FaceDetectUI extends MMActivity implements x, e {
    public static final /* synthetic */ int A = 0;

    /* renamed from: q */
    public RelativeLayout f94543q;

    /* renamed from: z */
    public String f94552z;

    /* renamed from: e */
    public PowerManager.WakeLock f94534e = null;

    /* renamed from: f */
    public String f94535f = null;

    /* renamed from: g */
    public int f94536g = -1;

    /* renamed from: h */
    public b0 f94537h = null;

    /* renamed from: i */
    public a0 f94538i = null;

    /* renamed from: m */
    public boolean f94539m = false;

    /* renamed from: n */
    public boolean f94540n = false;

    /* renamed from: o */
    public boolean f94541o = false;

    /* renamed from: p */
    public View f94542p = null;

    /* renamed from: r */
    public FaceDetectView f94544r = null;

    /* renamed from: s */
    public FaceScanRect f94545s = null;

    /* renamed from: t */
    public TextView f94546t = null;

    /* renamed from: u */
    public FaceDetectProcessService f94547u = null;

    /* renamed from: v */
    public ServiceConnection f94548v = null;

    /* renamed from: w */
    public boolean f94549w = false;

    /* renamed from: x */
    public boolean f94550x = false;

    /* renamed from: y */
    public z f94551y = null;

    public void K6(int i16, int i17, String str, Bundle bundle) {
        m2.j("MicroMsg.FaceDetectUI", "finishWithResult errType: %d, errCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 0 && i17 != 0 && s.e().h() && s.e().f323253h) {
            s.e().d();
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("key_parcelable_reporter", FaceDetectReporter.a());
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        Bundle bundle3 = new Bundle();
        bundle3.putInt("err_type", i16);
        bundle3.putInt("err_code", i17);
        bundle3.putString("err_msg", str);
        bundle3.putAll(bundle2);
        Intent intent = new Intent();
        intent.putExtras(bundle3);
        setResult(-1, intent);
        finish();
    }

    public final void L6(int i16, int i17, String str, String str2) {
        m2.j("MicroMsg.FaceDetectUI", "onProcessingError errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        Bundle bundle = new Bundle();
        bundle.putString("show_err_msg", str2);
        O6();
        K6(i16, i17, str, bundle);
    }

    public void M6(int i16, String str) {
        m2.j("MicroMsg.FaceDetectUI", "hy: face detect result: %d", Integer.valueOf(i16));
        if (i16 > 0 && i16 < 10) {
            if (i16 == 3) {
                L6(4, 90017, "face detect time out", str);
                return;
            }
            if (i16 == 6 || i16 == 5) {
                L6(4, 90023, "face track failed or not stable", str);
                return;
            } else if (i16 == 7) {
                L6(4, 90009, "audio permission not granted", a3.f181960a.getString(R.string.hhn));
                return;
            } else {
                L6(4, 90018, "system error", str);
                return;
            }
        }
        b0 b0Var = this.f94537h;
        if (b0Var.f94458a >= b0Var.f94460c - 1) {
            m2.j("MicroMsg.FaceDetectUI", "hy: collect data ok", null);
            this.f94544r.f(true, null);
            Bitmap previewBm = this.f94544r.getPreviewBm();
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(previewBm == null);
            m2.j("MicroMsg.FaceDetectUI", "bitmap == null: %b", objArr);
            d.b(new w(this, previewBm, new nz1.x(this)), "save_face_bitmap");
            return;
        }
        com.tencent.mm.plugin.facedetect.model.z zVar = y.INSTANCE.f94508d.f94510i;
        if (zVar.f94509a == null) {
            m2.e("MicroMsg.FaceDetectNativeManager", "hy: move to next motion no instance", null);
        } else {
            m2.j("MicroMsg.FaceDetectNativeManager", "hy: start move next motion", null);
            zVar.f94509a.engineNextMotion();
        }
        b0Var.f94458a++;
        int i17 = b0Var.a().f94449a;
        m2.j("MicroMsg.FaceDetectUI", "hy: detect ok. start next: %d", Integer.valueOf(i17));
        if (this.f94537h.a().f94456h) {
            this.f94545s.a(new nz1.y(this));
        } else {
            m2.j("MicroMsg.FaceDetectUI", "hy: detect ok. start next: %d", Integer.valueOf(i17));
            N6();
        }
    }

    public final void N6() {
        i lVar;
        if (this.f94540n) {
            m2.j("MicroMsg.FaceDetectUI", "hy: start capture face", null);
            FaceDetectView faceDetectView = this.f94544r;
            Rect rect = new Rect(this.f94545s.getLeft(), this.f94545s.getTop(), this.f94545s.getRight(), this.f94545s.getBottom());
            com.tencent.mm.plugin.facedetect.model.a0 a0VarA = this.f94537h.a();
            faceDetectView.getClass();
            if (a0VarA.f94449a == 100) {
                return;
            }
            i iVar = faceDetectView.f94589m;
            if (iVar != null) {
                iVar.h();
            }
            faceDetectView.f94591o = false;
            faceDetectView.f94592p = false;
            boolean z16 = x8.f182599a;
            faceDetectView.f94595s = SystemClock.elapsedRealtime();
            faceDetectView.f94593q = a0VarA.f94453e;
            m2.j("MicroMsg.FaceDetectView", "carson logic", null);
            m2.j("MicroMsg.FaceDetectView", "item.hintStr" + a0VarA.f94452d, null);
            faceDetectView.f94594r = a0VarA.f94454f;
            if (a0VarA.f94449a == 4) {
                m2.j("MicroMsg.IFaceMotion.Factory", "hy: is read number", null);
                lVar = new lz1.w(a0VarA.f94455g);
            } else {
                m2.j("MicroMsg.IFaceMotion.Factory", "hy: is normal", null);
                lVar = new l(a0VarA.f94452d, a0VarA.f94451c);
            }
            faceDetectView.f94589m = lVar;
            ViewGroup viewGroup = faceDetectView.f94586g;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            ViewGroup viewGroup2 = faceDetectView.f94587h;
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            faceDetectView.f94589m.e(faceDetectView.getContext(), faceDetectView.f94586g, faceDetectView.f94587h);
            faceDetectView.f94589m.b(faceDetectView.f94590n);
            FaceDetectCameraView faceDetectCameraView = faceDetectView.f94583d;
            if (faceDetectCameraView != null) {
                long j16 = a0VarA.f94450b;
                synchronized (faceDetectCameraView) {
                    m2.j("MicroMsg.FaceDetectCameraView", "hy: request clear queue", null);
                    y.f94506f.removeCallbacksAndMessages(null);
                    faceDetectCameraView.f94572v = rect;
                    faceDetectCameraView.H();
                    ((m) faceDetectCameraView.f94576z).c(j16);
                }
            }
        }
    }

    public final void O6() {
        d1 d1Var;
        this.f94540n = false;
        this.f94544r.f(false, null);
        m2.j("MicroMsg.FaceDetectUI", "hy: stopped scan", null);
        this.f94539m = false;
        m mVar = (m) this.f94544r.f94583d.f94576z;
        synchronized (mVar.f331903d.f94571u) {
            n0 n0Var = mVar.f331900a;
            if (n0Var != null && n0Var.f94482c && (d1Var = n0Var.f94481b) != null) {
                d1Var.l();
                n0Var.f94482c = false;
                com.tencent.mm.plugin.facedetect.model.s.f94498d.c();
            }
        }
        m2.j("MicroMsg.FaceDetectUI", "hy: stopped preview", null);
    }

    public final void P6() {
        m2.j("MicroMsg.FaceDetectUI", "unbindService, mBound: %b", Boolean.valueOf(this.f94549w));
        if (this.f94549w) {
            m2.j("MicroMsg.FaceDetectUI", "unbindService", null);
            f0.g(this.f94548v, "tools", true, oq4.l.e("tools"));
            this.f94549w = false;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.j("MicroMsg.FaceDetectUI", "finish", null);
        m2.j("MicroMsg.FaceDetectUI", "FaceDetectUI release", null);
        m2.j("MicroMsg.FaceDetectUI", "releaseFaceDetect", null);
        if (!this.f94541o) {
            this.f94551y = null;
            this.f94541o = true;
            if (this.f94538i.f315552a) {
                O6();
                m mVar = (m) this.f94544r.f94583d.f94576z;
                FaceDetectCameraView faceDetectCameraView = mVar.f331903d;
                if (!faceDetectCameraView.f94566p) {
                    faceDetectCameraView.f94566p = true;
                    d.b(new pz1.i(mVar), "FaceDetectCameraView_Camera");
                }
            }
            PowerManager.WakeLock wakeLock = this.f94534e;
            if (wakeLock != null && wakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = this.f94534e;
                ie0.a.c(wakeLock2, "com/tencent/mm/plugin/facedetect/ui/FaceDetectUI", "releaseWakeLock", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLock2.release();
                ie0.a.f(wakeLock2, "com/tencent/mm/plugin/facedetect/ui/FaceDetectUI", "releaseWakeLock", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                this.f94534e = null;
            }
            d.b(new p(this), "Face_active_gc");
        }
        P6();
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aai;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.FaceDetectUI", "onBackPressed and cancel", null);
        m2.j("MicroMsg.FaceDetectUI", "onUserCancel", null);
        h currentMotionCancelInfo = this.f94544r.getCurrentMotionCancelInfo();
        K6(1, currentMotionCancelInfo.f301490a, currentMotionCancelInfo.f301491b, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(2097280);
        this.f94535f = getIntent().getStringExtra("k_user_name");
        this.f94536g = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
        this.f94552z = getIntent().getStringExtra("business_tips");
        FaceDetectReporter faceDetectReporter = (FaceDetectReporter) getIntent().getBundleExtra("key_reporter_bundle").getParcelable("key_parcelable_reporter");
        if (faceDetectReporter != null) {
            FaceDetectReporter.a().g(faceDetectReporter);
        }
        int i16 = this.f94536g;
        Bundle extras = getIntent().getExtras();
        m2.j("MicroMsg.FaceDetectControllerFactory", "getController serverScene: %d", Integer.valueOf(i16));
        switch (i16) {
            case 0:
            case 1:
            case 3:
            case 4:
                new b(this, this, i16, 0, extras);
                break;
            case 2:
            case 5:
                new c(this, this, i16, 0, extras);
                break;
            case 6:
                new kz1.d(this, this, i16, 0, extras);
                break;
        }
        getWindow().setFlags(1024, 1024);
        ((Button) findViewById(R.id.i05)).setOnClickListener(new q(this));
        View viewFindViewById = findViewById(R.id.dn3);
        this.f94542p = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/ui/FaceDetectUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/facedetect/ui/FaceDetectUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f94543q = (RelativeLayout) findViewById(R.id.dnz);
        this.f94545s = (FaceScanRect) findViewById(R.id.dnj);
        this.f94544r = (FaceDetectView) findViewById(R.id.dni);
        this.f94546t = (TextView) findViewById(R.id.dhc);
        this.f94544r.setCallback(this);
        this.f94544r.setBusinessTip(this.f94552z);
        FaceDetectView faceDetectView = this.f94544r;
        RelativeLayout relativeLayout = this.f94543q;
        ViewGroup centerHintHolder = this.f94545s.getCenterHintHolder();
        faceDetectView.f94586g = relativeLayout;
        faceDetectView.f94587h = centerHintHolder;
        this.f94544r.setErrTextView(this.f94546t);
        this.f94544r.d(true, this.f94535f);
        this.f94545s.setOnRefreshRectListener(new r(this));
        this.f94545s.setVisibility(4);
        this.f94538i = new a0(this, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.FaceDetectUI", "hy: current %d instance not destroyed", Integer.valueOf(hashCode()));
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m2.j("MicroMsg.FaceDetectUI", "onStart", null);
        if (this.f94534e == null) {
            this.f94534e = ((PowerManager) getSystemService("power")).newWakeLock(10, "Scan Lock");
        }
        if (!this.f94534e.isHeld()) {
            m2.j("MicroMsg.FaceDetectUI", "acquire wakeLock", null);
            PowerManager.WakeLock wakeLock = this.f94534e;
            ie0.a.c(wakeLock, "com/tencent/mm/plugin/facedetect/ui/FaceDetectUI", "acquireWakeLock", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLock.acquire();
            ie0.a.f(wakeLock, "com/tencent/mm/plugin/facedetect/ui/FaceDetectUI", "acquireWakeLock", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        }
        Intent intent = new Intent(this, (Class<?>) FaceDetectProcessService.class);
        intent.putExtra("key_face_service_connection_from", 2);
        this.f94548v = new nz1.s(this);
        m2.j("MicroMsg.FaceDetectUI", "bindService", null);
        f0.a(intent, this.f94548v, 1, "tools", true, oq4.l.e("tools"));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m2.j("MicroMsg.FaceDetectUI", "hy: onStop, finish", null);
        P6();
        if (this.f94550x) {
            finish();
        } else {
            K6(1, 90006, "cancel with on stop", null);
        }
    }
}
