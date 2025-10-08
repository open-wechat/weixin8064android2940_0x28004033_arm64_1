package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_eye extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 15.0f);
                pathInstancePath.cubicTo(50.423954f, 15.0f, 62.9172f, 23.543571f, 69.00072f, 36.001507f);
                pathInstancePath.cubicTo(62.915207f, 48.45779f, 50.422802f, 57.0f, 36.0f, 57.0f);
                pathInstancePath.cubicTo(21.577196f, 57.0f, 9.084794f, 48.45779f, 3.000719f, 36.001472f);
                pathInstancePath.cubicTo(9.082803f, 23.543571f, 21.576046f, 15.0f, 36.0f, 15.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 21.6f);
                pathInstancePath.cubicTo(25.721823f, 21.6f, 16.340965f, 26.970743f, 10.780168f, 35.613647f);
                pathInstancePath.lineTo(10.539f, 36.0f);
                pathInstancePath.lineTo(10.780209f, 36.38798f);
                pathInstancePath.cubicTo(16.173777f, 44.768288f, 25.157724f, 50.071552f, 35.068256f, 50.385265f);
                pathInstancePath.lineTo(36.0f, 50.4f);
                pathInstancePath.cubicTo(46.277203f, 50.4f, 55.65782f, 45.0302f, 61.22107f, 36.387615f);
                pathInstancePath.lineTo(61.461f, 36.0f);
                pathInstancePath.lineTo(61.221107f, 35.614056f);
                pathInstancePath.cubicTo(55.82773f, 27.23264f, 46.84316f, 21.928503f, 36.93182f, 21.614737f);
                pathInstancePath.lineTo(36.0f, 21.6f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 28.5f);
                pathInstancePath.cubicTo(40.142136f, 28.5f, 43.5f, 31.857864f, 43.5f, 36.0f);
                pathInstancePath.cubicTo(43.5f, 40.142136f, 40.142136f, 43.5f, 36.0f, 43.5f);
                pathInstancePath.cubicTo(31.857864f, 43.5f, 28.5f, 40.142136f, 28.5f, 36.0f);
                pathInstancePath.cubicTo(28.5f, 31.857864f, 31.857864f, 28.5f, 36.0f, 28.5f);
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
