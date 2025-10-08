package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_mini_program3 extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
                Paint paintInstancePaint = c.instancePaint(looper);
                paintInstancePaint.setFlags(385);
                paintInstancePaint.setStyle(Paint.Style.FILL);
                Paint paintInstancePaint2 = c.instancePaint(looper);
                paintInstancePaint2.setFlags(385);
                paintInstancePaint2.setStyle(Paint.Style.STROKE);
                paintInstancePaint.setColor(-16777216);
                paintInstancePaint2.setStrokeWidth(1.0f);
                paintInstancePaint2.setStrokeCap(Paint.Cap.BUTT);
                paintInstancePaint2.setStrokeJoin(Paint.Join.MITER);
                paintInstancePaint2.setStrokeMiter(4.0f);
                paintInstancePaint2.setPathEffect(null);
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.0f, 1.6666666f);
                pathInstancePath.cubicTo(14.602373f, 1.6666666f, 18.333334f, 5.397627f, 18.333334f, 10.0f);
                pathInstancePath.cubicTo(18.333334f, 14.602373f, 14.602373f, 18.333334f, 10.0f, 18.333334f);
                pathInstancePath.cubicTo(5.397627f, 18.333334f, 1.6666666f, 14.602373f, 1.6666666f, 10.0f);
                pathInstancePath.cubicTo(1.6666666f, 5.397627f, 5.397627f, 1.6666666f, 10.0f, 1.6666666f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0f, 2.6666667f);
                pathInstancePath.cubicTo(5.9499116f, 2.6666667f, 2.6666667f, 5.9499116f, 2.6666667f, 10.0f);
                pathInstancePath.cubicTo(2.6666667f, 14.050088f, 5.9499116f, 17.333334f, 10.0f, 17.333334f);
                pathInstancePath.cubicTo(14.050088f, 17.333334f, 17.333334f, 14.050088f, 17.333334f, 10.0f);
                pathInstancePath.cubicTo(17.333334f, 5.9499116f, 14.050088f, 2.6666667f, 10.0f, 2.6666667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.126263f, 5.75f);
                pathInstancePath.cubicTo(13.564126f, 5.75f, 14.734848f, 6.799613f, 14.734848f, 8.106061f);
                pathInstancePath.cubicTo(14.734848f, 9.263095f, 13.84426f, 10.22278f, 12.620338f, 10.4356365f);
                pathInstancePath.lineTo(12.505051f, 10.436869f);
                pathInstancePath.cubicTo(12.168754f, 10.436869f, 11.973833f, 10.200912f, 12.100172f, 9.916668f);
                pathInstancePath.cubicTo(12.189519f, 9.708193f, 12.392883f, 9.543937f, 12.637012f, 9.4897f);
                pathInstancePath.cubicTo(13.346996f, 9.318325f, 13.835858f, 8.760609f, 13.835858f, 8.106061f);
                pathInstancePath.cubicTo(13.835858f, 7.3179913f, 13.088517f, 6.6742425f, 12.151515f, 6.6742425f);
                pathInstancePath.cubicTo(11.214512f, 6.6742425f, 10.467172f, 7.3179913f, 10.467172f, 8.106061f);
                pathInstancePath.lineTo(10.467172f, 11.893939f);
                pathInstancePath.cubicTo(10.467172f, 13.200387f, 9.296449f, 14.25f, 7.8585854f, 14.25f);
                pathInstancePath.cubicTo(6.420722f, 14.25f, 5.2499995f, 13.200387f, 5.2499995f, 11.893939f);
                pathInstancePath.cubicTo(5.2499995f, 10.749266f, 6.155429f, 9.773588f, 7.3787875f, 9.588384f);
                pathInstancePath.lineTo(7.479798f, 9.588384f);
                pathInstancePath.cubicTo(7.7383895f, 9.588384f, 7.9166665f, 9.738512f, 7.9166665f, 9.949495f);
                pathInstancePath.cubicTo(7.9167733f, 9.986204f, 7.916086f, 10.004064f, 7.912376f, 10.026326f);
                pathInstancePath.cubicTo(7.9076443f, 10.054716f, 7.89836f, 10.081537f, 7.884676f, 10.108584f);
                pathInstancePath.cubicTo(7.799879f, 10.306444f, 7.5798993f, 10.477539f, 7.347836f, 10.535552f);
                pathInstancePath.cubicTo(6.641683f, 10.706003f, 6.1489897f, 11.26115f, 6.1489897f, 11.893939f);
                pathInstancePath.cubicTo(6.1489897f, 12.682009f, 6.8963304f, 13.325758f, 7.833333f, 13.325758f);
                pathInstancePath.cubicTo(8.770336f, 13.325758f, 9.517676f, 12.682009f, 9.517676f, 11.893939f);
                pathInstancePath.lineTo(9.517676f, 8.106061f);
                pathInstancePath.cubicTo(9.517676f, 6.799613f, 10.688399f, 5.75f, 12.126263f, 5.75f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(0.0f, 0.0f);
                pathInstancePath2.lineTo(20.0f, 0.0f);
                pathInstancePath2.lineTo(20.0f, 20.0f);
                pathInstancePath2.lineTo(0.0f, 20.0f);
                pathInstancePath2.lineTo(0.0f, 0.0f);
                pathInstancePath2.close();
                c.done(looper);
            }
        }
        return i17;
    }
}
