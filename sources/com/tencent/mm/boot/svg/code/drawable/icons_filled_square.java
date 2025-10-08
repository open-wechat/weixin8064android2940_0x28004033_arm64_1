package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_square extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.5f, 4.5f);
        pathInstancePath.lineTo(4.5f, 19.5f);
        pathInstancePath.lineTo(19.5f, 19.5f);
        pathInstancePath.lineTo(19.5f, 4.5f);
        pathInstancePath.lineTo(4.5f, 4.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.0f, 3.0f);
        pathInstancePath.cubicTo(3.44772f, 3.0f, 3.0f, 3.44772f, 3.0f, 4.0f);
        pathInstancePath.lineTo(3.0f, 20.0f);
        pathInstancePath.cubicTo(3.0f, 20.5523f, 3.44772f, 21.0f, 4.0f, 21.0f);
        pathInstancePath.lineTo(20.0f, 21.0f);
        pathInstancePath.cubicTo(20.5523f, 21.0f, 21.0f, 20.5523f, 21.0f, 20.0f);
        pathInstancePath.lineTo(21.0f, 4.0f);
        pathInstancePath.cubicTo(21.0f, 3.44772f, 20.5523f, 3.0f, 20.0f, 3.0f);
        pathInstancePath.lineTo(4.0f, 3.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(9.27441f, 15.6315f);
        pathInstancePath2.lineTo(9.27441f, 8.29999f);
        pathInstancePath2.lineTo(7.83496f, 8.29999f);
        pathInstancePath2.cubicTo(7.5485f, 8.50767f, 7.26025f, 8.71535f, 6.97021f, 8.92303f);
        pathInstancePath2.cubicTo(6.68018f, 9.13072f, 6.39014f, 9.3384f, 6.1001f, 9.54608f);
        pathInstancePath2.lineTo(6.1001f, 10.8781f);
        pathInstancePath2.cubicTo(6.2863f, 10.7456f, 6.4707f, 10.6149f, 6.65332f, 10.486f);
        pathInstancePath2.cubicTo(6.83952f, 10.3535f, 7.02572f, 10.221f, 7.21191f, 10.0886f);
        pathInstancePath2.cubicTo(7.39811f, 9.95608f, 7.58252f, 9.82538f, 7.76514f, 9.69647f);
        pathInstancePath2.lineTo(7.83496f, 9.69647f);
        pathInstancePath2.lineTo(7.83496f, 15.6315f);
        pathInstancePath2.lineTo(9.27441f, 15.6315f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(10.9717f, 13.8537f);
        pathInstancePath3.cubicTo(10.9717f, 14.1258f, 11.063f, 14.3443f, 11.2456f, 14.509f);
        pathInstancePath3.cubicTo(11.4282f, 14.6737f, 11.6484f, 14.756f, 11.9062f, 14.756f);
        pathInstancePath3.cubicTo(12.1712f, 14.756f, 12.395f, 14.6737f, 12.5776f, 14.509f);
        pathInstancePath3.cubicTo(12.7638f, 14.3443f, 12.8569f, 14.1258f, 12.8569f, 13.8537f);
        pathInstancePath3.cubicTo(12.8569f, 13.578f, 12.7638f, 13.356f, 12.5776f, 13.1877f);
        pathInstancePath3.cubicTo(12.395f, 13.0194f, 12.1712f, 12.9352f, 11.9062f, 12.9352f);
        pathInstancePath3.cubicTo(11.6449f, 12.9352f, 11.4229f, 13.0194f, 11.2402f, 13.1877f);
        pathInstancePath3.cubicTo(11.0612f, 13.3524f, 10.9717f, 13.5744f, 10.9717f, 13.8537f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(10.9717f, 10.2497f);
        pathInstancePath3.cubicTo(10.9717f, 10.5218f, 11.063f, 10.7403f, 11.2456f, 10.905f);
        pathInstancePath3.cubicTo(11.4282f, 11.0697f, 11.6484f, 11.152f, 11.9062f, 11.152f);
        pathInstancePath3.cubicTo(12.1712f, 11.152f, 12.395f, 11.0697f, 12.5776f, 10.905f);
        pathInstancePath3.cubicTo(12.7638f, 10.7403f, 12.8569f, 10.5218f, 12.8569f, 10.2497f);
        pathInstancePath3.cubicTo(12.8569f, 9.97398f, 12.7638f, 9.75197f, 12.5776f, 9.58368f);
        pathInstancePath3.cubicTo(12.395f, 9.4118f, 12.1712f, 9.32587f, 11.9062f, 9.32587f);
        pathInstancePath3.cubicTo(11.6449f, 9.32587f, 11.4229f, 9.41001f, 11.2402f, 9.57831f);
        pathInstancePath3.cubicTo(11.0612f, 9.74302f, 10.9717f, 9.96682f, 10.9717f, 10.2497f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(17.3955f, 15.6315f);
        pathInstancePath4.lineTo(17.3955f, 8.29999f);
        pathInstancePath4.lineTo(15.9561f, 8.29999f);
        pathInstancePath4.cubicTo(15.6696f, 8.50767f, 15.3813f, 8.71535f, 15.0913f, 8.92303f);
        pathInstancePath4.cubicTo(14.8013f, 9.13072f, 14.5112f, 9.3384f, 14.2212f, 9.54608f);
        pathInstancePath4.lineTo(14.2212f, 10.8781f);
        pathInstancePath4.cubicTo(14.4074f, 10.7456f, 14.5918f, 10.6149f, 14.7744f, 10.486f);
        pathInstancePath4.cubicTo(14.9606f, 10.3535f, 15.1468f, 10.221f, 15.333f, 10.0886f);
        pathInstancePath4.cubicTo(15.5192f, 9.95608f, 15.7036f, 9.82538f, 15.8862f, 9.69647f);
        pathInstancePath4.lineTo(15.9561f, 9.69647f);
        pathInstancePath4.lineTo(15.9561f, 15.6315f);
        pathInstancePath4.lineTo(17.3955f, 15.6315f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
