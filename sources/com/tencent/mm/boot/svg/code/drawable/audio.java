package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class audio extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.5536f, 7.03784f);
        pathInstancePath.cubicTo(15.2439f, 7.03784f, 15.8036f, 6.4782f, 15.8036f, 5.78784f);
        pathInstancePath.cubicTo(15.8036f, 5.09749f, 15.2439f, 4.53784f, 14.5536f, 4.53784f);
        pathInstancePath.cubicTo(13.8632f, 4.53784f, 13.3036f, 5.09749f, 13.3036f, 5.78784f);
        pathInstancePath.cubicTo(13.3036f, 6.4782f, 13.8632f, 7.03784f, 14.5536f, 7.03784f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.5f, 8.95306f);
        pathInstancePath2.cubicTo(3.5f, 8.53885f, 3.83579f, 8.20306f, 4.25f, 8.20306f);
        pathInstancePath2.cubicTo(4.66421f, 8.20306f, 5.0f, 8.53885f, 5.0f, 8.95306f);
        pathInstancePath2.lineTo(5.0f, 13.4531f);
        pathInstancePath2.cubicTo(5.0f, 13.8673f, 4.66421f, 14.2031f, 4.25f, 14.2031f);
        pathInstancePath2.cubicTo(3.83579f, 14.2031f, 3.5f, 13.8673f, 3.5f, 13.4531f);
        pathInstancePath2.lineTo(3.5f, 8.95306f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(8.65179f, 10.2593f);
        pathInstancePath3.cubicTo(8.65179f, 9.84506f, 8.98758f, 9.50928f, 9.40179f, 9.50928f);
        pathInstancePath3.cubicTo(9.81601f, 9.50928f, 10.1518f, 9.84506f, 10.1518f, 10.2593f);
        pathInstancePath3.lineTo(10.1518f, 19.8844f);
        pathInstancePath3.cubicTo(10.1518f, 20.2986f, 9.81601f, 20.6344f, 9.40179f, 20.6344f);
        pathInstancePath3.cubicTo(8.98758f, 20.6344f, 8.65179f, 20.2986f, 8.65179f, 19.8844f);
        pathInstancePath3.lineTo(8.65179f, 10.2593f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(13.8036f, 8.95306f);
        pathInstancePath4.cubicTo(13.8036f, 8.53885f, 14.1394f, 8.20306f, 14.5536f, 8.20306f);
        pathInstancePath4.cubicTo(14.9678f, 8.20306f, 15.3036f, 8.53885f, 15.3036f, 8.95306f);
        pathInstancePath4.lineTo(15.3036f, 16.0995f);
        pathInstancePath4.cubicTo(15.3036f, 16.5137f, 14.9678f, 16.8495f, 14.5536f, 16.8495f);
        pathInstancePath4.cubicTo(14.1394f, 16.8495f, 13.8036f, 16.5137f, 13.8036f, 16.0995f);
        pathInstancePath4.lineTo(13.8036f, 8.95306f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(18.9554f, 10.2236f);
        pathInstancePath5.cubicTo(18.9554f, 9.80942f, 19.2912f, 9.47363f, 19.7054f, 9.47363f);
        pathInstancePath5.cubicTo(20.1196f, 9.47363f, 20.4554f, 9.80942f, 20.4554f, 10.2236f);
        pathInstancePath5.lineTo(20.4554f, 13.4531f);
        pathInstancePath5.cubicTo(20.4554f, 13.8673f, 20.1196f, 14.2031f, 19.7054f, 14.2031f);
        pathInstancePath5.cubicTo(19.2912f, 14.2031f, 18.9554f, 13.8673f, 18.9554f, 13.4531f);
        pathInstancePath5.lineTo(18.9554f, 10.2236f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
