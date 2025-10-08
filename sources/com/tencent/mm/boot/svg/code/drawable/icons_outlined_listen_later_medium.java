package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_listen_later_medium extends c {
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
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(6.8501f, 2.59998f);
                pathInstancePath.lineTo(4.8501f, 2.59998f);
                pathInstancePath.lineTo(4.8501f, 5.24997f);
                pathInstancePath.lineTo(2.2f, 5.24997f);
                pathInstancePath.lineTo(2.2f, 7.24996f);
                pathInstancePath.lineTo(4.8501f, 7.24996f);
                pathInstancePath.lineTo(4.8501f, 9.89997f);
                pathInstancePath.lineTo(6.8501f, 9.89997f);
                pathInstancePath.lineTo(6.8501f, 7.24996f);
                pathInstancePath.lineTo(9.5f, 7.24996f);
                pathInstancePath.lineTo(9.5f, 5.24997f);
                pathInstancePath.lineTo(6.8501f, 5.24997f);
                pathInstancePath.lineTo(6.8501f, 2.59998f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(21.4002f, 5.24997f);
                pathInstancePath2.lineTo(10.9998f, 5.24997f);
                pathInstancePath2.lineTo(10.9998f, 7.24996f);
                pathInstancePath2.lineTo(21.4002f, 7.24996f);
                pathInstancePath2.lineTo(21.4002f, 5.24997f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-16777216);
                paintInstancePaint5.setColor(-16777216);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(21.3f, 11.45f);
                pathInstancePath3.lineTo(4.5f, 11.45f);
                pathInstancePath3.lineTo(4.5f, 13.45f);
                pathInstancePath3.lineTo(21.3f, 13.45f);
                pathInstancePath3.lineTo(21.3f, 11.45f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint6.setColor(-16777216);
                paintInstancePaint6.setColor(-16777216);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(21.4002f, 17.45f);
                pathInstancePath4.lineTo(4.60019f, 17.45f);
                pathInstancePath4.lineTo(4.60019f, 19.45f);
                pathInstancePath4.lineTo(21.4002f, 19.45f);
                pathInstancePath4.lineTo(21.4002f, 17.45f);
                pathInstancePath4.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
                canvas.drawPath(pathInstancePath4, paintInstancePaint6);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
