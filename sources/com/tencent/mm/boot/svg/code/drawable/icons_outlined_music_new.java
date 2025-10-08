package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_music_new extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(18.4902f, 7.11079f);
            pathInstancePath.cubicTo(17.0402f, 5.88079f, 14.9502f, 5.88079f, 13.7102f, 4.49079f);
            pathInstancePath.cubicTo(13.3502f, 4.08079f, 13.1302f, 3.58079f, 13.0902f, 3.07079f);
            pathInstancePath.cubicTo(13.0302f, 2.59079f, 12.5202f, 2.48079f, 12.2102f, 2.68079f);
            pathInstancePath.cubicTo(12.1902f, 2.69079f, 12.1702f, 2.70079f, 12.1602f, 2.72079f);
            pathInstancePath.cubicTo(12.1102f, 2.76079f, 12.0702f, 2.81079f, 12.0402f, 2.86079f);
            pathInstancePath.cubicTo(11.8802f, 3.09079f, 11.7902f, 3.46079f, 11.7902f, 4.06079f);
            pathInstancePath.lineTo(11.7902f, 11.8608f);
            pathInstancePath.cubicTo(11.7902f, 15.3408f, 11.1002f, 14.6008f, 8.90018f, 15.1608f);
            pathInstancePath.cubicTo(7.28018f, 15.5708f, 5.93018f, 16.6608f, 5.93018f, 18.3308f);
            pathInstancePath.cubicTo(5.93018f, 20.0008f, 7.41018f, 21.3908f, 9.13018f, 21.3308f);
            pathInstancePath.cubicTo(13.4102f, 21.2008f, 13.2802f, 16.6608f, 13.2802f, 14.9108f);
            pathInstancePath.lineTo(13.2802f, 7.85079f);
            pathInstancePath.cubicTo(13.3402f, 6.49079f, 14.3002f, 6.82079f, 16.1302f, 7.49079f);
            pathInstancePath.cubicTo(16.6602f, 7.70079f, 17.1702f, 7.93079f, 17.6202f, 8.24079f);
            pathInstancePath.cubicTo(19.4002f, 9.45079f, 18.5102f, 11.5908f, 16.8602f, 12.4608f);
            pathInstancePath.cubicTo(16.6602f, 12.5708f, 16.7702f, 12.8708f, 16.9902f, 12.8308f);
            pathInstancePath.cubicTo(19.5202f, 12.3908f, 20.9602f, 9.01079f, 18.4902f, 7.11079f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
