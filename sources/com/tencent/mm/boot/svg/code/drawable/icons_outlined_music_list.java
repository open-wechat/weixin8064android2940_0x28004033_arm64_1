package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_music_list extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(54.0f, 21.0f);
        pathInstancePath.lineTo(18.0f, 21.0f);
        pathInstancePath.lineTo(18.0f, 24.6f);
        pathInstancePath.lineTo(54.0f, 24.6f);
        pathInstancePath.lineTo(54.0f, 21.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(18.0f, 37.5f);
        pathInstancePath2.lineTo(39.0f, 37.5f);
        pathInstancePath2.lineTo(39.0f, 41.1f);
        pathInstancePath2.lineTo(18.0f, 41.1f);
        pathInstancePath2.lineTo(18.0f, 37.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(51.2692f, 34.875f);
        pathInstancePath3.cubicTo(51.2692f, 33.8809f, 50.4634f, 33.075f, 49.4692f, 33.075f);
        pathInstancePath3.cubicTo(48.4751f, 33.075f, 47.6692f, 33.8809f, 47.6692f, 34.875f);
        pathInstancePath3.lineTo(47.6692f, 47.7962f);
        pathInstancePath3.cubicTo(47.6692f, 48.0058f, 47.4594f, 48.1512f, 47.2588f, 48.0906f);
        pathInstancePath3.cubicTo(46.645f, 47.9052f, 45.9861f, 47.8046f, 45.3003f, 47.8046f);
        pathInstancePath3.cubicTo(41.9866f, 47.8046f, 39.3003f, 50.1551f, 39.3003f, 53.0546f);
        pathInstancePath3.cubicTo(39.3003f, 55.9541f, 41.9866f, 58.3046f, 45.3003f, 58.3046f);
        pathInstancePath3.cubicTo(48.614f, 58.3046f, 51.3003f, 55.9541f, 51.3003f, 53.0546f);
        pathInstancePath3.cubicTo(51.3003f, 52.8731f, 51.2898f, 52.6938f, 51.2692f, 52.5171f);
        pathInstancePath3.lineTo(51.2692f, 41.535f);
        pathInstancePath3.cubicTo(51.2692f, 41.3062f, 51.5151f, 41.1616f, 51.715f, 41.2728f);
        pathInstancePath3.lineTo(54.4613f, 42.7997f);
        pathInstancePath3.cubicTo(55.3301f, 43.2828f, 56.4261f, 42.9701f, 56.9092f, 42.1012f);
        pathInstancePath3.cubicTo(57.3922f, 41.2324f, 57.0795f, 40.1364f, 56.2107f, 39.6533f);
        pathInstancePath3.lineTo(51.2692f, 36.9059f);
        pathInstancePath3.lineTo(51.2692f, 34.875f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(9.0f, 6.0f);
        pathInstancePath4.cubicTo(7.34315f, 6.0f, 6.0f, 7.34315f, 6.0f, 9.0f);
        pathInstancePath4.lineTo(6.0f, 63.0f);
        pathInstancePath4.cubicTo(6.0f, 64.6569f, 7.34315f, 66.0f, 9.0f, 66.0f);
        pathInstancePath4.lineTo(63.0f, 66.0f);
        pathInstancePath4.cubicTo(64.6569f, 66.0f, 66.0f, 64.6569f, 66.0f, 63.0f);
        pathInstancePath4.lineTo(66.0f, 9.0f);
        pathInstancePath4.cubicTo(66.0f, 7.34315f, 64.6569f, 6.0f, 63.0f, 6.0f);
        pathInstancePath4.lineTo(9.0f, 6.0f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(9.6f, 9.6f);
        pathInstancePath4.lineTo(9.6f, 62.4f);
        pathInstancePath4.lineTo(62.4f, 62.4f);
        pathInstancePath4.lineTo(62.4f, 9.6f);
        pathInstancePath4.lineTo(9.6f, 9.6f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
