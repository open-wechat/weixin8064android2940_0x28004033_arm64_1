package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class download_regular extends c {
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
        pathInstancePath.moveTo(18.8f, 8.2f);
        pathInstancePath.lineTo(16.0f, 8.2f);
        pathInstancePath.lineTo(16.0f, 7.0f);
        pathInstancePath.lineTo(19.001f, 7.0f);
        pathInstancePath.cubicTo(19.5509f, 7.0f, 20.0f, 7.44584f, 20.0f, 7.99581f);
        pathInstancePath.lineTo(20.0f, 21.0042f);
        pathInstancePath.cubicTo(20.0f, 21.5511f, 19.5542f, 22.0f, 19.0042f, 22.0f);
        pathInstancePath.lineTo(4.99581f, 22.0f);
        pathInstancePath.cubicTo(4.44892f, 22.0f, 4.0f, 21.5542f, 4.0f, 21.0042f);
        pathInstancePath.lineTo(4.0f, 7.99581f);
        pathInstancePath.cubicTo(4.0f, 7.44892f, 4.44725f, 7.0f, 4.99896f, 7.0f);
        pathInstancePath.lineTo(8.0f, 7.0f);
        pathInstancePath.lineTo(8.0f, 8.2f);
        pathInstancePath.lineTo(5.2f, 8.2f);
        pathInstancePath.lineTo(5.2f, 20.8f);
        pathInstancePath.lineTo(18.8f, 20.8f);
        pathInstancePath.lineTo(18.8f, 8.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.6f, 12.6172f);
        pathInstancePath.lineTo(14.687f, 10.5302f);
        pathInstancePath.lineTo(15.5355f, 11.3787f);
        pathInstancePath.lineTo(12.7071f, 14.2071f);
        pathInstancePath.cubicTo(12.3166f, 14.5976f, 11.6834f, 14.5976f, 11.2929f, 14.2071f);
        pathInstancePath.lineTo(8.46447f, 11.3787f);
        pathInstancePath.lineTo(9.31299f, 10.5302f);
        pathInstancePath.lineTo(11.4f, 12.6172f);
        pathInstancePath.lineTo(11.4f, 2.0f);
        pathInstancePath.lineTo(12.6f, 2.0f);
        pathInstancePath.lineTo(12.6f, 12.6172f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
