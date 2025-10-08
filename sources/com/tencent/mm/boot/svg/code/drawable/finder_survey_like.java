package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_survey_like extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-2565928);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.344483f, 6.583551f);
        pathInstancePath2.lineTo(15.148372f, 9.576538f);
        pathInstancePath2.lineTo(19.585342f, 9.576538f);
        pathInstancePath2.cubicTo(21.075941f, 9.576538f, 22.196543f, 11.080213f, 21.971073f, 12.575916f);
        pathInstancePath2.lineTo(21.941721f, 12.736071f);
        pathInstancePath2.lineTo(20.360384f, 20.056133f);
        pathInstancePath2.cubicTo(20.12584f, 21.13336f, 19.231306f, 21.915438f, 18.172482f, 21.990952f);
        pathInstancePath2.lineTo(18.004005f, 21.996944f);
        pathInstancePath2.lineTo(7.199954f, 21.99596f);
        pathInstancePath2.lineTo(7.2f, 22.0f);
        pathInstancePath2.lineTo(6.0f, 22.0f);
        pathInstancePath2.lineTo(5.999954f, 21.99596f);
        pathInstancePath2.lineTo(4.027954f, 21.996944f);
        pathInstancePath2.cubicTo(2.9735923f, 21.996944f, 2.109789f, 21.181067f, 2.0334399f, 20.146206f);
        pathInstancePath2.lineTo(2.027954f, 19.996944f);
        pathInstancePath2.lineTo(2.027954f, 12.471283f);
        pathInstancePath2.cubicTo(2.027954f, 11.416909f, 2.8438416f, 10.553096f, 3.8787138f, 10.476766f);
        pathInstancePath2.lineTo(4.027978f, 10.471283f);
        pathInstancePath2.lineTo(7.2443237f, 10.471283f);
        pathInstancePath2.cubicTo(8.867068f, 10.471283f, 10.229164f, 8.07828f, 10.46609f, 5.791945f);
        pathInstancePath2.lineTo(10.477506f, 5.6183143f);
        pathInstancePath2.lineTo(10.50158f, 4.996992f);
        pathInstancePath2.lineTo(10.50158f, 4.996992f);
        pathInstancePath2.lineTo(10.526074f, 4.698425f);
        pathInstancePath2.cubicTo(10.607177f, 3.9300756f, 10.857109f, 3.0268402f, 11.721863f, 2.654602f);
        pathInstancePath2.cubicTo(13.994878f, 1.6761699f, 15.469238f, 4.646179f, 15.344483f, 6.583551f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(5.999954f, 11.67096f);
        pathInstancePath2.lineTo(4.027952f, 11.671284f);
        pathInstancePath2.cubicTo(3.6201148f, 11.671274f, 3.283553f, 11.976461f, 3.2341874f, 12.370931f);
        pathInstancePath2.lineTo(3.2279541f, 12.471283f);
        pathInstancePath2.lineTo(3.2279541f, 19.996944f);
        pathInstancePath2.cubicTo(3.2279541f, 20.404785f, 3.5331423f, 20.741344f, 3.9276037f, 20.79071f);
        pathInstancePath2.lineTo(4.027954f, 20.796944f);
        pathInstancePath2.lineTo(5.999954f, 20.795961f);
        pathInstancePath2.lineTo(5.999954f, 11.67096f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.19632f, 3.7568228f);
        pathInstancePath2.cubicTo(11.996856f, 3.8426833f, 11.861793f, 4.0518723f, 11.774023f, 4.468053f);
        pathInstancePath2.cubicTo(11.759245f, 4.5381265f, 11.747102f, 4.604965f, 11.736948f, 4.6741843f);
        pathInstancePath2.lineTo(11.711806f, 4.8945956f);
        pathInstancePath2.lineTo(11.69472f, 5.1629763f);
        pathInstancePath2.lineTo(11.670765f, 5.7835255f);
        pathInstancePath2.lineTo(11.6596985f, 5.915635f);
        pathInstancePath2.cubicTo(11.35804f, 8.82664f, 9.657895f, 11.517689f, 7.436027f, 11.664946f);
        pathInstancePath2.lineTo(7.199954f, 11.67096f);
        pathInstancePath2.lineTo(7.199954f, 20.795961f);
        pathInstancePath2.lineTo(18.004005f, 20.796944f);
        pathInstancePath2.cubicTo(18.521711f, 20.796944f, 18.983236f, 20.449461f, 19.151596f, 19.934792f);
        pathInstancePath2.lineTo(19.18744f, 19.802746f);
        pathInstancePath2.lineTo(20.768826f, 12.482467f);
        pathInstancePath2.cubicTo(20.941572f, 11.683531f, 20.382359f, 10.867286f, 19.700089f, 10.783578f);
        pathInstancePath2.lineTo(19.585342f, 10.776538f);
        pathInstancePath2.lineTo(13.866638f, 10.776538f);
        pathInstancePath2.lineTo(14.146964f, 6.506438f);
        pathInstancePath2.cubicTo(14.252311f, 4.870451f, 13.131992f, 3.354057f, 12.19632f, 3.7568228f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
