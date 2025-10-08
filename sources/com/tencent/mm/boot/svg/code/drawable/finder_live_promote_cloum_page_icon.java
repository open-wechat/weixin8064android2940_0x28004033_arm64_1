package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_promote_cloum_page_icon extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(19.002f, 1.99951f);
                pathInstancePath.cubicTo(19.5542f, 1.99951f, 20.002f, 2.44723f, 20.002f, 2.99951f);
                pathInstancePath.lineTo(20.002f, 20.9995f);
                pathInstancePath.cubicTo(20.002f, 21.5518f, 19.5542f, 21.9995f, 19.002f, 21.9995f);
                pathInstancePath.lineTo(5.00195f, 21.9995f);
                pathInstancePath.cubicTo(4.44967f, 21.9995f, 4.00195f, 21.5518f, 4.00195f, 20.9995f);
                pathInstancePath.lineTo(4.00195f, 2.99951f);
                pathInstancePath.cubicTo(4.00195f, 2.44723f, 4.44967f, 1.99951f, 5.00195f, 1.99951f);
                pathInstancePath.lineTo(19.002f, 1.99951f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.124f, 17.2493f);
                pathInstancePath.lineTo(12.124f, 18.4493f);
                pathInstancePath.lineTo(8.12402f, 18.4493f);
                pathInstancePath.lineTo(8.12402f, 17.2493f);
                pathInstancePath.lineTo(12.124f, 17.2493f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.8715f, 14.7495f);
                pathInstancePath.lineTo(15.8715f, 15.9495f);
                pathInstancePath.lineTo(8.12402f, 15.9495f);
                pathInstancePath.lineTo(8.12402f, 14.7495f);
                pathInstancePath.lineTo(15.8715f, 14.7495f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.2832f, 12.9375f);
                pathInstancePath.cubicTo(8.04158f, 12.9375f, 7.8457f, 12.7416f, 7.8457f, 12.5f);
                pathInstancePath.lineTo(7.8457f, 12.2005f);
                pathInstancePath.cubicTo(7.8457f, 11.9008f, 8.06364f, 11.5515f, 8.33312f, 11.42f);
                pathInstancePath.lineTo(10.8095f, 10.2115f);
                pathInstancePath.cubicTo(11.1687f, 10.0362f, 11.2522f, 9.64805f, 10.9928f, 9.34066f);
                pathInstancePath.lineTo(10.8347f, 9.15319f);
                pathInstancePath.cubicTo(10.5128f, 8.77175f, 10.252f, 8.05916f, 10.252f, 7.56031f);
                pathInstancePath.lineTo(10.252f, 6.81232f);
                pathInstancePath.cubicTo(10.252f, 5.84592f, 11.0374f, 5.0625f, 12.002f, 5.0625f);
                pathInstancePath.cubicTo(12.9685f, 5.0625f, 13.752f, 5.84693f, 13.752f, 6.81259f);
                pathInstancePath.lineTo(13.752f, 7.56071f);
                pathInstancePath.cubicTo(13.752f, 8.05907f, 13.4899f, 8.77375f, 13.1692f, 9.15381f);
                pathInstancePath.lineTo(13.0111f, 9.34131f);
                pathInstancePath.cubicTo(12.7532f, 9.64704f, 12.8337f, 10.0362f, 13.1944f, 10.2121f);
                pathInstancePath.lineTo(15.6708f, 11.4201f);
                pathInstancePath.cubicTo(15.94f, 11.5514f, 16.1582f, 11.8985f, 16.1582f, 12.2005f);
                pathInstancePath.lineTo(16.1582f, 12.5f);
                pathInstancePath.cubicTo(16.1582f, 12.7416f, 15.9623f, 12.9375f, 15.7207f, 12.9375f);
                pathInstancePath.lineTo(8.2832f, 12.9375f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
