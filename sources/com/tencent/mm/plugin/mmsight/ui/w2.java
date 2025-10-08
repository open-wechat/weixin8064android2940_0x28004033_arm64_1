package com.tencent.mm.plugin.mmsight.ui;

import android.app.ActivityManager;
import android.graphics.Point;
import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class w2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140644d;

    public w2(SightCaptureUI sightCaptureUI) {
        this.f140644d = sightCaptureUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string;
        int i16;
        SightCaptureUI sightCaptureUI = this.f140644d;
        int i17 = sightCaptureUI.f140428h;
        if (i17 == 1 || i17 == 2) {
            v63.n nVar = sightCaptureUI.f140431m;
            v63.g0 g0Var = nVar.f379408f;
            String str = "";
            if (nVar.f379410h == null) {
                string = "";
            } else {
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    Camera.Parameters parametersC = nVar.f379410h.c();
                    boolean z16 = s63.d.f352260a;
                    ArrayList arrayList = new ArrayList(parametersC.getSupportedPreviewSizes());
                    Collections.sort(arrayList, new s63.c(null));
                    Point pointF = s63.d.f(nVar.f379419t);
                    int i18 = 3;
                    stringBuffer.append(String.format("Screen size %d %d r:%.4f\n", Integer.valueOf(pointF.x), Integer.valueOf(pointF.y), Double.valueOf((pointF.x * 1.0d) / pointF.y)));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Camera.Size size = (Camera.Size) it.next();
                        if ((nVar.e() == size.width && nVar.d() == size.height) || (nVar.e() == size.height && nVar.d() == size.width)) {
                            Object[] objArr = new Object[i18];
                            objArr[0] = Integer.valueOf(size.width);
                            objArr[1] = Integer.valueOf(size.height);
                            objArr[2] = Double.valueOf((size.height * 1.0d) / size.width);
                            stringBuffer.append(String.format("%s*%s \u221a r:%.4f\n", objArr));
                            i16 = 3;
                        } else {
                            i16 = 3;
                            stringBuffer.append(String.format("%s*%s X r:%.4f\n", Integer.valueOf(size.width), Integer.valueOf(size.height), Double.valueOf((size.height * 1.0d) / size.width)));
                        }
                        i18 = i16;
                    }
                    if (nVar.f379422w != null) {
                        stringBuffer.append("\nSIGHTCROPMODE:  " + nVar.f379422w.x + " " + nVar.f379422w.y + " from " + g0Var.f379380c + " " + g0Var.f379379b);
                    } else {
                        stringBuffer.append("\nFinalPreviewSize: " + nVar.e() + " " + nVar.d());
                    }
                    stringBuffer.append("\ngetOrientation:" + nVar.c());
                    stringBuffer.append("\nrecorderOption: " + vn.v1.f384941i.f384806h);
                    string = stringBuffer.toString();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightCamera", "getDebugInfo error: %s", e16.getMessage());
                    string = null;
                }
            }
            if (x8.K0(string)) {
                return;
            }
            String str2 = string + "\n" + String.format("CPU: cur %s max:%s", vn.r.d(), vn.r.e());
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str2);
            sb6.append("\n");
            Object[] objArr2 = new Object[1];
            int i19 = v63.w.f379439d.f379369a;
            if (i19 == 1) {
                str = "RECORDER_TYPE_FFMPEG";
            } else if (i19 == 2) {
                str = "ENCODER_MEDIACODEC";
            }
            objArr2[0] = str;
            sb6.append(String.format("RecorderType %s", objArr2));
            x3.h(new v2(sightCaptureUI, sb6.toString() + "\n" + String.format("MemoryClass: %sMB, TotalMem: %sMB", Integer.valueOf(((ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass()), Integer.valueOf(s63.d.o(sightCaptureUI)))));
        }
    }
}
