package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_contacts extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.0f, 60.0f);
                pathInstancePath.lineTo(3.0f, 57.94639f);
                pathInstancePath.cubicTo(3.0f, 55.891125f, 4.494453f, 53.495724f, 6.342293f, 52.593998f);
                pathInstancePath.lineTo(23.323353f, 44.30743f);
                pathInstancePath.cubicTo(25.78613f, 43.10562f, 26.358778f, 40.443787f, 24.580336f, 38.33592f);
                pathInstancePath.lineTo(23.495739f, 37.050415f);
                pathInstancePath.cubicTo(21.288954f, 34.434856f, 19.5f, 29.548489f, 19.5f, 26.127872f);
                pathInstancePath.lineTo(19.5f, 20.998741f);
                pathInstancePath.cubicTo(19.5f, 14.37202f, 24.886068f, 9.0f, 31.5f, 9.0f);
                pathInstancePath.cubicTo(38.12742f, 9.0f, 43.5f, 14.378941f, 43.5f, 21.000622f);
                pathInstancePath.lineTo(43.5f, 26.130558f);
                pathInstancePath.cubicTo(43.5f, 29.547888f, 41.702797f, 34.44858f, 39.50426f, 37.054718f);
                pathInstancePath.lineTo(38.419662f, 38.340397f);
                pathInstancePath.cubicTo(36.651096f, 40.43685f, 37.203564f, 43.105194f, 39.676647f, 44.31153f);
                pathInstancePath.lineTo(56.657707f, 52.594673f);
                pathInstancePath.cubicTo(58.503605f, 53.49508f, 60.0f, 55.87551f, 60.0f, 57.94639f);
                pathInstancePath.lineTo(60.0f, 60.0f);
                pathInstancePath.cubicTo(60.0f, 61.656853f, 58.656853f, 63.0f, 57.0f, 63.0f);
                pathInstancePath.lineTo(6.0f, 63.0f);
                pathInstancePath.cubicTo(4.343146f, 63.0f, 3.0f, 61.656853f, 3.0f, 60.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(60.0f, 43.5f);
                pathInstancePath.lineTo(69.0f, 43.5f);
                pathInstancePath.lineTo(69.0f, 48.0f);
                pathInstancePath.lineTo(60.0f, 48.0f);
                pathInstancePath.lineTo(60.0f, 43.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(54.0f, 34.5f);
                pathInstancePath.lineTo(69.0f, 34.5f);
                pathInstancePath.lineTo(69.0f, 39.0f);
                pathInstancePath.lineTo(54.0f, 39.0f);
                pathInstancePath.lineTo(54.0f, 34.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(48.0f, 25.5f);
                pathInstancePath.lineTo(69.0f, 25.5f);
                pathInstancePath.lineTo(69.0f, 30.0f);
                pathInstancePath.lineTo(48.0f, 30.0f);
                pathInstancePath.lineTo(48.0f, 25.5f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
