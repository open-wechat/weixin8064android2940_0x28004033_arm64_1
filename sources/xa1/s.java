package xa1;

import android.view.MotionEvent;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;

/* loaded from: classes6.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f421831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421832e;

    public s(HybridOpenMaterialView hybridOpenMaterialView, MotionEvent motionEvent) {
        this.f421832e = hybridOpenMaterialView;
        this.f421831d = motionEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        MotionEvent motionEvent = this.f421831d;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(1);
        HybridOpenMaterialView hybridOpenMaterialView = this.f421832e;
        hybridOpenMaterialView.dispatchTouchEvent(motionEventObtain);
        MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
        motionEventObtain2.setAction(0);
        hybridOpenMaterialView.dispatchTouchEvent(motionEventObtain2);
    }
}
