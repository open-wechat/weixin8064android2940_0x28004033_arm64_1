package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_group_detail extends c {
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
                pathInstancePath.moveTo(45.33321f, 12.00534f);
                pathInstancePath.cubicTo(50.759956f, 12.179521f, 55.105263f, 16.592695f, 55.105263f, 22.000519f);
                pathInstancePath.lineTo(55.105263f, 26.275465f);
                pathInstancePath.cubicTo(55.105263f, 29.12324f, 53.591827f, 33.20715f, 51.74043f, 35.378933f);
                pathInstancePath.lineTo(50.827084f, 36.450333f);
                pathInstancePath.cubicTo(49.337765f, 38.197376f, 49.803f, 40.420994f, 51.885597f, 41.426277f);
                pathInstancePath.lineTo(66.18544f, 48.328896f);
                pathInstancePath.cubicTo(67.739876f, 49.07923f, 69.0f, 51.062923f, 69.0f, 52.78866f);
                pathInstancePath.lineTo(69.0f, 54.503906f);
                pathInstancePath.cubicTo(69.0f, 55.88246f, 67.86082f, 57.0f, 66.47007f, 57.0f);
                pathInstancePath.lineTo(64.44962f, 57.0f);
                pathInstancePath.cubicTo(64.08242f, 53.51807f, 61.744213f, 50.06899f, 58.630554f, 48.550186f);
                pathInstancePath.lineTo(42.38079f, 40.62376f);
                pathInstancePath.lineTo(42.94383f, 39.956337f);
                pathInstancePath.cubicTo(45.82947f, 36.5357f, 48.0f, 30.606369f, 48.0f, 26.130558f);
                pathInstancePath.lineTo(48.0f, 21.000622f);
                pathInstancePath.cubicTo(48.0f, 17.683062f, 47.019802f, 14.593231f, 45.33321f, 12.00534f);
                pathInstancePath.close();
                pathInstancePath.moveTo(23.495739f, 37.050415f);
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
                pathInstancePath.lineTo(60.0f, 60.004684f);
                pathInstancePath.cubicTo(60.0f, 61.65895f, 58.647224f, 63.0f, 56.995712f, 63.0f);
                pathInstancePath.lineTo(6.0042887f, 63.0f);
                pathInstancePath.cubicTo(4.345066f, 63.0f, 3.0f, 61.667267f, 3.0f, 60.004684f);
                pathInstancePath.lineTo(3.0f, 57.94639f);
                pathInstancePath.cubicTo(3.0f, 55.891125f, 4.494453f, 53.495724f, 6.342293f, 52.593998f);
                pathInstancePath.lineTo(23.323353f, 44.30743f);
                pathInstancePath.cubicTo(25.78613f, 43.10562f, 26.358778f, 40.443787f, 24.580336f, 38.33592f);
                pathInstancePath.lineTo(23.495739f, 37.050415f);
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
