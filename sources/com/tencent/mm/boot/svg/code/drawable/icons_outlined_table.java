package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_table extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(18.0f, 2.0f);
        pathInstancePath.cubicTo(19.10457f, 2.0f, 20.0f, 2.8954306f, 20.0f, 4.0f);
        pathInstancePath.lineTo(20.0f, 20.0f);
        pathInstancePath.cubicTo(20.0f, 21.10457f, 19.10457f, 22.0f, 18.0f, 22.0f);
        pathInstancePath.lineTo(6.0f, 22.0f);
        pathInstancePath.cubicTo(4.8954306f, 22.0f, 4.0f, 21.10457f, 4.0f, 20.0f);
        pathInstancePath.lineTo(4.0f, 4.0f);
        pathInstancePath.cubicTo(4.0f, 2.8954306f, 4.8954306f, 2.0f, 6.0f, 2.0f);
        pathInstancePath.lineTo(18.0f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.0f, 3.2f);
        pathInstancePath.lineTo(6.0f, 3.2f);
        pathInstancePath.cubicTo(5.558172f, 3.2f, 5.2f, 3.5581722f, 5.2f, 4.0f);
        pathInstancePath.lineTo(5.2f, 20.0f);
        pathInstancePath.cubicTo(5.2f, 20.441828f, 5.558172f, 20.8f, 6.0f, 20.8f);
        pathInstancePath.lineTo(18.0f, 20.8f);
        pathInstancePath.cubicTo(18.441828f, 20.8f, 18.8f, 20.441828f, 18.8f, 20.0f);
        pathInstancePath.lineTo(18.8f, 4.0f);
        pathInstancePath.cubicTo(18.8f, 3.5581722f, 18.441828f, 3.2f, 18.0f, 3.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.5f, 16.0f);
        pathInstancePath.cubicTo(8.052285f, 16.0f, 8.5f, 16.447716f, 8.5f, 17.0f);
        pathInstancePath.cubicTo(8.5f, 17.552284f, 8.052285f, 18.0f, 7.5f, 18.0f);
        pathInstancePath.cubicTo(6.9477153f, 18.0f, 6.5f, 17.552284f, 6.5f, 17.0f);
        pathInstancePath.cubicTo(6.5f, 16.447716f, 6.9477153f, 16.0f, 7.5f, 16.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.9f, 16.4f);
        pathInstancePath.cubicTo(17.23137f, 16.4f, 17.5f, 16.668629f, 17.5f, 17.0f);
        pathInstancePath.cubicTo(17.5f, 17.331371f, 17.23137f, 17.6f, 16.9f, 17.6f);
        pathInstancePath.lineTo(10.1f, 17.6f);
        pathInstancePath.cubicTo(9.768629f, 17.6f, 9.5f, 17.331371f, 9.5f, 17.0f);
        pathInstancePath.cubicTo(9.5f, 16.668629f, 9.768629f, 16.4f, 10.1f, 16.4f);
        pathInstancePath.lineTo(16.9f, 16.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.5f, 11.0f);
        pathInstancePath.cubicTo(8.052285f, 11.0f, 8.5f, 11.447716f, 8.5f, 12.0f);
        pathInstancePath.cubicTo(8.5f, 12.552284f, 8.052285f, 13.0f, 7.5f, 13.0f);
        pathInstancePath.cubicTo(6.9477153f, 13.0f, 6.5f, 12.552284f, 6.5f, 12.0f);
        pathInstancePath.cubicTo(6.5f, 11.447716f, 6.9477153f, 11.0f, 7.5f, 11.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.9f, 11.4f);
        pathInstancePath.cubicTo(17.23137f, 11.4f, 17.5f, 11.66863f, 17.5f, 12.0f);
        pathInstancePath.cubicTo(17.5f, 12.33137f, 17.23137f, 12.6f, 16.9f, 12.6f);
        pathInstancePath.lineTo(10.1f, 12.6f);
        pathInstancePath.cubicTo(9.768629f, 12.6f, 9.5f, 12.33137f, 9.5f, 12.0f);
        pathInstancePath.cubicTo(9.5f, 11.66863f, 9.768629f, 11.4f, 10.1f, 11.4f);
        pathInstancePath.lineTo(16.9f, 11.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.5f, 6.0f);
        pathInstancePath.cubicTo(8.052285f, 6.0f, 8.5f, 6.4477153f, 8.5f, 7.0f);
        pathInstancePath.cubicTo(8.5f, 7.5522847f, 8.052285f, 8.0f, 7.5f, 8.0f);
        pathInstancePath.cubicTo(6.9477153f, 8.0f, 6.5f, 7.5522847f, 6.5f, 7.0f);
        pathInstancePath.cubicTo(6.5f, 6.4477153f, 6.9477153f, 6.0f, 7.5f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.9f, 6.4f);
        pathInstancePath.cubicTo(17.23137f, 6.4f, 17.5f, 6.668629f, 17.5f, 7.0f);
        pathInstancePath.cubicTo(17.5f, 7.331371f, 17.23137f, 7.6f, 16.9f, 7.6f);
        pathInstancePath.lineTo(10.1f, 7.6f);
        pathInstancePath.cubicTo(9.768629f, 7.6f, 9.5f, 7.331371f, 9.5f, 7.0f);
        pathInstancePath.cubicTo(9.5f, 6.668629f, 9.768629f, 6.4f, 10.1f, 6.4f);
        pathInstancePath.lineTo(16.9f, 6.4f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
