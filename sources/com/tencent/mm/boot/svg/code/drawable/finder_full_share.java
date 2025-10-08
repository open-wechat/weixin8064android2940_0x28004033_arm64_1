package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_full_share extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-2565928);
            paintInstancePaint5.setColor(-6842473);
            paintInstancePaint5.setStrokeWidth(3.0f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(1.5f, 1.5f);
            pathInstancePath.lineTo(70.5f, 1.5f);
            pathInstancePath.lineTo(70.5f, 70.5f);
            pathInstancePath.lineTo(1.5f, 70.5f);
            pathInstancePath.lineTo(1.5f, 1.5f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
            canvas.drawPath(pathInstancePath, paintInstancePaint6);
            canvas.drawPath(pathInstancePath, paintInstancePaint7);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint8.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(42.15029f, 9.0f);
            pathInstancePath2.cubicTo(42.92826f, 9.0f, 43.677906f, 9.274708f, 44.26954f, 9.770407f);
            pathInstancePath2.lineTo(44.48374f, 9.966548f);
            pathInstancePath2.lineTo(60.80176f, 26.284567f);
            pathInstancePath2.cubicTo(62.598175f, 28.080978f, 62.673027f, 30.947031f, 61.026314f, 32.83258f);
            pathInstancePath2.lineTo(60.80176f, 33.072792f);
            pathInstancePath2.lineTo(44.48374f, 49.390812f);
            pathInstancePath2.cubicTo(43.195015f, 50.679543f, 41.105568f, 50.679543f, 39.816837f, 49.390812f);
            pathInstancePath2.cubicTo(39.26673f, 48.840706f, 38.9309f, 48.11638f, 38.863064f, 47.347515f);
            pathInstancePath2.lineTo(38.850292f, 47.057358f);
            pathInstancePath2.lineTo(38.848877f, 37.210567f);
            pathInstancePath2.cubicTo(30.454565f, 37.514618f, 24.104624f, 41.666443f, 19.317652f, 48.58951f);
            pathInstancePath2.cubicTo(17.633574f, 51.025078f, 16.300003f, 53.570847f, 15.158597f, 56.29031f);
            pathInstancePath2.lineTo(14.739267f, 57.31837f);
            pathInstancePath2.lineTo(14.520645f, 57.88214f);
            pathInstancePath2.lineTo(13.831736f, 59.7137f);
            pathInstancePath2.lineTo(13.592604f, 60.3211f);
            pathInstancePath2.cubicTo(13.206709f, 61.162777f, 12.397072f, 61.68232f, 11.352628f, 61.469685f);
            pathInstancePath2.cubicTo(10.308184f, 61.25705f, 10.086042f, 60.282413f, 10.003558f, 59.667286f);
            pathInstancePath2.cubicTo(8.119613f, 38.40898f, 19.10014f, 22.050562f, 38.849327f, 20.036772f);
            pathInstancePath2.lineTo(38.850292f, 12.3f);
            pathInstancePath2.cubicTo(38.850292f, 10.47746f, 40.32775f, 9.0f, 42.15029f, 9.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint8);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
