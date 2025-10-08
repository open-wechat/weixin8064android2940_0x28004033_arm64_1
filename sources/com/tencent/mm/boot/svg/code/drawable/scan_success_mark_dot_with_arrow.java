package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class scan_success_mark_dot_with_arrow extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 40;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                paintInstancePaint4.setColor(-435699360);
                paintInstancePaint5.setColor(-419430401);
                paintInstancePaint5.setStrokeWidth(2.5f);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(20.0f, 1.25f);
                pathInstancePath.cubicTo(30.35534f, 1.25f, 38.75f, 9.64466f, 38.75f, 20.0f);
                pathInstancePath.cubicTo(38.75f, 30.35534f, 30.35534f, 38.75f, 20.0f, 38.75f);
                pathInstancePath.cubicTo(9.64466f, 38.75f, 1.25f, 30.35534f, 1.25f, 20.0f);
                pathInstancePath.cubicTo(1.25f, 9.64466f, 9.64466f, 1.25f, 20.0f, 1.25f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.drawPath(pathInstancePath, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint6.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(21.5f, 13.64f);
                pathInstancePath2.lineTo(27.156855f, 19.296854f);
                pathInstancePath2.cubicTo(27.547379f, 19.687378f, 27.547379f, 20.320543f, 27.156855f, 20.711067f);
                pathInstancePath2.lineTo(21.5f, 26.367922f);
                pathInstancePath2.lineTo(19.732233f, 24.600155f);
                pathInstancePath2.lineTo(23.081f, 21.25f);
                pathInstancePath2.lineTo(13.0f, 21.25f);
                pathInstancePath2.lineTo(13.0f, 18.75f);
                pathInstancePath2.lineTo(23.075f, 18.75f);
                pathInstancePath2.lineTo(19.732233f, 15.407767f);
                pathInstancePath2.lineTo(21.5f, 13.64f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint6);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
