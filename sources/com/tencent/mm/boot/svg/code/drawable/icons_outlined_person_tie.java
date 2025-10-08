package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_person_tie extends c {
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(7.5f, 60.0f);
            pathInstancePath.lineTo(7.5f, 57.94639f);
            pathInstancePath.cubicTo(7.5f, 55.891125f, 8.994452f, 53.495724f, 10.842293f, 52.593998f);
            pathInstancePath.lineTo(27.823353f, 44.30743f);
            pathInstancePath.cubicTo(30.28613f, 43.10562f, 30.858778f, 40.443787f, 29.080336f, 38.33592f);
            pathInstancePath.lineTo(27.995739f, 37.050415f);
            pathInstancePath.cubicTo(25.788954f, 34.434856f, 24.0f, 29.548489f, 24.0f, 26.127872f);
            pathInstancePath.lineTo(24.0f, 20.998741f);
            pathInstancePath.cubicTo(24.0f, 14.37202f, 29.386068f, 9.0f, 36.0f, 9.0f);
            pathInstancePath.cubicTo(42.62742f, 9.0f, 48.0f, 14.378941f, 48.0f, 21.000622f);
            pathInstancePath.lineTo(48.0f, 26.130558f);
            pathInstancePath.cubicTo(48.0f, 29.547888f, 46.202797f, 34.44858f, 44.00426f, 37.054718f);
            pathInstancePath.lineTo(42.919662f, 38.340397f);
            pathInstancePath.cubicTo(41.151096f, 40.43685f, 41.703564f, 43.105194f, 44.176647f, 44.31153f);
            pathInstancePath.lineTo(61.157707f, 52.594673f);
            pathInstancePath.cubicTo(63.003605f, 53.49508f, 64.5f, 55.87551f, 64.5f, 57.94639f);
            pathInstancePath.lineTo(64.5f, 60.0f);
            pathInstancePath.cubicTo(64.5f, 61.656853f, 63.156853f, 63.0f, 61.5f, 63.0f);
            pathInstancePath.lineTo(10.5f, 63.0f);
            pathInstancePath.cubicTo(8.843145f, 63.0f, 7.5f, 61.656853f, 7.5f, 60.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(60.9f, 59.4f);
            pathInstancePath.lineTo(60.9f, 57.94639f);
            pathInstancePath.cubicTo(60.9f, 57.25818f, 60.19404f, 56.13006f, 59.57943f, 55.83026f);
            pathInstancePath.lineTo(42.59837f, 47.54712f);
            pathInstancePath.cubicTo(38.018623f, 45.31318f, 36.88672f, 39.90874f, 40.16801f, 36.019104f);
            pathInstancePath.lineTo(41.25261f, 34.733425f);
            pathInstancePath.cubicTo(42.906586f, 32.772804f, 44.4f, 28.693172f, 44.4f, 26.130558f);
            pathInstancePath.lineTo(44.4f, 21.000622f);
            pathInstancePath.cubicTo(44.4f, 16.364742f, 40.63677f, 12.6f, 36.0f, 12.6f);
            pathInstancePath.cubicTo(31.368927f, 12.6f, 27.6f, 16.365608f, 27.6f, 20.998741f);
            pathInstancePath.lineTo(27.6f, 26.127872f);
            pathInstancePath.cubicTo(27.6f, 28.696991f, 29.08724f, 32.76145f, 30.747236f, 34.728935f);
            pathInstancePath.lineTo(31.831833f, 36.01444f);
            pathInstancePath.cubicTo(35.119907f, 39.91158f, 33.975643f, 45.31095f, 29.402159f, 47.54276f);
            pathInstancePath.lineTo(12.421099f, 55.82933f);
            pathInstancePath.cubicTo(11.811051f, 56.127026f, 11.1f, 57.26603f, 11.1f, 57.94639f);
            pathInstancePath.lineTo(11.1f, 59.4f);
            pathInstancePath.lineTo(60.9f, 59.4f);
            pathInstancePath.close();
            pathInstancePath.moveTo(33.0f, 54.0f);
            pathInstancePath.lineTo(36.0f, 45.0f);
            pathInstancePath.lineTo(39.0f, 54.0f);
            pathInstancePath.lineTo(36.0f, 57.0f);
            pathInstancePath.lineTo(33.0f, 54.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
