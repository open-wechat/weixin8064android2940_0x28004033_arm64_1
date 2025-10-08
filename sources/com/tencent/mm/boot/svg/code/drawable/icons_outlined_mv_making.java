package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mv_making extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 3.5f);
        pathInstancePath.lineTo(12.0f, 6.0f);
        pathInstancePath.cubicTo(12.0f, 6.512836f, 12.38604f, 6.9355073f, 12.883379f, 6.9932723f);
        pathInstancePath.lineTo(13.0f, 7.0f);
        pathInstancePath.lineTo(16.0f, 7.0f);
        pathInstancePath.lineTo(16.0f, 10.0f);
        pathInstancePath.cubicTo(16.0f, 10.5128355f, 16.38604f, 10.935507f, 16.883379f, 10.993272f);
        pathInstancePath.lineTo(17.0f, 11.0f);
        pathInstancePath.lineTo(19.5f, 11.0f);
        pathInstancePath.lineTo(19.5f, 17.5f);
        pathInstancePath.cubicTo(19.5f, 19.156855f, 18.156855f, 20.5f, 16.5f, 20.5f);
        pathInstancePath.lineTo(5.5f, 20.5f);
        pathInstancePath.cubicTo(3.8431458f, 20.5f, 2.5f, 19.156855f, 2.5f, 17.5f);
        pathInstancePath.lineTo(2.5f, 6.5f);
        pathInstancePath.cubicTo(2.5f, 4.843146f, 3.8431458f, 3.5f, 5.5f, 3.5f);
        pathInstancePath.lineTo(12.0f, 3.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.034748f, 9.094733f);
        pathInstancePath.cubicTo(8.784943f, 9.094733f, 8.579478f, 9.284584f, 8.554771f, 9.527872f);
        pathInstancePath.lineTo(8.55228f, 9.577202f);
        pathInstancePath.lineTo(8.55228f, 15.633935f);
        pathInstancePath.cubicTo(8.55228f, 15.717897f, 8.574191f, 15.800406f, 8.615849f, 15.873306f);
        pathInstancePath.cubicTo(8.739236f, 16.089235f, 9.004194f, 16.173649f, 9.227072f, 16.07646f);
        pathInstancePath.lineTo(9.274119f, 16.052835f);
        pathInstancePath.lineTo(14.573762f, 13.024468f);
        pathInstancePath.cubicTo(14.64856f, 12.981727f, 14.710548f, 12.919737f, 14.75329f, 12.844939f);
        pathInstancePath.cubicTo(14.8766775f, 12.629011f, 14.814886f, 12.357883f, 14.618001f, 12.215209f);
        pathInstancePath.lineTo(14.573762f, 12.186668f);
        pathInstancePath.lineTo(9.274119f, 9.158301f);
        pathInstancePath.cubicTo(9.20122f, 9.116645f, 9.1187105f, 9.094733f, 9.034748f, 9.094733f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.947279f, 0.5f);
        pathInstancePath.cubicTo(19.16529f, 0.5f, 19.342026f, 0.67673415f, 19.342026f, 0.8947468f);
        pathInstancePath.lineTo(19.341894f, 3.6579742f);
        pathInstancePath.lineTo(22.105253f, 3.6579742f);
        pathInstancePath.cubicTo(22.323265f, 3.6579742f, 22.5f, 3.8347085f, 22.5f, 4.052721f);
        pathInstancePath.lineTo(22.5f, 5.3685436f);
        pathInstancePath.cubicTo(22.5f, 5.5865564f, 22.323265f, 5.7632904f, 22.105253f, 5.7632904f);
        pathInstancePath.lineTo(19.341894f, 5.763159f);
        pathInstancePath.lineTo(19.342026f, 8.526518f);
        pathInstancePath.cubicTo(19.342026f, 8.744531f, 19.16529f, 8.921265f, 18.947279f, 8.921265f);
        pathInstancePath.lineTo(17.631456f, 8.921265f);
        pathInstancePath.cubicTo(17.413445f, 8.921265f, 17.23671f, 8.744531f, 17.23671f, 8.526518f);
        pathInstancePath.lineTo(17.236315f, 5.763159f);
        pathInstancePath.lineTo(14.473482f, 5.7632904f);
        pathInstancePath.cubicTo(14.255469f, 5.7632904f, 14.078735f, 5.5865564f, 14.078735f, 5.3685436f);
        pathInstancePath.lineTo(14.078735f, 4.052721f);
        pathInstancePath.cubicTo(14.078735f, 3.8347085f, 14.255469f, 3.6579742f, 14.473482f, 3.6579742f);
        pathInstancePath.lineTo(17.236315f, 3.6579742f);
        pathInstancePath.lineTo(17.23671f, 0.8947468f);
        pathInstancePath.cubicTo(17.23671f, 0.67673415f, 17.413445f, 0.5f, 17.631456f, 0.5f);
        pathInstancePath.lineTo(18.947279f, 0.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
