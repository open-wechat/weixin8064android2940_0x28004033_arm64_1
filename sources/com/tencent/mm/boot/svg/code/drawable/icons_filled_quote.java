package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_quote extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 6.0f);
                pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
                pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
                pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
                pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(30.689013f, 24.0f);
                pathInstancePath.cubicTo(25.153582f, 26.820965f, 22.424442f, 31.386164f, 22.50159f, 37.6956f);
                pathInstancePath.lineTo(22.50159f, 37.6956f);
                pathInstancePath.lineTo(22.50159f, 48.0f);
                pathInstancePath.lineTo(32.805992f, 48.0f);
                pathInstancePath.lineTo(32.805992f, 37.6956f);
                pathInstancePath.lineTo(27.652996f, 37.6956f);
                pathInstancePath.cubicTo(27.652996f, 33.263943f, 29.370663f, 30.041195f, 32.805992f, 28.027359f);
                pathInstancePath.cubicTo(31.394672f, 25.342453f, 30.689013f, 24.0f, 30.689013f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(47.36901f, 24.0f);
                pathInstancePath.cubicTo(41.833584f, 26.820965f, 39.104443f, 31.386164f, 39.18159f, 37.6956f);
                pathInstancePath.lineTo(39.18159f, 37.6956f);
                pathInstancePath.lineTo(39.18159f, 48.0f);
                pathInstancePath.lineTo(49.485992f, 48.0f);
                pathInstancePath.lineTo(49.485992f, 37.6956f);
                pathInstancePath.lineTo(44.332996f, 37.6956f);
                pathInstancePath.cubicTo(44.332996f, 33.263943f, 46.050663f, 30.041195f, 49.485992f, 28.027359f);
                pathInstancePath.cubicTo(48.074673f, 25.342453f, 47.36901f, 24.0f, 47.36901f, 24.0f);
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
