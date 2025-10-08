package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class descending_order_regular extends c {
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
            pathInstancePath.moveTo(4.5f, 5.5f);
            pathInstancePath.lineTo(19.5f, 5.5f);
            pathInstancePath.lineTo(19.5f, 6.7f);
            pathInstancePath.lineTo(4.5f, 6.7f);
            pathInstancePath.lineTo(4.5f, 5.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(13.5f, 11.0f);
            pathInstancePath2.lineTo(4.5f, 11.0f);
            pathInstancePath2.lineTo(4.5f, 12.2f);
            pathInstancePath2.lineTo(13.5f, 12.2f);
            pathInstancePath2.lineTo(13.5f, 11.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-16777216);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(13.5f, 16.5f);
            pathInstancePath3.lineTo(4.5f, 16.5f);
            pathInstancePath3.lineTo(4.5f, 17.7f);
            pathInstancePath3.lineTo(13.5f, 17.7f);
            pathInstancePath3.lineTo(13.5f, 16.5f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint6.setColor(-16777216);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(20.4353f, 15.7641f);
            pathInstancePath4.lineTo(19.5868f, 14.9155f);
            pathInstancePath4.lineTo(17.4998f, 17.0025f);
            pathInstancePath4.lineTo(17.4998f, 8.38538f);
            pathInstancePath4.lineTo(16.2998f, 8.38538f);
            pathInstancePath4.lineTo(16.2998f, 18.144f);
            pathInstancePath4.cubicTo(16.2998f, 18.5514f, 16.4445f, 18.7521f, 16.7369f, 18.856f);
            pathInstancePath4.cubicTo(17.0293f, 18.96f, 17.3499f, 18.8495f, 17.6069f, 18.5925f);
            pathInstancePath4.lineTo(20.4353f, 15.7641f);
            pathInstancePath4.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
            canvas.drawPath(pathInstancePath4, paintInstancePaint6);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
