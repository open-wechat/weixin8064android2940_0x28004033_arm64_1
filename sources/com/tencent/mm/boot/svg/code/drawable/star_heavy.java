package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class star_heavy extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.3964f, 9.07678f);
        pathInstancePath.lineTo(12.0f, 4.05476f);
        pathInstancePath.lineTo(9.60358f, 9.07678f);
        pathInstancePath.lineTo(4.08684f, 9.80399f);
        pathInstancePath.lineTo(8.12254f, 13.635f);
        pathInstancePath.lineTo(7.10939f, 19.1064f);
        pathInstancePath.lineTo(12.0f, 16.4521f);
        pathInstancePath.lineTo(16.8906f, 19.1064f);
        pathInstancePath.lineTo(15.8774f, 13.635f);
        pathInstancePath.lineTo(19.9131f, 9.80399f);
        pathInstancePath.lineTo(14.3964f, 9.07678f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.39979f, 7.41989f);
        pathInstancePath.lineTo(2.81276f, 8.15636f);
        pathInstancePath.cubicTo(1.72868f, 8.29926f, 1.2946f, 9.63524f, 2.08764f, 10.3881f);
        pathInstancePath.lineTo(6.17475f, 14.2678f);
        pathInstancePath.lineTo(5.14869f, 19.809f);
        pathInstancePath.cubicTo(4.9496f, 20.8842f, 6.08605f, 21.7099f, 7.04708f, 21.1883f);
        pathInstancePath.lineTo(12.0f, 18.5001f);
        pathInstancePath.lineTo(16.9529f, 21.1883f);
        pathInstancePath.cubicTo(17.9139f, 21.7099f, 19.0503f, 20.8842f, 18.8512f, 19.809f);
        pathInstancePath.lineTo(17.8252f, 14.2678f);
        pathInstancePath.lineTo(21.9123f, 10.3881f);
        pathInstancePath.cubicTo(22.7053f, 9.63524f, 22.2713f, 8.29926f, 21.1872f, 8.15636f);
        pathInstancePath.lineTo(15.6002f, 7.41989f);
        pathInstancePath.lineTo(13.1732f, 2.33389f);
        pathInstancePath.cubicTo(12.7023f, 1.34704f, 11.2976f, 1.34703f, 10.8267f, 2.33389f);
        pathInstancePath.lineTo(8.39979f, 7.41989f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
