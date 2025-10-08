package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_finder_disable_auto_scroll extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(25.333334f, 2.6666667f);
        pathInstancePath.cubicTo(26.069714f, 2.6666667f, 26.666666f, 3.2636204f, 26.666666f, 4.0f);
        pathInstancePath.lineTo(26.666962f, 15.429904f);
        pathInstancePath.cubicTo(26.154255f, 15.14617f, 25.617788f, 14.921061f, 25.067385f, 14.754577f);
        pathInstancePath.lineTo(25.066668f, 4.266667f);
        pathInstancePath.lineTo(6.9333334f, 4.266667f);
        pathInstancePath.lineTo(6.9333334f, 27.733334f);
        pathInstancePath.lineTo(16.134037f, 27.73392f);
        pathInstancePath.cubicTo(16.344036f, 28.003942f, 16.573107f, 28.263939f, 16.82125f, 28.512083f);
        pathInstancePath.cubicTo(17.123455f, 28.814287f, 17.443235f, 29.088202f, 17.777302f, 29.333826f);
        pathInstancePath.lineTo(6.6666665f, 29.333334f);
        pathInstancePath.cubicTo(5.930287f, 29.333334f, 5.3333335f, 28.73638f, 5.3333335f, 28.0f);
        pathInstancePath.lineTo(5.3333335f, 4.0f);
        pathInstancePath.cubicTo(5.3333335f, 3.2636204f, 5.930287f, 2.6666667f, 6.6666665f, 2.6666667f);
        pathInstancePath.lineTo(25.333334f, 2.6666667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.353554f, 8.177816f);
        pathInstancePath.lineTo(20.715992f, 12.540255f);
        pathInstancePath.lineTo(19.587978f, 13.668269f);
        pathInstancePath.lineTo(16.797993f, 10.878406f);
        pathInstancePath.lineTo(16.797571f, 16.845024f);
        pathInstancePath.cubicTo(16.123829f, 17.524143f, 15.592083f, 18.291054f, 15.202333f, 19.108751f);
        pathInstancePath.lineTo(15.202992f, 10.877405f);
        pathInstancePath.lineTo(12.412023f, 13.668269f);
        pathInstancePath.lineTo(11.284008f, 12.540255f);
        pathInstancePath.lineTo(14.871985f, 8.952277f);
        pathInstancePath.lineTo(15.646446f, 8.177816f);
        pathInstancePath.cubicTo(15.841709f, 7.982554f, 16.15829f, 7.982554f, 16.353554f, 8.177816f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(27.380713f, 17.952621f);
        pathInstancePath2.cubicTo(29.984207f, 20.556116f, 29.984207f, 24.777216f, 27.380713f, 27.380713f);
        pathInstancePath2.cubicTo(24.777216f, 29.984207f, 20.556116f, 29.984207f, 17.952621f, 27.380713f);
        pathInstancePath2.cubicTo(15.349126f, 24.777216f, 15.349126f, 20.556116f, 17.952621f, 17.952621f);
        pathInstancePath2.cubicTo(20.556116f, 15.349126f, 24.777216f, 15.349126f, 27.380713f, 17.952621f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(18.56249f, 19.694391f);
        pathInstancePath2.cubicTo(17.124079f, 21.67546f, 17.297913f, 24.46326f, 19.083992f, 26.24934f);
        pathInstancePath2.cubicTo(20.870071f, 28.035421f, 23.657873f, 28.209255f, 25.63894f, 26.770844f);
        pathInstancePath2.lineTo(18.56249f, 19.694391f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.694391f, 18.56249f);
        pathInstancePath2.lineTo(26.770844f, 25.63894f);
        pathInstancePath2.cubicTo(28.209255f, 23.657873f, 28.035421f, 20.870071f, 26.24934f, 19.083992f);
        pathInstancePath2.cubicTo(24.46326f, 17.297913f, 21.67546f, 17.124079f, 19.694391f, 18.56249f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
