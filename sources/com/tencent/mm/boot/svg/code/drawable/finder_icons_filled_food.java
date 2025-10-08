package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_filled_food extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(48.0f, 6.0f);
        pathInstancePath.cubicTo(52.970562f, 6.0f, 57.0f, 12.54353f, 57.0f, 20.615385f);
        pathInstancePath.cubicTo(57.0f, 26.726633f, 54.69029f, 31.961832f, 51.411133f, 34.14448f);
        pathInstancePath.lineTo(53.501728f, 59.867413f);
        pathInstancePath.cubicTo(53.754936f, 62.98384f, 51.496998f, 65.72074f, 48.458477f, 65.98044f);
        pathInstancePath.cubicTo(48.30598f, 65.99348f, 48.153023f, 66.0f, 48.0f, 66.0f);
        pathInstancePath.cubicTo(44.950947f, 66.0f, 42.479202f, 63.464878f, 42.479202f, 60.337643f);
        pathInstancePath.lineTo(42.48397f, 60.102325f);
        pathInstancePath.lineTo(42.48397f, 60.102325f);
        pathInstancePath.lineTo(44.59192f, 34.14651f);
        pathInstancePath.cubicTo(41.311146f, 31.96508f, 39.0f, 26.728529f, 39.0f, 20.615385f);
        pathInstancePath.cubicTo(39.0f, 12.54353f, 43.029438f, 6.0f, 48.0f, 6.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(30.71397f, 6.0f);
        pathInstancePath2.cubicTo(31.547329f, 6.0f, 32.231766f, 6.6788335f, 32.26397f, 7.537312f);
        pathInstancePath2.lineTo(32.996647f, 27.066935f);
        pathInstancePath2.cubicTo(33.056046f, 28.65031f, 32.323395f, 30.154406f, 31.056025f, 31.050928f);
        pathInstancePath2.lineTo(27.368408f, 33.658463f);
        pathInstancePath2.lineTo(29.487246f, 59.867413f);
        pathInstancePath2.cubicTo(29.73916f, 62.98384f, 27.492771f, 65.72074f, 24.469793f, 65.98044f);
        pathInstancePath2.cubicTo(24.318079f, 65.99348f, 24.165903f, 66.0f, 24.013662f, 66.0f);
        pathInstancePath2.cubicTo(20.980206f, 66.0f, 18.521105f, 63.464878f, 18.521105f, 60.337643f);
        pathInstancePath2.lineTo(18.525848f, 60.102325f);
        pathInstancePath2.lineTo(18.525848f, 60.102325f);
        pathInstancePath2.lineTo(20.65592f, 33.68f);
        pathInstancePath2.lineTo(16.943102f, 31.051023f);
        pathInstancePath2.cubicTo(15.676247f, 30.15441f, 14.943968f, 28.650635f, 15.003355f, 27.067648f);
        pathInstancePath2.lineTo(15.736055f, 7.537312f);
        pathInstancePath2.cubicTo(15.768262f, 6.6788335f, 16.452698f, 6.0f, 17.286057f, 6.0f);
        pathInstancePath2.cubicTo(18.117031f, 6.0f, 18.79721f, 6.6815224f, 18.820866f, 7.537838f);
        pathInstancePath2.lineTo(19.179539f, 20.521557f);
        pathInstancePath2.cubicTo(19.20225f, 21.34367f, 19.855263f, 21.997972f, 20.653048f, 21.997972f);
        pathInstancePath2.cubicTo(21.450737f, 21.997972f, 22.103586f, 21.343567f, 22.125967f, 20.52154f);
        pathInstancePath2.lineTo(22.479464f, 7.537856f);
        pathInstancePath2.cubicTo(22.502775f, 6.68163f, 23.182785f, 6.0f, 24.013662f, 6.0f);
        pathInstancePath2.cubicTo(24.844635f, 6.0f, 25.524817f, 6.6815224f, 25.548471f, 7.537838f);
        pathInstancePath2.lineTo(25.907623f, 20.538906f);
        pathInstancePath2.cubicTo(25.930067f, 21.351358f, 26.575407f, 21.997972f, 27.363815f, 21.997972f);
        pathInstancePath2.cubicTo(28.152224f, 21.997972f, 28.797564f, 21.351358f, 28.820007f, 20.538906f);
        pathInstancePath2.lineTo(29.179161f, 7.537838f);
        pathInstancePath2.cubicTo(29.202816f, 6.6815224f, 29.882998f, 6.0f, 30.71397f, 6.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
