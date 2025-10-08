package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_filled_fav extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        paintInstancePaint3.setColor(-40634);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.99995f, 12.2061f);
        pathInstancePath.lineTo(4.61006f, 13.9882f);
        pathInstancePath.cubicTo(4.08375f, 14.2649f, 3.45917f, 13.7956f, 3.55732f, 13.2234f);
        pathInstancePath.lineTo(4.20473f, 9.44869f);
        pathInstancePath.lineTo(1.46225f, 6.77543f);
        pathInstancePath.cubicTo(1.03646f, 6.36039f, 1.28978f, 5.62135f, 1.86436f, 5.53786f);
        pathInstancePath.lineTo(5.65438f, 4.98714f);
        pathInstancePath.lineTo(7.34932f, 1.5528f);
        pathInstancePath.cubicTo(7.61247f, 1.0196f, 8.39362f, 1.03215f, 8.65058f, 1.5528f);
        pathInstancePath.lineTo(10.3455f, 4.98714f);
        pathInstancePath.lineTo(14.1355f, 5.53786f);
        pathInstancePath.cubicTo(14.724f, 5.62337f, 14.9534f, 6.37015f, 14.5376f, 6.77543f);
        pathInstancePath.lineTo(11.7952f, 9.44869f);
        pathInstancePath.lineTo(12.4426f, 13.2234f);
        pathInstancePath.cubicTo(12.5431f, 13.8094f, 11.9038f, 14.2584f, 11.3898f, 13.9882f);
        pathInstancePath.lineTo(7.99995f, 12.2061f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
