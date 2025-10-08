package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_reply extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                paintInstancePaint3.setColor(-1);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.0f, 2.5f);
                pathInstancePath.cubicTo(14.602373f, 2.5f, 18.333334f, 5.671316f, 18.333334f, 9.583333f);
                pathInstancePath.cubicTo(18.333334f, 11.697003f, 17.24417f, 13.594444f, 15.51687f, 14.892278f);
                pathInstancePath.lineTo(15.768618f, 17.058012f);
                pathInstancePath.cubicTo(15.795188f, 17.28659f, 15.631427f, 17.493431f, 15.402847f, 17.52f);
                pathInstancePath.cubicTo(15.324681f, 17.529087f, 15.24554f, 17.515852f, 15.1745825f, 17.481827f);
                pathInstancePath.lineTo(12.688788f, 16.289864f);
                pathInstancePath.cubicTo(11.845224f, 16.534145f, 10.94082f, 16.666666f, 10.0f, 16.666666f);
                pathInstancePath.cubicTo(5.397627f, 16.666666f, 1.6666666f, 13.49535f, 1.6666666f, 9.583333f);
                pathInstancePath.cubicTo(1.6666666f, 5.671316f, 5.397627f, 2.5f, 10.0f, 2.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.5f, 8.0f);
                pathInstancePath.cubicTo(5.9477153f, 8.0f, 5.5f, 8.447715f, 5.5f, 9.0f);
                pathInstancePath.cubicTo(5.5f, 9.552285f, 5.9477153f, 10.0f, 6.5f, 10.0f);
                pathInstancePath.cubicTo(7.0522847f, 10.0f, 7.5f, 9.552285f, 7.5f, 9.0f);
                pathInstancePath.cubicTo(7.5f, 8.447715f, 7.0522847f, 8.0f, 6.5f, 8.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0f, 8.0f);
                pathInstancePath.cubicTo(9.447715f, 8.0f, 9.0f, 8.447715f, 9.0f, 9.0f);
                pathInstancePath.cubicTo(9.0f, 9.552285f, 9.447715f, 10.0f, 10.0f, 10.0f);
                pathInstancePath.cubicTo(10.552284f, 10.0f, 11.0f, 9.552285f, 11.0f, 9.0f);
                pathInstancePath.cubicTo(11.0f, 8.447715f, 10.552284f, 8.0f, 10.0f, 8.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.5f, 8.0f);
                pathInstancePath.cubicTo(12.947716f, 8.0f, 12.5f, 8.447715f, 12.5f, 9.0f);
                pathInstancePath.cubicTo(12.5f, 9.552285f, 12.947716f, 10.0f, 13.5f, 10.0f);
                pathInstancePath.cubicTo(14.052284f, 10.0f, 14.5f, 9.552285f, 14.5f, 9.0f);
                pathInstancePath.cubicTo(14.5f, 8.447715f, 14.052284f, 8.0f, 13.5f, 8.0f);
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
