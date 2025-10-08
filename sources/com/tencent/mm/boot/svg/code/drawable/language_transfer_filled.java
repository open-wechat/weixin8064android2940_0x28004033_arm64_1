package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class language_transfer_filled extends c {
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
        pathInstancePath.moveTo(4.0f, 3.0f);
        pathInstancePath.cubicTo(3.44775f, 3.0f, 3.0f, 3.44775f, 3.0f, 4.0f);
        pathInstancePath.lineTo(3.0f, 20.0f);
        pathInstancePath.cubicTo(3.0f, 20.5522f, 3.44775f, 21.0f, 4.0f, 21.0f);
        pathInstancePath.lineTo(20.0f, 21.0f);
        pathInstancePath.cubicTo(20.5522f, 21.0f, 21.0f, 20.5522f, 21.0f, 20.0f);
        pathInstancePath.lineTo(21.0f, 4.0f);
        pathInstancePath.cubicTo(21.0f, 3.44775f, 20.5522f, 3.0f, 20.0f, 3.0f);
        pathInstancePath.lineTo(4.0f, 3.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 8.76465f);
        pathInstancePath.cubicTo(10.2134f, 8.76465f, 8.76465f, 10.2131f, 8.76465f, 12.0f);
        pathInstancePath.lineTo(7.0f, 12.0f);
        pathInstancePath.cubicTo(7.0f, 9.23853f, 9.23877f, 7.0f, 12.0f, 7.0f);
        pathInstancePath.cubicTo(13.3193f, 7.0f, 14.519f, 7.51123f, 15.4116f, 8.34497f);
        pathInstancePath.lineTo(15.4116f, 7.31396f);
        pathInstancePath.lineTo(16.8232f, 7.31396f);
        pathInstancePath.lineTo(16.8232f, 10.2573f);
        pathInstancePath.cubicTo(16.8232f, 10.6472f, 16.5073f, 10.9634f, 16.1177f, 10.9634f);
        pathInstancePath.lineTo(13.1743f, 10.9634f);
        pathInstancePath.lineTo(13.1743f, 9.55151f);
        pathInstancePath.lineTo(14.1147f, 9.55151f);
        pathInstancePath.cubicTo(13.5474f, 9.06079f, 12.8081f, 8.76465f, 12.0f, 8.76465f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 15.2354f);
        pathInstancePath.cubicTo(13.7866f, 15.2354f, 15.2354f, 13.7869f, 15.2354f, 12.0f);
        pathInstancePath.lineTo(17.0f, 12.0f);
        pathInstancePath.cubicTo(17.0f, 14.7615f, 14.7612f, 17.0f, 12.0f, 17.0f);
        pathInstancePath.cubicTo(10.6807f, 17.0f, 9.48096f, 16.4885f, 8.58838f, 15.655f);
        pathInstancePath.lineTo(8.58838f, 16.7473f);
        pathInstancePath.lineTo(7.17627f, 16.7473f);
        pathInstancePath.lineTo(7.17627f, 13.8008f);
        pathInstancePath.cubicTo(7.17627f, 13.4111f, 7.49268f, 13.095f, 7.88232f, 13.095f);
        pathInstancePath.lineTo(10.8286f, 13.095f);
        pathInstancePath.lineTo(10.8286f, 14.5068f);
        pathInstancePath.lineTo(9.95459f, 14.5068f);
        pathInstancePath.cubicTo(10.5122f, 14.9626f, 11.2246f, 15.2354f, 12.0f, 15.2354f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
