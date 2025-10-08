package jd4;

import android.hardware.Camera;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import yc4.v;

/* loaded from: classes13.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Camera.Parameters parameters, int i16) {
        kotlin.jvm.internal.o.g(parameters, "parameters");
        c cVar = id4.c.f269441a;
        if (cVar == null) {
            return;
        }
        a aVar = new a(i16);
        parameters.flatten();
        String strValueOf = String.valueOf(parameters.getPreviewFrameRate());
        String[] strArr = aVar.f279364b;
        strArr[0] = strValueOf;
        int[] iArr = new int[2];
        parameters.getPreviewFpsRange(iArr);
        strArr[1] = "[" + iArr[0] + ',' + iArr[1] + ']';
        kotlin.jvm.internal.o.f(parameters.getFocusMode(), "getFocusMode(...)");
        aVar.f279363a = i16;
        Camera.Size previewSize = parameters.getPreviewSize();
        if (previewSize != null) {
            Size size = new Size(previewSize.width, previewSize.height);
            aVar.f279365c = size;
            c cVar2 = id4.c.f269441a;
            if (cVar2 != null) {
                HashMap map = cVar2.f279369b;
                kd4.b bVar = (kd4.b) map.get(cVar2.f279374g);
                if (bVar != null) {
                    bVar.b();
                }
                kd4.b bVar2 = (kd4.b) map.get("CameraPreviewSizeChanged_null*null");
                if (bVar2 != null) {
                    long j16 = bVar2.f288544h;
                    long j17 = cVar2.f279378k;
                    boolean z16 = x8.f182599a;
                    long jCurrentTimeMillis = j17 + (System.currentTimeMillis() - j16);
                    cVar2.f279378k = jCurrentTimeMillis;
                    cVar2.f279378k = jCurrentTimeMillis / 2;
                }
                m2.j("MicroMsg.VoIPCameraParamsReport", "onCameraPreviewSizeChanged " + size.getWidth() + " * " + size.getHeight() + " cost " + cVar2.f279378k, null);
                long j18 = v.aa().f269437q;
                StringBuilder sb6 = new StringBuilder("CameraPreviewSizeChanged_");
                sb6.append(size.getWidth());
                sb6.append('*');
                sb6.append(size.getHeight());
                String string = sb6.toString();
                kd4.b bVar3 = (kd4.b) map.get(string);
                if (bVar3 == null) {
                    bVar3 = new kd4.b();
                }
                boolean z17 = x8.f182599a;
                bVar3.d(System.currentTimeMillis() - j18);
                bVar3.f(string);
                bVar3.f288546j = "CameraPreviewSizeChanged";
                StringBuilder sb7 = new StringBuilder();
                sb7.append(size.getWidth());
                sb7.append('*');
                sb7.append(size.getHeight());
                bVar3.g(sb7.toString());
                map.put(string, bVar3);
                cVar2.f279374g = string;
            }
        }
        c cVar3 = id4.c.f269441a;
        if (cVar3 != null) {
            int i17 = aVar.f279363a;
            m2.j("MicroMsg.VoIPCameraParamsReport", "onCameraIdPreviewSelect id " + i17, null);
            HashMap map2 = cVar3.f279369b;
            kd4.b bVar4 = (kd4.b) map2.get(cVar3.f279373f);
            if (bVar4 != null) {
                bVar4.b();
            }
            long j19 = v.aa().f269437q;
            String str = "CameraIDChanged_" + i17;
            kd4.b bVar5 = (kd4.b) map2.get(str);
            if (bVar5 == null) {
                bVar5 = new kd4.b();
            }
            boolean z18 = x8.f182599a;
            bVar5.d(System.currentTimeMillis() - j19);
            bVar5.f(str);
            bVar5.f288546j = "CameraIDChanged";
            a aVar2 = cVar3.f279368a;
            bVar5.f288543g = String.valueOf(aVar2 != null ? Integer.valueOf(aVar2.f279363a) : null);
            map2.put(str, bVar5);
            cVar3.f279373f = str;
        }
        aVar.f279366d = 1;
        cVar.f279368a = aVar;
    }
}
