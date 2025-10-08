package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_more_live extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setColor(-855638017);
        paintInstancePaint3.setStrokeWidth(1.2f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.6f, 4.2f);
        pathInstancePath.cubicTo(3.6f, 3.868629f, 3.868629f, 3.6f, 4.2f, 3.6f);
        pathInstancePath.lineTo(9.799999f, 3.6f);
        pathInstancePath.cubicTo(10.131371f, 3.6f, 10.4f, 3.868629f, 10.4f, 4.2f);
        pathInstancePath.lineTo(10.4f, 9.799999f);
        pathInstancePath.cubicTo(10.4f, 10.131371f, 10.131371f, 10.4f, 9.799999f, 10.4f);
        pathInstancePath.lineTo(4.2f, 10.4f);
        pathInstancePath.cubicTo(3.868629f, 10.4f, 3.6f, 10.131371f, 3.6f, 9.799999f);
        pathInstancePath.lineTo(3.6f, 4.2f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint4.setColor(-855638017);
        paintInstancePaint4.setStrokeWidth(1.2f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.6f, 14.200001f);
        pathInstancePath2.cubicTo(3.6f, 13.868629f, 3.868629f, 13.6f, 4.2f, 13.6f);
        pathInstancePath2.lineTo(9.799999f, 13.6f);
        pathInstancePath2.cubicTo(10.131371f, 13.6f, 10.4f, 13.868629f, 10.4f, 14.200001f);
        pathInstancePath2.lineTo(10.4f, 19.800001f);
        pathInstancePath2.cubicTo(10.4f, 20.131372f, 10.131371f, 20.400002f, 9.799999f, 20.400002f);
        pathInstancePath2.lineTo(4.2f, 20.400002f);
        pathInstancePath2.cubicTo(3.868629f, 20.400002f, 3.6f, 20.131372f, 3.6f, 19.800001f);
        pathInstancePath2.lineTo(3.6f, 14.200001f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint5.setColor(-855638017);
        paintInstancePaint5.setStrokeWidth(1.2f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(13.6f, 4.2f);
        pathInstancePath3.cubicTo(13.6f, 3.868629f, 13.868629f, 3.6f, 14.200001f, 3.6f);
        pathInstancePath3.lineTo(19.800001f, 3.6f);
        pathInstancePath3.cubicTo(20.131372f, 3.6f, 20.400002f, 3.868629f, 20.400002f, 4.2f);
        pathInstancePath3.lineTo(20.400002f, 9.799999f);
        pathInstancePath3.cubicTo(20.400002f, 10.131371f, 20.131372f, 10.4f, 19.800001f, 10.4f);
        pathInstancePath3.lineTo(14.200001f, 10.4f);
        pathInstancePath3.cubicTo(13.868629f, 10.4f, 13.6f, 10.131371f, 13.6f, 9.799999f);
        pathInstancePath3.lineTo(13.6f, 4.2f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-855638017);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(13.25f, 16.982f);
        pathInstancePath4.cubicTo(13.25f, 14.6433f, 15.157f, 12.75f, 17.5063f, 12.75f);
        pathInstancePath4.cubicTo(19.8555f, 12.75f, 21.7625f, 14.6433f, 21.7625f, 16.982f);
        pathInstancePath4.cubicTo(21.7625f, 17.9519f, 21.4341f, 18.8459f, 20.8824f, 19.5595f);
        pathInstancePath4.lineTo(23.2546f, 21.9174f);
        pathInstancePath4.lineTo(22.4144f, 22.7526f);
        pathInstancePath4.lineTo(20.0344f, 20.387f);
        pathInstancePath4.cubicTo(19.3274f, 20.9067f, 18.4526f, 21.214f, 17.5063f, 21.214f);
        pathInstancePath4.cubicTo(15.157f, 21.214f, 13.25f, 19.3207f, 13.25f, 16.982f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(17.5062f, 13.9326f);
        pathInstancePath4.cubicTo(15.8096f, 13.9326f, 14.4368f, 15.2993f, 14.4368f, 16.982f);
        pathInstancePath4.cubicTo(14.4368f, 18.6647f, 15.8096f, 20.0314f, 17.5062f, 20.0314f);
        pathInstancePath4.cubicTo(19.2029f, 20.0314f, 20.5757f, 18.6647f, 20.5757f, 16.982f);
        pathInstancePath4.cubicTo(20.5757f, 15.2993f, 19.2029f, 13.9326f, 17.5062f, 13.9326f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
