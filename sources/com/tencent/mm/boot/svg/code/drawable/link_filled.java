package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class link_filled extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.2427f, 10.5858f);
        pathInstancePath.lineTo(17.6569f, 12.0f);
        pathInstancePath.lineTo(19.7782f, 9.87869f);
        pathInstancePath.cubicTo(21.3403f, 8.31659f, 21.3403f, 5.78393f, 19.7782f, 4.22184f);
        pathInstancePath.cubicTo(18.2161f, 2.65974f, 15.6835f, 2.65974f, 14.1214f, 4.22184f);
        pathInstancePath.lineTo(9.87872f, 8.46448f);
        pathInstancePath.cubicTo(8.31662f, 10.0266f, 8.31662f, 12.5592f, 9.87872f, 14.1213f);
        pathInstancePath.lineTo(11.2929f, 12.7071f);
        pathInstancePath.cubicTo(10.5119f, 11.9261f, 10.5119f, 10.6597f, 11.2929f, 9.87869f);
        pathInstancePath.lineTo(15.5356f, 5.63605f);
        pathInstancePath.cubicTo(16.3166f, 4.855f, 17.583f, 4.855f, 18.364f, 5.63605f);
        pathInstancePath.cubicTo(19.1451f, 6.4171f, 19.1451f, 7.68343f, 18.364f, 8.46448f);
        pathInstancePath.lineTo(16.2427f, 10.5858f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.7574f, 13.4142f);
        pathInstancePath2.lineTo(6.34319f, 12.0f);
        pathInstancePath2.lineTo(4.22187f, 14.1213f);
        pathInstancePath2.cubicTo(2.65977f, 15.6834f, 2.65977f, 18.2161f, 4.22187f, 19.7782f);
        pathInstancePath2.cubicTo(5.78396f, 21.3403f, 8.31662f, 21.3403f, 9.87872f, 19.7782f);
        pathInstancePath2.lineTo(14.1214f, 15.5355f);
        pathInstancePath2.cubicTo(15.6835f, 13.9734f, 15.6835f, 11.4408f, 14.1214f, 9.87869f);
        pathInstancePath2.lineTo(12.7071f, 11.2929f);
        pathInstancePath2.cubicTo(13.4882f, 12.074f, 13.4882f, 13.3403f, 12.7071f, 14.1213f);
        pathInstancePath2.lineTo(8.46451f, 18.364f);
        pathInstancePath2.cubicTo(7.68346f, 19.145f, 6.41713f, 19.145f, 5.63608f, 18.364f);
        pathInstancePath2.cubicTo(4.85503f, 17.5829f, 4.85503f, 16.3166f, 5.63608f, 15.5355f);
        pathInstancePath2.lineTo(7.7574f, 13.4142f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
