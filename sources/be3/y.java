package be3;

import android.graphics.Rect;
import android.os.Looper;
import android.util.Size;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.youtu.YTBizPalmRegister;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes13.dex */
public final class y extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f14804d;

    /* renamed from: e, reason: collision with root package name */
    public final ae3.s f14805e;

    /* renamed from: f, reason: collision with root package name */
    public YTBizPalmRegister f14806f;

    /* renamed from: g, reason: collision with root package name */
    public CameraKitRecordViewLayout f14807g;

    /* renamed from: h, reason: collision with root package name */
    public Size f14808h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f14809i;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f14810m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f14811n;

    /* renamed from: o, reason: collision with root package name */
    public e4 f14812o;

    /* renamed from: p, reason: collision with root package name */
    public e4 f14813p;

    /* renamed from: q, reason: collision with root package name */
    public e4 f14814q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f14815r;

    /* renamed from: s, reason: collision with root package name */
    public float f14816s;

    /* renamed from: t, reason: collision with root package name */
    public float f14817t;

    /* renamed from: u, reason: collision with root package name */
    public double f14818u;

    /* renamed from: v, reason: collision with root package name */
    public double f14819v;

    /* renamed from: w, reason: collision with root package name */
    public long f14820w;

    /* renamed from: x, reason: collision with root package name */
    public long f14821x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f14804d = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c).plus(new w0("PalmPrintVideoRecord")));
        this.f14805e = new ae3.s();
        this.f14809i = new AtomicBoolean(false);
        this.f14810m = new AtomicBoolean(false);
        this.f14811n = new AtomicBoolean(true);
    }

    public static final void B3(y yVar) throws NoSuchAlgorithmException {
        YTBizPalmRegister yTBizPalmRegister = yVar.f14806f;
        if (yTBizPalmRegister == null) {
            m2.e("MicroMsg.PalmPrintCameraSettingUIC", "[onRegisterTipSuccess] error, ytRegister is null!", null);
            ae3.g.f2712a.i(yVar.getActivity(), 80012, "ERR_PALM_SDK_VERIFY", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        } else {
            m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[onRegisterTipSuccess]", null);
            yVar.f14810m.set(true);
            kotlinx.coroutines.l.d(yVar.f14804d, null, null, new m(yVar, yTBizPalmRegister, null), 3, null);
        }
    }

    public final void C3(int i16) {
        View decorView;
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[startPalmTimer] type: " + i16 + "  (1:focus\u30012\uff1aprocess\u30013\uff1arecord)", null);
        if (i16 != 1) {
            if (i16 == 2) {
                e4 e4Var = this.f14813p;
                if (e4Var == null) {
                    e4 e4Var2 = new e4(Looper.getMainLooper(), (d4) new u(this), false);
                    this.f14813p = e4Var2;
                    e4Var2.c(60000L, 60000L);
                    return;
                } else {
                    if (e4Var != null) {
                        e4Var.d();
                    }
                    e4 e4Var3 = this.f14813p;
                    if (e4Var3 != null) {
                        e4Var3.c(60000L, 60000L);
                        return;
                    }
                    return;
                }
            }
            if (i16 != 3) {
                m2.e("MicroMsg.PalmPrintCameraSettingUIC", "[startTimer]\uff1a unknown type", null);
                return;
            }
            e4 e4Var4 = this.f14814q;
            if (e4Var4 == null) {
                e4 e4Var5 = new e4(Looper.getMainLooper(), (d4) new w(this), false);
                this.f14814q = e4Var5;
                e4Var5.c(30000L, 30000L);
                return;
            } else {
                if (e4Var4 != null) {
                    e4Var4.d();
                }
                e4 e4Var6 = this.f14814q;
                if (e4Var6 != null) {
                    e4Var6.c(30000L, 30000L);
                    return;
                }
                return;
            }
        }
        pg pgVarA = qg.a(getContext());
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = pgVarA.f196354a;
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        int i17 = pgVarA.f196355b;
        f0Var2.f292775d = i17;
        if (f0Var.f292775d <= 0 || i17 <= 0) {
            Rect rect = new Rect();
            Window window = getActivity().getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                decorView.getWindowVisibleDisplayFrame(rect);
            }
            f0Var.f292775d = rect.right - rect.left;
            f0Var2.f292775d = rect.bottom - rect.top;
        }
        if (this.f14808h != null) {
            this.f14818u = f0Var.f292775d / r10.getWidth();
            this.f14819v = f0Var2.f292775d / r10.getHeight();
        }
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[startTimer] screenWidth\uff1a " + f0Var.f292775d + ", screenHeight \uff1a" + f0Var2.f292775d + " , xRatio: " + this.f14818u + " , yRatio : " + this.f14819v, null);
        e4 e4Var7 = this.f14812o;
        if (e4Var7 == null) {
            e4 e4Var8 = new e4(Looper.getMainLooper(), (d4) new s(this, f0Var, f0Var2), true);
            this.f14812o = e4Var8;
            e4Var8.c(500L, 2500L);
        } else {
            if (e4Var7 != null) {
                e4Var7.d();
            }
            e4 e4Var9 = this.f14812o;
            if (e4Var9 != null) {
                e4Var9.c(500L, 2500L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D3(int r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: be3.y.D3(int, java.lang.String, java.lang.String):void");
    }

    public final void E3() {
        e4 e4Var = this.f14813p;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.f14814q;
        if (e4Var2 != null) {
            e4Var2.d();
        }
        e4 e4Var3 = this.f14812o;
        if (e4Var3 != null) {
            e4Var3.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[onDestroy]", null);
        CameraKitRecordViewLayout cameraKitRecordViewLayout = this.f14807g;
        if (cameraKitRecordViewLayout != null) {
            cameraKitRecordViewLayout.d();
        }
        y0.e(this.f14804d, null, 1, null);
        E3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[onPause]", null);
        CameraKitRecordViewLayout cameraKitRecordViewLayout = this.f14807g;
        if (cameraKitRecordViewLayout != null) {
            cameraKitRecordViewLayout.e();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[onResume]", null);
        CameraKitRecordViewLayout cameraKitRecordViewLayout = this.f14807g;
        if (cameraKitRecordViewLayout != null) {
            cameraKitRecordViewLayout.h();
        }
    }
}
