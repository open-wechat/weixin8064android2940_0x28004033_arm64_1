package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mike_exclamation_heavy extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(19.0f, 20.4854f);
        pathInstancePath.cubicTo(19.414f, 20.4854f, 19.7498f, 20.8204f, 19.75f, 21.2344f);
        pathInstancePath.cubicTo(19.7499f, 21.6484f, 19.4141f, 21.9844f, 19.0f, 21.9844f);
        pathInstancePath.cubicTo(18.586f, 21.9843f, 18.2501f, 21.6484f, 18.25f, 21.2344f);
        pathInstancePath.cubicTo(18.2502f, 20.8205f, 18.5861f, 20.4854f, 19.0f, 20.4854f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(19.0f, 16.0703f);
        pathInstancePath2.cubicTo(19.4303f, 16.0703f, 19.7707f, 16.435f, 19.7402f, 16.8643f);
        pathInstancePath2.lineTo(19.5459f, 19.5938f);
        pathInstancePath2.cubicTo(19.5254f, 19.8802f, 19.2872f, 20.1025f, 19.0f, 20.1025f);
        pathInstancePath2.cubicTo(18.7128f, 20.1025f, 18.4746f, 19.8802f, 18.4541f, 19.5938f);
        pathInstancePath2.lineTo(18.2607f, 16.8643f);
        pathInstancePath2.cubicTo(18.2303f, 16.4351f, 18.5698f, 16.0704f, 19.0f, 16.0703f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(19.0f, 14.0f);
        pathInstancePath3.cubicTo(21.7614f, 14.0f, 24.0f, 16.2386f, 24.0f, 19.0f);
        pathInstancePath3.cubicTo(24.0f, 21.7614f, 21.7614f, 24.0f, 19.0f, 24.0f);
        pathInstancePath3.cubicTo(16.2386f, 24.0f, 14.0f, 21.7614f, 14.0f, 19.0f);
        pathInstancePath3.cubicTo(14.0f, 16.2386f, 16.2386f, 14.0f, 19.0f, 14.0f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(19.0f, 15.5f);
        pathInstancePath3.cubicTo(17.067f, 15.5f, 15.5f, 17.067f, 15.5f, 19.0f);
        pathInstancePath3.cubicTo(15.5f, 20.933f, 17.067f, 22.5f, 19.0f, 22.5f);
        pathInstancePath3.cubicTo(20.933f, 22.5f, 22.5f, 20.933f, 22.5f, 19.0f);
        pathInstancePath3.cubicTo(22.5f, 17.067f, 20.933f, 15.5f, 19.0f, 15.5f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(6.0f, 12.5f);
        pathInstancePath4.cubicTo(6.0f, 15.8137f, 8.68629f, 18.5f, 12.0f, 18.5f);
        pathInstancePath4.cubicTo(12.0907f, 18.5f, 12.1808f, 18.4971f, 12.2705f, 18.4932f);
        pathInstancePath4.cubicTo(12.2581f, 18.6605f, 12.25f, 18.8295f, 12.25f, 19.0f);
        pathInstancePath4.cubicTo(12.25f, 20.1143f, 12.5219f, 21.1645f, 13.0f, 22.0908f);
        pathInstancePath4.lineTo(13.0f, 23.0f);
        pathInstancePath4.lineTo(11.0f, 23.0f);
        pathInstancePath4.lineTo(11.0f, 20.4355f);
        pathInstancePath4.cubicTo(7.05384f, 19.9433f, 4.0f, 16.5795f, 4.0f, 12.5f);
        pathInstancePath4.lineTo(4.0f, 11.0f);
        pathInstancePath4.lineTo(6.0f, 11.0f);
        pathInstancePath4.lineTo(6.0f, 12.5f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(12.0f, 2.0f);
        pathInstancePath5.cubicTo(14.4853f, 2.0f, 16.5f, 4.01472f, 16.5f, 6.5f);
        pathInstancePath5.lineTo(16.5f, 12.5f);
        pathInstancePath5.lineTo(16.4941f, 12.7314f);
        pathInstancePath5.cubicTo(14.6288f, 13.4781f, 13.1738f, 15.0327f, 12.5635f, 16.9629f);
        pathInstancePath5.cubicTo(12.3788f, 16.986f, 12.1909f, 17.0f, 12.0f, 17.0f);
        pathInstancePath5.cubicTo(9.59234f, 17.0f, 7.62632f, 15.1092f, 7.50586f, 12.7314f);
        pathInstancePath5.lineTo(7.5f, 12.5f);
        pathInstancePath5.lineTo(7.5f, 6.5f);
        pathInstancePath5.cubicTo(7.5f, 4.01472f, 9.51472f, 2.0f, 12.0f, 2.0f);
        pathInstancePath5.close();
        pathInstancePath5.moveTo(12.0f, 4.0f);
        pathInstancePath5.cubicTo(10.6193f, 4.0f, 9.5f, 5.11929f, 9.5f, 6.5f);
        pathInstancePath5.lineTo(9.5f, 12.5f);
        pathInstancePath5.cubicTo(9.5f, 13.8807f, 10.6193f, 15.0f, 12.0f, 15.0f);
        pathInstancePath5.cubicTo(13.3807f, 15.0f, 14.5f, 13.8807f, 14.5f, 12.5f);
        pathInstancePath5.lineTo(14.5f, 6.5f);
        pathInstancePath5.cubicTo(14.5f, 5.11929f, 13.3807f, 4.0f, 12.0f, 4.0f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
