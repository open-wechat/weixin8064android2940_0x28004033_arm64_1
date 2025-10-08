package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ting_file_voice_icon_light extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        paintInstancePaint3.setColor(-855310);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(35.0f, 38.6667f);
        pathInstancePath.cubicTo(35.0f, 39.403f, 34.403f, 40.0f, 33.6667f, 40.0f);
        pathInstancePath.lineTo(6.33333f, 40.0f);
        pathInstancePath.cubicTo(5.59695f, 40.0f, 5.0f, 39.403f, 5.0f, 38.6667f);
        pathInstancePath.lineTo(5.0f, 1.33333f);
        pathInstancePath.cubicTo(5.0f, 0.596954f, 5.59695f, 0.0f, 6.33333f, 0.0f);
        pathInstancePath.lineTo(25.0f, 0.0f);
        pathInstancePath.lineTo(35.0f, 10.0f);
        pathInstancePath.lineTo(35.0f, 38.6667f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(1275068416);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(21.792f, 31.1779f);
        pathInstancePath2.cubicTo(21.5377f, 31.5476f, 21.626f, 32.0633f, 22.0081f, 32.2986f);
        pathInstancePath2.lineTo(22.0081f, 32.2986f);
        pathInstancePath2.cubicTo(22.3328f, 32.4986f, 22.7581f, 32.4234f, 22.9769f, 32.111f);
        pathInstancePath2.cubicTo(24.4149f, 30.0579f, 25.2502f, 27.625f, 25.2502f, 25.0f);
        pathInstancePath2.cubicTo(25.2502f, 22.375f, 24.4149f, 19.9421f, 22.9769f, 17.8891f);
        pathInstancePath2.cubicTo(22.7581f, 17.5767f, 22.3329f, 17.5015f, 22.0081f, 17.7015f);
        pathInstancePath2.lineTo(22.0081f, 17.7015f);
        pathInstancePath2.cubicTo(21.626f, 17.9368f, 21.5377f, 18.4525f, 21.792f, 18.8222f);
        pathInstancePath2.cubicTo(23.0371f, 20.6321f, 23.7502f, 22.7511f, 23.7502f, 25.0f);
        pathInstancePath2.cubicTo(23.7502f, 27.2489f, 23.0371f, 29.368f, 21.792f, 31.1779f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(1275068416);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(18.9263f, 30.4007f);
        pathInstancePath3.cubicTo(19.2504f, 30.6003f, 19.6756f, 30.5255f, 19.8885f, 30.21f);
        pathInstancePath3.cubicTo(20.9092f, 28.6976f, 21.5002f, 26.9189f, 21.5002f, 25.0f);
        pathInstancePath3.cubicTo(21.5002f, 23.0811f, 20.9092f, 21.3024f, 19.8886f, 19.7901f);
        pathInstancePath3.cubicTo(19.6757f, 19.4746f, 19.2505f, 19.3997f, 18.9263f, 19.5993f);
        pathInstancePath3.lineTo(18.9263f, 19.5993f);
        pathInstancePath3.cubicTo(18.5441f, 19.8347f, 18.4576f, 20.3508f, 18.7031f, 20.7266f);
        pathInstancePath3.cubicTo(19.5304f, 21.993f, 20.0002f, 23.4561f, 20.0002f, 25.0f);
        pathInstancePath3.cubicTo(20.0002f, 26.5439f, 19.5303f, 28.007f, 18.703f, 29.2734f);
        pathInstancePath3.cubicTo(18.4575f, 29.6492f, 18.544f, 30.1653f, 18.9263f, 30.4007f);
        pathInstancePath3.lineTo(18.9263f, 30.4007f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(1275068416);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(15.8458f, 28.5037f);
        pathInstancePath4.cubicTo(16.1685f, 28.7024f, 16.5935f, 28.6283f, 16.7945f, 28.3069f);
        pathInstancePath4.cubicTo(17.4012f, 27.3371f, 17.7502f, 26.2125f, 17.7502f, 25.0f);
        pathInstancePath4.cubicTo(17.7502f, 23.7876f, 17.4012f, 22.663f, 16.7945f, 21.6932f);
        pathInstancePath4.cubicTo(16.5935f, 21.3718f, 16.1686f, 21.2977f, 15.8458f, 21.4964f);
        pathInstancePath4.lineTo(15.8458f, 21.4964f);
        pathInstancePath4.cubicTo(15.4633f, 21.732f, 15.3811f, 22.2496f, 15.6057f, 22.6386f);
        pathInstancePath4.cubicTo(16.0195f, 23.3554f, 16.2502f, 24.1605f, 16.2502f, 25.0f);
        pathInstancePath4.cubicTo(16.2502f, 25.8396f, 16.0195f, 26.6447f, 15.6057f, 27.3615f);
        pathInstancePath4.cubicTo(15.3811f, 27.7505f, 15.4633f, 28.2681f, 15.8458f, 28.5037f);
        pathInstancePath4.lineTo(15.8458f, 28.5037f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(35.0f, 10.0f);
        pathInstancePath5.lineTo(26.3333f, 10.0f);
        pathInstancePath5.cubicTo(25.597f, 10.0f, 25.0f, 9.40305f, 25.0f, 8.66667f);
        pathInstancePath5.lineTo(25.0f, 0.0f);
        pathInstancePath5.lineTo(35.0f, 10.0f);
        pathInstancePath5.close();
        canvas.saveLayerAlpha(null, 25, 31);
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint7, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
