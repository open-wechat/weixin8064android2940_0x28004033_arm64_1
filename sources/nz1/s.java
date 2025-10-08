package nz1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Process;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.service.FaceDetectProcessService;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.plugin.facedetect.views.FaceDetectView;
import com.tencent.mm.plugin.facedetect.views.FaceScanRect;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class s implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectUI f315572d;

    public s(FaceDetectUI faceDetectUI) {
        this.f315572d = faceDetectUI;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m2.j("MicroMsg.FaceDetectUI", "service connected %s", componentName);
        FaceDetectUI faceDetectUI = this.f315572d;
        faceDetectUI.f94549w = true;
        FaceDetectProcessService faceDetectProcessService = ((mz1.e) iBinder).f307821d;
        faceDetectUI.f94547u = faceDetectProcessService;
        com.tencent.mm.plugin.facedetect.model.y yVar = com.tencent.mm.plugin.facedetect.model.y.INSTANCE;
        m2.j("MicroMsg.FaceDetectManager", "bindService process name: %s, hashCode: %d", x8.V(a3.f181960a, Process.myPid()), Integer.valueOf(yVar.hashCode()));
        yVar.f94508d = faceDetectProcessService;
        m2.j("MicroMsg.FaceDetectUI", "FaceDetectUI service hashCode: %d", Integer.valueOf(this.f315572d.f94547u.hashCode()));
        FaceDetectUI faceDetectUI2 = this.f315572d;
        faceDetectUI2.getClass();
        m2.j("MicroMsg.FaceDetectUI", "start", null);
        m2.j("MicroMsg.FaceDetectUI", "startFaceDetect ", null);
        WindowManager.LayoutParams attributes = faceDetectUI2.getWindow().getAttributes();
        if (attributes.screenBrightness < 0.9f) {
            attributes.screenBrightness = 0.9f;
            faceDetectUI2.getWindow().setAttributes(attributes);
        }
        FaceScanRect faceScanRect = faceDetectUI2.f94545s;
        faceScanRect.f94632y = pz1.v.INIT;
        pz1.v vVar = pz1.v.OPENED;
        View view = faceScanRect.f94631x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/views/FaceScanRect", "startScanLine", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/facedetect/views/FaceScanRect", "startScanLine", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        faceScanRect.f94614d.setBackgroundResource(R.drawable.c2a);
        faceScanRect.f94631x.startAnimation(faceScanRect.f94628u);
        for (ImageView imageView : faceScanRect.f94623p) {
            imageView.clearAnimation();
            imageView.setBackgroundColor(faceScanRect.getResources().getColor(R.color.aaw));
        }
        faceScanRect.f94632y = vVar;
        faceDetectUI2.f94544r.f94584e.f94577d = false;
        faceDetectUI2.f94545s.setVisibility(0);
        faceDetectUI2.f94545s.getTop();
        faceDetectUI2.f94545s.getRight();
        faceDetectUI2.f94545s.getLeft();
        faceDetectUI2.f94545s.getBottom();
        faceDetectUI2.f94539m = true;
        faceDetectUI2.f94540n = false;
        a0 a0Var = faceDetectUI2.f94538i;
        synchronized (a0Var) {
            a0Var.f315552a = false;
        }
        if (faceDetectUI2.f94539m) {
            faceDetectUI2.f94551y = new t(faceDetectUI2);
            m2.j("MicroMsg.FaceDetectUI", "hy: start preview", null);
            pz1.z zVar = faceDetectUI2.f94551y;
            FaceDetectView faceDetectView = faceDetectUI2.f94544r;
            faceDetectView.f94583d.I(new pz1.r(faceDetectView, zVar));
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        m2.j("MicroMsg.FaceDetectUI", "service disconnected %s", componentName.toString());
        this.f315572d.f94549w = false;
    }
}
