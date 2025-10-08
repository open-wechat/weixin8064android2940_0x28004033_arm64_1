package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_mike_heavy extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.80078f, 6.7f);
        pathInstancePath.cubicTo(7.80078f, 4.3804f, 9.68119f, 2.5f, 12.0008f, 2.5f);
        pathInstancePath.cubicTo(14.3204f, 2.5f, 16.2008f, 4.3804f, 16.2008f, 6.7f);
        pathInstancePath.lineTo(16.2008f, 12.3f);
        pathInstancePath.cubicTo(16.2008f, 14.6196f, 14.3204f, 16.5f, 12.0008f, 16.5f);
        pathInstancePath.cubicTo(9.68119f, 16.5f, 7.80078f, 14.6196f, 7.80078f, 12.3f);
        pathInstancePath.lineTo(7.80078f, 6.7f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.0f, 11.0f);
        pathInstancePath2.lineTo(6.0f, 12.5f);
        pathInstancePath2.cubicTo(6.0f, 15.8137f, 8.68629f, 18.5f, 12.0f, 18.5f);
        pathInstancePath2.cubicTo(15.3137f, 18.5f, 18.0f, 15.8137f, 18.0f, 12.5f);
        pathInstancePath2.lineTo(18.0f, 11.0f);
        pathInstancePath2.lineTo(20.0f, 11.0f);
        pathInstancePath2.lineTo(20.0f, 12.5f);
        pathInstancePath2.cubicTo(20.0f, 16.5796f, 16.9463f, 19.946f, 13.0f, 20.4381f);
        pathInstancePath2.lineTo(13.0f, 22.5f);
        pathInstancePath2.lineTo(11.0f, 22.5f);
        pathInstancePath2.lineTo(11.0f, 20.4381f);
        pathInstancePath2.cubicTo(7.05369f, 19.946f, 4.0f, 16.5796f, 4.0f, 12.5f);
        pathInstancePath2.lineTo(4.0f, 11.0f);
        pathInstancePath2.lineTo(6.0f, 11.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
