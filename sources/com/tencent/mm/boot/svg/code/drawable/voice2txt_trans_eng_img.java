package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice2txt_trans_eng_img extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.3333335f, 4.0f);
        pathInstancePath.lineTo(26.666666f, 4.0f);
        pathInstancePath.cubicTo(27.403046f, 4.0f, 28.0f, 4.596954f, 28.0f, 5.3333335f);
        pathInstancePath.lineTo(28.0f, 26.666666f);
        pathInstancePath.cubicTo(28.0f, 27.403046f, 27.403046f, 28.0f, 26.666666f, 28.0f);
        pathInstancePath.lineTo(5.3333335f, 28.0f);
        pathInstancePath.cubicTo(4.596954f, 28.0f, 4.0f, 27.403046f, 4.0f, 26.666666f);
        pathInstancePath.lineTo(4.0f, 5.3333335f);
        pathInstancePath.cubicTo(4.0f, 4.596954f, 4.596954f, 4.0f, 5.3333335f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.0f, 10.666667f);
        pathInstancePath.lineTo(8.0f, 21.495667f);
        pathInstancePath.lineTo(16.038334f, 21.495667f);
        pathInstancePath.lineTo(16.038334f, 20.085167f);
        pathInstancePath.lineTo(9.653167f, 20.085167f);
        pathInstancePath.lineTo(9.653167f, 16.642334f);
        pathInstancePath.lineTo(15.4165f, 16.642334f);
        pathInstancePath.lineTo(15.4165f, 15.231833f);
        pathInstancePath.lineTo(9.653167f, 15.231833f);
        pathInstancePath.lineTo(9.653167f, 12.077167f);
        pathInstancePath.lineTo(15.7805f, 12.077167f);
        pathInstancePath.lineTo(15.7805f, 10.666667f);
        pathInstancePath.lineTo(8.0f, 10.666667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.543833f, 13.442166f);
        pathInstancePath.cubicTo(21.0585f, 13.442166f, 20.618668f, 13.533167f, 20.224333f, 13.7455f);
        pathInstancePath.cubicTo(19.83f, 13.942667f, 19.481167f, 14.230833f, 19.177834f, 14.625167f);
        pathInstancePath.lineTo(19.177834f, 13.6545f);
        pathInstancePath.lineTo(17.570168f, 13.6545f);
        pathInstancePath.lineTo(17.570168f, 21.495667f);
        pathInstancePath.lineTo(19.177834f, 21.495667f);
        pathInstancePath.lineTo(19.177834f, 16.778833f);
        pathInstancePath.cubicTo(19.2385f, 16.141832f, 19.466f, 15.641334f, 19.83f, 15.277333f);
        pathInstancePath.cubicTo(20.163666f, 14.943666f, 20.573166f, 14.792f, 21.028166f, 14.792f);
        pathInstancePath.cubicTo(22.2415f, 14.792f, 22.863333f, 15.459333f, 22.863333f, 16.794f);
        pathInstancePath.lineTo(22.863333f, 21.495667f);
        pathInstancePath.lineTo(24.471f, 21.495667f);
        pathInstancePath.lineTo(24.471f, 16.6575f);
        pathInstancePath.cubicTo(24.471f, 14.503834f, 23.485167f, 13.442166f, 21.543833f, 13.442166f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
