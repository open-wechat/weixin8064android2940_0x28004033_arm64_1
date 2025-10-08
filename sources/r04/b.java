package r04;

import com.tencent.mm.plugin.recordvideo.background.VideoMixer$MixConfig;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.sns.ui.i6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kk3.c0;
import kk3.w;
import rd5.t0;
import rg0.j1;
import wq4.te0;
import xh3.e;
import xh3.f;
import xh3.n;
import xh3.v;

/* loaded from: classes4.dex */
public class b implements f {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f341321a;

    /* renamed from: b, reason: collision with root package name */
    public te0 f341322b;

    /* renamed from: c, reason: collision with root package name */
    public VideoMixer$MixConfig f341323c;

    /* renamed from: d, reason: collision with root package name */
    public String f341324d;

    /* renamed from: e, reason: collision with root package name */
    public final a f341325e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f341326f = true;

    public b(MMActivity mMActivity, a aVar) {
        m2.j("MicroMsg.SnsFakeVLogHelper", "SnsFakeVLogHelper", null);
        this.f341321a = mMActivity;
        this.f341325e = aVar;
    }

    @Override // xh3.f
    public void a(String str, boolean z16, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        String str2;
        String str3;
        String str4;
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
        m2.j("MicroMsg.SnsFakeVLogHelper", "onFinish,success:%b taskId:%s", Boolean.valueOf(z16), str);
        if (str == null || !str.equals(this.f341324d)) {
            str2 = "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper";
        } else {
            this.f341326f = true;
            e.f423829a.c(7, this);
            c0 c0Var = c0.f290904a;
            if (captureDataManager$CaptureVideoNormalModel != null && captureDataManager$CaptureVideoNormalModel.f146446d.booleanValue() && j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, true)) {
                ((t0) t0.f344539d).h(new w(captureDataManager$CaptureVideoNormalModel), "mux_save_work");
            }
            i6 i6Var = (i6) this.f341325e;
            i6Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            i6Var.f158765k = captureDataManager$CaptureVideoNormalModel.f146447e;
            i6Var.f158763j = captureDataManager$CaptureVideoNormalModel.f146448f;
            MMActivity mMActivity = i6Var.f159994d;
            mMActivity.getIntent().putExtra("KSightThumbPath", i6Var.f158763j);
            mMActivity.getIntent().putExtra("KSightPath", i6Var.f158765k);
            i6Var.f158767l = w6.q(captureDataManager$CaptureVideoNormalModel.f146447e);
            r3 r3Var = i6Var.f158750J;
            if (r3Var == null || !r3Var.isShowing()) {
                str3 = "com.tencent.mm.plugin.sns.ui.NewSightWidget";
                str4 = "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper";
            } else {
                i6Var.f158750J.dismiss();
                str4 = "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper";
                str3 = "com.tencent.mm.plugin.sns.ui.NewSightWidget";
                i6Var.c(i6Var.f158752b0, i6Var.f158753c0, i6Var.f158754d0, i6Var.f158755e0, i6Var.f158756f0, i6Var.f158758g0, i6Var.f158760h0, i6Var.f158762i0, i6Var.f158764j0, i6Var.f158766k0, i6Var.f158768l0, i6Var.f158770m0, i6Var.f158772n0, i6Var.f158774o0);
            }
            SnsMethodCalculate.markEndTimeMs("onFinish", str3);
            str2 = str4;
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", str2);
    }

    @Override // xh3.f
    public void b(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        SnsMethodCalculate.markStartTimeMs("onInit", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
        m2.j("MicroMsg.SnsFakeVLogHelper", "onInit, taskId:%s", str);
        String str2 = n.f423880a.b(str).y0().f404102o;
        v.f423897a.b();
        this.f341324d = str;
        SnsMethodCalculate.markEndTimeMs("onInit", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
    }

    @Override // xh3.f
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onWait", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
        m2.j("MicroMsg.SnsFakeVLogHelper", "onWait, taskId:%s", str);
        SnsMethodCalculate.markEndTimeMs("onWait", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
    }

    @Override // xh3.f
    public void d(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onRun", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
        m2.j("MicroMsg.SnsFakeVLogHelper", "onRun, taskId:%s", str);
        SnsMethodCalculate.markEndTimeMs("onRun", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
    }
}
