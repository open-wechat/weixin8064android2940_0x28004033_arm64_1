package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_group_detail extends c {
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
            pathInstancePath.moveTo(6.6f, 59.4f);
            pathInstancePath.lineTo(56.4f, 59.4f);
            pathInstancePath.lineTo(56.4f, 57.94639f);
            pathInstancePath.cubicTo(56.4f, 57.25818f, 55.69404f, 56.13006f, 55.07943f, 55.83026f);
            pathInstancePath.lineTo(38.09837f, 47.54712f);
            pathInstancePath.cubicTo(33.518623f, 45.31318f, 32.38672f, 39.90874f, 35.66801f, 36.019104f);
            pathInstancePath.lineTo(36.75261f, 34.733425f);
            pathInstancePath.cubicTo(38.406586f, 32.772804f, 39.9f, 28.693172f, 39.9f, 26.130558f);
            pathInstancePath.lineTo(39.9f, 21.000622f);
            pathInstancePath.cubicTo(39.9f, 16.364742f, 36.13677f, 12.6f, 31.5f, 12.6f);
            pathInstancePath.cubicTo(26.868927f, 12.6f, 23.1f, 16.365608f, 23.1f, 20.998741f);
            pathInstancePath.lineTo(23.1f, 26.127872f);
            pathInstancePath.cubicTo(23.1f, 28.696991f, 24.58724f, 32.76145f, 26.247236f, 34.728935f);
            pathInstancePath.lineTo(27.331833f, 36.01444f);
            pathInstancePath.cubicTo(30.61991f, 39.91158f, 29.475643f, 45.31095f, 24.902159f, 47.54276f);
            pathInstancePath.lineTo(7.9210987f, 55.82933f);
            pathInstancePath.cubicTo(7.3110514f, 56.127026f, 6.6f, 57.26603f, 6.6f, 57.94639f);
            pathInstancePath.lineTo(6.6f, 59.4f);
            pathInstancePath.close();
            pathInstancePath.moveTo(40.488285f, 13.051927f);
            pathInstancePath.cubicTo(41.84724f, 12.378793f, 43.379875f, 12.0f, 45.0f, 12.0f);
            pathInstancePath.cubicTo(50.580982f, 12.0f, 55.105263f, 16.48245f, 55.105263f, 22.000519f);
            pathInstancePath.lineTo(55.105263f, 26.275465f);
            pathInstancePath.cubicTo(55.105263f, 29.12324f, 53.591827f, 33.20715f, 51.74043f, 35.378933f);
            pathInstancePath.lineTo(50.827084f, 36.450333f);
            pathInstancePath.cubicTo(49.337765f, 38.197376f, 49.803f, 40.420994f, 51.885597f, 41.426277f);
            pathInstancePath.lineTo(66.18544f, 48.328896f);
            pathInstancePath.cubicTo(67.739876f, 49.07923f, 69.0f, 51.062923f, 69.0f, 52.78866f);
            pathInstancePath.lineTo(69.0f, 54.503906f);
            pathInstancePath.cubicTo(69.0f, 55.88246f, 67.86082f, 57.0f, 66.47007f, 57.0f);
            pathInstancePath.lineTo(59.902935f, 57.0f);
            pathInstancePath.cubicTo(59.96636f, 57.3184f, 60.0f, 57.635876f, 60.0f, 57.94639f);
            pathInstancePath.lineTo(60.0f, 60.004684f);
            pathInstancePath.cubicTo(60.0f, 61.65895f, 58.647224f, 63.0f, 56.995712f, 63.0f);
            pathInstancePath.lineTo(6.0042887f, 63.0f);
            pathInstancePath.cubicTo(4.345066f, 63.0f, 3.0f, 61.667267f, 3.0f, 60.004684f);
            pathInstancePath.lineTo(3.0f, 57.94639f);
            pathInstancePath.cubicTo(3.0f, 55.891125f, 4.494453f, 53.495724f, 6.342293f, 52.593998f);
            pathInstancePath.lineTo(23.323353f, 44.30743f);
            pathInstancePath.cubicTo(25.78613f, 43.10562f, 26.358778f, 40.443787f, 24.580336f, 38.33592f);
            pathInstancePath.lineTo(23.495739f, 37.050415f);
            pathInstancePath.cubicTo(21.288954f, 34.434856f, 19.5f, 29.548489f, 19.5f, 26.127872f);
            pathInstancePath.lineTo(19.5f, 20.998741f);
            pathInstancePath.cubicTo(19.5f, 14.37202f, 24.886068f, 9.0f, 31.5f, 9.0f);
            pathInstancePath.cubicTo(35.077705f, 9.0f, 38.289722f, 10.567534f, 40.488262f, 13.051901f);
            pathInstancePath.close();
            pathInstancePath.moveTo(42.45947f, 16.10792f);
            pathInstancePath.cubicTo(43.128166f, 17.602604f, 43.5f, 19.258608f, 43.5f, 21.000622f);
            pathInstancePath.lineTo(43.5f, 26.130558f);
            pathInstancePath.cubicTo(43.5f, 29.547888f, 41.702797f, 34.44858f, 39.50426f, 37.054718f);
            pathInstancePath.lineTo(38.419662f, 38.340397f);
            pathInstancePath.cubicTo(36.651096f, 40.43685f, 37.203564f, 43.105194f, 39.676647f, 44.31153f);
            pathInstancePath.lineTo(56.657707f, 52.594673f);
            pathInstancePath.cubicTo(57.07018f, 52.79587f, 57.4652f, 53.07097f, 57.82997f, 53.4f);
            pathInstancePath.lineTo(65.4f, 53.4f);
            pathInstancePath.lineTo(65.4f, 52.78866f);
            pathInstancePath.cubicTo(65.4f, 52.45379f, 64.93892f, 51.72466f, 64.620476f, 51.570946f);
            pathInstancePath.lineTo(50.32064f, 44.668327f);
            pathInstancePath.cubicTo(46.11839f, 42.639877f, 45.064598f, 37.66082f, 48.08746f, 34.114857f);
            pathInstancePath.lineTo(49.000805f, 33.043457f);
            pathInstancePath.cubicTo(50.30037f, 31.519003f, 51.505264f, 28.261824f, 51.505264f, 26.275465f);
            pathInstancePath.lineTo(51.505264f, 22.000519f);
            pathInstancePath.cubicTo(51.505264f, 18.477085f, 48.59906f, 15.6f, 45.0f, 15.6f);
            pathInstancePath.cubicTo(44.098434f, 15.6f, 43.239876f, 15.781061f, 42.45947f, 16.107916f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
