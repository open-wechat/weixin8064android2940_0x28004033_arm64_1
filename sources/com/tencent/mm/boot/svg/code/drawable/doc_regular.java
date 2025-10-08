package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class doc_regular extends c {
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
            pathInstancePath.moveTo(11.9127f, 3.20021f);
            pathInstancePath.lineTo(5.7127f, 3.20021f);
            pathInstancePath.lineTo(5.7127f, 20.8002f);
            pathInstancePath.lineTo(18.3127f, 20.8002f);
            pathInstancePath.lineTo(18.3127f, 9.60021f);
            pathInstancePath.lineTo(13.5127f, 9.60021f);
            pathInstancePath.cubicTo(12.629f, 9.60021f, 11.9127f, 8.88387f, 11.9127f, 8.00021f);
            pathInstancePath.lineTo(11.9127f, 3.20021f);
            pathInstancePath.close();
            pathInstancePath.moveTo(13.1127f, 3.29921f);
            pathInstancePath.lineTo(13.1127f, 8.00021f);
            pathInstancePath.cubicTo(13.1127f, 8.22113f, 13.2918f, 8.40021f, 13.5127f, 8.40021f);
            pathInstancePath.lineTo(18.2155f, 8.40021f);
            pathInstancePath.lineTo(13.1127f, 3.29921f);
            pathInstancePath.close();
            pathInstancePath.moveTo(5.5085f, 2.00021f);
            pathInstancePath.lineTo(13.5106f, 2.00021f);
            pathInstancePath.lineTo(19.5127f, 8.00021f);
            pathInstancePath.lineTo(19.5127f, 21.0016f);
            pathInstancePath.cubicTo(19.5127f, 21.5544f, 19.0669f, 22.0002f, 18.5169f, 22.0002f);
            pathInstancePath.lineTo(5.5085f, 22.0002f);
            pathInstancePath.cubicTo(4.96162f, 22.0002f, 4.5127f, 21.5531f, 4.5127f, 21.0016f);
            pathInstancePath.lineTo(4.5127f, 2.99886f);
            pathInstancePath.cubicTo(4.5127f, 2.44598f, 4.95853f, 2.00021f, 5.5085f, 2.00021f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
