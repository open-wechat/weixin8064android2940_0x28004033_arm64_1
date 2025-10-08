package ne;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.skyline.jni.ISkylineExperiment;
import com.tencent.skyline.jni.SkylineJNI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f310562d;

    public f0(e0 e0Var) {
        this.f310562d = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0.f310592b = true;
        e0 e0Var = this.f310562d;
        e0Var.getClass();
        SkylineJNI.enableNewImage();
        if (e0Var.f310544c) {
            SkylineJNI.enableNewSVGImage();
        } else {
            SkylineJNI.disableNewSVGImage();
        }
        SkylineJNI.setDiskCacheDirPath(w6.i("wcf://WxaSkylineCache/", true));
        SkylineJNI.setCronetClient(new ke.e());
        SkylineJNI.setEnableReport(e0Var.f310547f);
        SkylineJNI.setReporter(new ke.i1());
        ISkylineExperiment iSkylineExperiment = e0Var.f310551j;
        if (iSkylineExperiment != null) {
            SkylineJNI.setSkylineExperiment(iSkylineExperiment);
        }
        m2.j("Luggage.SkylineBoot", "notifyDone", null);
        ArrayList arrayList = new ArrayList();
        synchronized (j0.f310593c) {
            ArrayList arrayList2 = j0.f310594d;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Runnable runnable = (Runnable) it.next();
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
