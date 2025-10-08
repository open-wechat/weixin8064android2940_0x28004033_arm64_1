package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class scan_custom_tips_image_bg extends c {
    private final int width = CdnLogic.kGroupNoticeCDNAppType;
    private final int height = 279;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return CdnLogic.kGroupNoticeCDNAppType;
        }
        if (i16 == 1) {
            return 279;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-421667363);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(24.0f, 264.0f);
            pathInstancePath.cubicTo(10.745166f, 264.0f, 0.0f, 253.25484f, 0.0f, 240.0f);
            pathInstancePath.lineTo(0.0f, 24.0f);
            pathInstancePath.cubicTo(0.0f, 10.745166f, 10.745166f, -2.1316282E-13f, 24.0f, -2.1316282E-13f);
            pathInstancePath.lineTo(240.0f, -2.1316282E-13f);
            pathInstancePath.cubicTo(253.25484f, -2.1316282E-13f, 264.0f, 10.745166f, 264.0f, 24.0f);
            pathInstancePath.lineTo(264.0f, 240.0f);
            pathInstancePath.cubicTo(264.0f, 253.25484f, 253.25484f, 264.0f, 240.0f, 264.0f);
            pathInstancePath.lineTo(148.97057f, 264.0f);
            pathInstancePath.lineTo(136.24265f, 276.72794f);
            pathInstancePath.cubicTo(133.89949f, 279.07108f, 130.10051f, 279.07108f, 127.75736f, 276.72794f);
            pathInstancePath.lineTo(115.029434f, 264.0f);
            pathInstancePath.lineTo(24.0f, 264.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
