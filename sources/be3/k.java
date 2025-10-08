package be3;

import android.content.Context;
import android.util.Size;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import java.security.NoSuchAlgorithmException;
import rd5.t0;

/* loaded from: classes13.dex */
public final class k implements ui3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f14756a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CameraKitRecordViewLayout f14757b;

    public k(y yVar, CameraKitRecordViewLayout cameraKitRecordViewLayout) {
        this.f14756a = yVar;
        this.f14757b = cameraKitRecordViewLayout;
    }

    @Override // ui3.u
    public void a(byte[] data) {
        kotlin.jvm.internal.o.g(data, "data");
        y yVar = this.f14756a;
        if (yVar.f14811n.get() || yVar.f14810m.get() || yVar.f14809i.get() || yVar.f14806f == null) {
            return;
        }
        ((t0) t0.f344539d).h(new q(yVar, data), "PalmPrintProcess");
    }

    @Override // ui3.u
    public void b(Size previewSize) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(previewSize, "previewSize");
        y yVar = this.f14756a;
        yVar.f14808h = previewSize;
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[onFirstFrameReady], previewSize:" + previewSize + ", MIN_PREVIEW_SIZE_HEIGHT:800", null);
        if (previewSize.getHeight() <= 0 || previewSize.getWidth() <= 0) {
            yVar.f14811n.set(true);
            CameraKitRecordViewLayout cameraKitRecordViewLayout = yVar.f14807g;
            if (cameraKitRecordViewLayout != null) {
                cameraKitRecordViewLayout.e();
            }
            ae3.g.f2712a.i(yVar.getActivity(), 80002, "ERR_PALM_INIT_CAMERA", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
            return;
        }
        if (previewSize.getHeight() >= 800) {
            yVar.f14811n.set(false);
            yVar.C3(1);
            return;
        }
        yVar.f14811n.set(true);
        CameraKitRecordViewLayout cameraKitRecordViewLayout2 = yVar.f14807g;
        if (cameraKitRecordViewLayout2 != null) {
            cameraKitRecordViewLayout2.e();
        }
        CameraKitRecordViewLayout cameraKitRecordViewLayout3 = this.f14757b;
        Context context = cameraKitRecordViewLayout3.getContext();
        String strR = is4.a.r(cameraKitRecordViewLayout3.getContext(), R.string.m4b);
        j jVar = new j(yVar);
        if (context == null) {
            m2.e("MicroMsg.PalmPrintHelper", "[showAlert] error, context is null! errMsg:" + strR, null);
            return;
        }
        r1 r1Var = new r1(context);
        r1Var.a(false);
        if (x8.K0(strR)) {
            strR = context.getString(R.string.f46362to);
        }
        r1Var.g(strR);
        r1Var.l(new ae3.f(jVar));
        r1Var.n(context.getString(R.string.f46425vi));
        r1Var.o();
    }
}
