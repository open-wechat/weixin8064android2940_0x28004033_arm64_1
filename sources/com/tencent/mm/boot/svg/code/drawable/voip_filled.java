package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voip_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                paintInstancePaint3.setColor(-16268960);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.0f, 7.28573f);
                pathInstancePath.cubicTo(3.0f, 6.81235f, 3.38376f, 6.42859f, 3.85714f, 6.42859f);
                pathInstancePath.lineTo(15.4286f, 6.42859f);
                pathInstancePath.cubicTo(15.902f, 6.42859f, 16.2857f, 6.81235f, 16.2857f, 7.28573f);
                pathInstancePath.lineTo(16.2857f, 16.7143f);
                pathInstancePath.cubicTo(16.2857f, 17.1877f, 15.902f, 17.5714f, 15.4286f, 17.5714f);
                pathInstancePath.lineTo(3.85714f, 17.5714f);
                pathInstancePath.cubicTo(3.38376f, 17.5714f, 3.0f, 17.1877f, 3.0f, 16.7143f);
                pathInstancePath.lineTo(3.0f, 7.28573f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.5734f, 8.12524f);
                pathInstancePath.cubicTo(20.1261f, 7.63389f, 21.0f, 8.02629f, 21.0f, 8.76588f);
                pathInstancePath.lineTo(21.0f, 15.2342f);
                pathInstancePath.cubicTo(21.0f, 15.9737f, 20.1261f, 16.3661f, 19.5734f, 15.8748f);
                pathInstancePath.lineTo(17.1429f, 13.7143f);
                pathInstancePath.lineTo(17.1429f, 10.2857f);
                pathInstancePath.lineTo(19.5734f, 8.12524f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.94087f, 8.94645f);
                pathInstancePath.lineTo(7.94623f, 8.94653f);
                pathInstancePath.cubicTo(8.15589f, 8.95353f, 8.3365f, 9.07461f, 8.41848f, 9.26873f);
                pathInstancePath.lineTo(8.84046f, 10.3908f);
                pathInstancePath.cubicTo(8.87684f, 10.4908f, 8.86396f, 10.5639f, 8.80914f, 10.6643f);
                pathInstancePath.lineTo(8.64855f, 10.9534f);
                pathInstancePath.lineTo(8.4598f, 11.304f);
                pathInstancePath.lineTo(8.34016f, 11.5333f);
                pathInstancePath.cubicTo(8.31734f, 11.5757f, 8.30483f, 11.6241f, 8.30483f, 11.6704f);
                pathInstancePath.cubicTo(8.30483f, 11.7169f, 8.31973f, 11.7674f, 8.34705f, 11.8119f);
                pathInstancePath.cubicTo(8.56859f, 12.188f, 8.80951f, 12.5101f, 9.07667f, 12.7773f);
                pathInstancePath.cubicTo(9.34098f, 13.0461f, 9.66097f, 13.2867f, 10.0427f, 13.5116f);
                pathInstancePath.cubicTo(10.0865f, 13.5385f, 10.1321f, 13.5522f, 10.1816f, 13.5522f);
                pathInstancePath.cubicTo(10.2307f, 13.5522f, 10.2742f, 13.5407f, 10.3207f, 13.5158f);
                pathInstancePath.lineTo(10.4725f, 13.4359f);
                pathInstancePath.lineTo(10.7486f, 13.2879f);
                pathInstancePath.lineTo(11.1903f, 13.0463f);
                pathInstancePath.cubicTo(11.288f, 12.993f, 11.3543f, 12.9809f, 11.4626f, 13.0172f);
                pathInstancePath.lineTo(12.589f, 13.441f);
                pathInstancePath.cubicTo(12.7749f, 13.5196f, 12.8959f, 13.6973f, 12.9096f, 13.9029f);
                pathInstancePath.cubicTo(12.9111f, 13.9203f, 12.9111f, 13.9378f, 12.9098f, 13.9554f);
                pathInstancePath.cubicTo(12.9072f, 13.9926f, 12.8994f, 14.0287f, 12.888f, 14.0654f);
                pathInstancePath.lineTo(12.8706f, 14.1154f);
                pathInstancePath.cubicTo(12.6651f, 14.675f, 12.1369f, 15.0536f, 11.5349f, 15.0536f);
                pathInstancePath.cubicTo(11.3969f, 15.0536f, 11.2517f, 15.0294f, 11.1669f, 15.0049f);
                pathInstancePath.cubicTo(10.1139f, 14.7642f, 9.15561f, 14.228f, 8.39235f, 13.4646f);
                pathInstancePath.cubicTo(7.6291f, 12.7013f, 7.09292f, 11.7429f, 6.84981f, 10.6767f);
                pathInstancePath.lineTo(6.82879f, 10.5733f);
                pathInstancePath.cubicTo(6.81281f, 10.4865f, 6.80357f, 10.4042f, 6.80357f, 10.3218f);
                pathInstancePath.cubicTo(6.80357f, 9.71977f, 7.18215f, 9.19161f, 7.74628f, 8.98444f);
                pathInstancePath.lineTo(7.8014f, 8.96739f);
                pathInstancePath.cubicTo(7.8331f, 8.95876f, 7.86443f, 8.95234f, 7.89573f, 8.94897f);
                pathInstancePath.cubicTo(7.91098f, 8.94733f, 7.92601f, 8.94645f, 7.94087f, 8.94645f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
