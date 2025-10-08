package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_download extends c {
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.999252f, 14.071f);
        pathInstancePath.lineTo(8.464466f, 11.535534f);
        pathInstancePath.lineTo(7.0502524f, 12.949747f);
        pathInstancePath.lineTo(11.646446f, 17.545942f);
        pathInstancePath.cubicTo(11.820013f, 17.719507f, 12.0894375f, 17.738792f, 12.284306f, 17.603798f);
        pathInstancePath.lineTo(12.353554f, 17.545942f);
        pathInstancePath.lineTo(16.949747f, 12.949747f);
        pathInstancePath.lineTo(15.535534f, 11.535534f);
        pathInstancePath.lineTo(12.999252f, 14.071f);
        pathInstancePath.lineTo(13.0f, 6.0f);
        pathInstancePath.lineTo(19.0f, 6.0f);
        pathInstancePath.cubicTo(19.552284f, 6.0f, 20.0f, 6.4477153f, 20.0f, 7.0f);
        pathInstancePath.lineTo(20.0f, 20.5f);
        pathInstancePath.cubicTo(20.0f, 21.052284f, 19.552284f, 21.5f, 19.0f, 21.5f);
        pathInstancePath.lineTo(5.0f, 21.5f);
        pathInstancePath.cubicTo(4.4477153f, 21.5f, 4.0f, 21.052284f, 4.0f, 20.5f);
        pathInstancePath.lineTo(4.0f, 7.0f);
        pathInstancePath.cubicTo(4.0f, 6.4477153f, 4.4477153f, 6.0f, 5.0f, 6.0f);
        pathInstancePath.lineTo(11.0f, 6.0f);
        pathInstancePath.lineTo(11.0f, 2.0f);
        pathInstancePath.lineTo(13.0f, 2.0f);
        pathInstancePath.lineTo(13.0f, 6.25f);
        pathInstancePath.lineTo(11.0f, 6.25f);
        pathInstancePath.lineTo(10.999252f, 14.071f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
