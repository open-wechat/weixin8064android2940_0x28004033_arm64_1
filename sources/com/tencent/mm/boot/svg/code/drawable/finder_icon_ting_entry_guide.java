package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icon_ting_entry_guide extends c {
    private final int width = 51;
    private final int height = 38;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 51;
        }
        if (i16 == 1) {
            return 38;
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
        paintInstancePaint3.setColor(-352965);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(32.8182f, 2.41307f);
        pathInstancePath.cubicTo(33.5209f, 1.39854f, 32.7447f, 0.0f, 31.3694f, 0.0f);
        pathInstancePath.lineTo(22.8036f, 0.683978f);
        pathInstancePath.cubicTo(22.2786f, 0.725899f, 21.8739f, 1.16418f, 21.8739f, 1.69086f);
        pathInstancePath.cubicTo(21.8739f, 2.21204f, 22.2704f, 2.64766f, 22.7893f, 2.6965f);
        pathInstancePath.lineTo(27.611f, 3.15041f);
        pathInstancePath.lineTo(22.0099f, 9.07244f);
        pathInstancePath.lineTo(21.8493f, 9.2697f);
        pathInstancePath.cubicTo(21.1467f, 10.2842f, 21.9229f, 11.6828f, 23.2982f, 11.6828f);
        pathInstancePath.lineTo(32.1864f, 11.2511f);
        pathInstancePath.cubicTo(32.7923f, 11.2216f, 33.2685f, 10.7218f, 33.2685f, 10.1151f);
        pathInstancePath.cubicTo(33.2685f, 9.52522f, 32.8174f, 9.03323f, 32.2297f, 8.98215f);
        pathInstancePath.lineTo(27.0556f, 8.53236f);
        pathInstancePath.lineTo(32.6577f, 2.61033f);
        pathInstancePath.lineTo(32.8182f, 2.41307f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-352965);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.2528f, 9.88559f);
        pathInstancePath2.cubicTo(17.3549f, 9.88559f, 17.9981f, 11.0807f, 17.4692f, 11.9865f);
        pathInstancePath2.lineTo(17.3475f, 12.1633f);
        pathInstancePath2.lineTo(13.9163f, 16.8953f);
        pathInstancePath2.lineTo(16.4868f, 17.0476f);
        pathInstancePath2.cubicTo(17.0385f, 17.0803f, 17.4692f, 17.5373f, 17.4692f, 18.09f);
        pathInstancePath2.cubicTo(17.4692f, 18.6252f, 17.0645f, 19.0738f, 16.5321f, 19.1287f);
        pathInstancePath2.lineTo(11.0002f, 19.6991f);
        pathInstancePath2.cubicTo(9.89817f, 19.6991f, 9.25489f, 18.504f, 9.78387f, 17.5983f);
        pathInstancePath2.lineTo(9.90551f, 17.4214f);
        pathInstancePath2.lineTo(13.3368f, 12.6895f);
        pathInstancePath2.lineTo(10.8691f, 12.6895f);
        pathInstancePath2.cubicTo(10.2963f, 12.6895f, 9.83195f, 12.2251f, 9.83195f, 11.6523f);
        pathInstancePath2.cubicTo(9.83195f, 11.1327f, 10.2165f, 10.6933f, 10.7315f, 10.6244f);
        pathInstancePath2.lineTo(16.2528f, 9.88559f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-352965);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(33.8239f, 24.3112f);
        pathInstancePath3.cubicTo(29.1124f, 22.8133f, 23.1769f, 21.9125f, 18.6782f, 23.3851f);
        pathInstancePath3.cubicTo(14.2207f, 24.8442f, 13.399f, 27.2545f, 12.6818f, 29.3581f);
        pathInstancePath3.lineTo(12.6619f, 29.4164f);
        pathInstancePath3.cubicTo(12.2366f, 30.6634f, 12.1044f, 33.1926f, 12.0675f, 35.0613f);
        pathInstancePath3.cubicTo(12.0425f, 36.3322f, 13.0791f, 37.3481f, 14.3503f, 37.3482f);
        pathInstancePath3.lineTo(49.8843f, 37.3481f);
        pathInstancePath3.cubicTo(50.6663f, 37.3481f, 51.2123f, 36.6008f, 50.919f, 35.8759f);
        pathInstancePath3.cubicTo(50.0302f, 33.6794f, 48.0151f, 29.6441f, 44.7542f, 28.1629f);
        pathInstancePath3.cubicTo(41.2935f, 26.5909f, 38.6992f, 25.8028f, 36.0412f, 24.9954f);
        pathInstancePath3.cubicTo(35.3134f, 24.7743f, 34.5804f, 24.5516f, 33.8239f, 24.3112f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-352965);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(4.67311f, 35.0116f);
        pathInstancePath4.cubicTo(7.254f, 35.0116f, 9.34622f, 32.9194f, 9.34622f, 30.3385f);
        pathInstancePath4.cubicTo(9.34622f, 27.7576f, 7.254f, 25.6654f, 4.67311f, 25.6654f);
        pathInstancePath4.cubicTo(2.09222f, 25.6654f, 0.0f, 27.7576f, 0.0f, 30.3385f);
        pathInstancePath4.cubicTo(0.0f, 32.9194f, 2.09222f, 35.0116f, 4.67311f, 35.0116f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
