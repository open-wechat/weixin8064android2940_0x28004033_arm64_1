package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_advertise_link_icon extends c {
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
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.8281f, 7.05714f);
        pathInstancePath.lineTo(11.7709f, 7.99995f);
        pathInstancePath.lineTo(13.1852f, 6.58573f);
        pathInstancePath.cubicTo(14.2266f, 5.54433f, 14.2266f, 3.85589f, 13.1852f, 2.8145f);
        pathInstancePath.cubicTo(12.1438f, 1.7731f, 10.4553f, 1.7731f, 9.41392f, 2.8145f);
        pathInstancePath.lineTo(6.58549f, 5.64292f);
        pathInstancePath.cubicTo(5.54409f, 6.68432f, 5.54409f, 8.37276f, 6.58549f, 9.41416f);
        pathInstancePath.lineTo(7.5283f, 8.47135f);
        pathInstancePath.cubicTo(7.0076f, 7.95065f, 7.0076f, 7.10643f, 7.5283f, 6.58573f);
        pathInstancePath.lineTo(10.3567f, 3.7573f);
        pathInstancePath.cubicTo(10.8774f, 3.23661f, 11.7216f, 3.23661f, 12.2423f, 3.7573f);
        pathInstancePath.cubicTo(12.763f, 4.278f, 12.763f, 5.12222f, 12.2423f, 5.64292f);
        pathInstancePath.lineTo(10.8281f, 7.05714f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(5.17127f, 8.94275f);
        pathInstancePath2.lineTo(4.22847f, 7.99995f);
        pathInstancePath2.lineTo(2.81425f, 9.41416f);
        pathInstancePath2.cubicTo(1.77285f, 10.4556f, 1.77285f, 12.144f, 2.81425f, 13.1854f);
        pathInstancePath2.cubicTo(3.85565f, 14.2268f, 5.54409f, 14.2268f, 6.58549f, 13.1854f);
        pathInstancePath2.lineTo(9.41392f, 10.357f);
        pathInstancePath2.cubicTo(10.4553f, 9.31557f, 10.4553f, 7.62713f, 9.41392f, 6.58573f);
        pathInstancePath2.lineTo(8.47111f, 7.52854f);
        pathInstancePath2.cubicTo(8.99181f, 8.04924f, 8.99181f, 8.89346f, 8.47111f, 9.41416f);
        pathInstancePath2.lineTo(5.64268f, 12.2426f);
        pathInstancePath2.cubicTo(5.12198f, 12.7633f, 4.27776f, 12.7633f, 3.75706f, 12.2426f);
        pathInstancePath2.cubicTo(3.23636f, 11.7219f, 3.23636f, 10.8777f, 3.75706f, 10.357f);
        pathInstancePath2.lineTo(5.17127f, 8.94275f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
