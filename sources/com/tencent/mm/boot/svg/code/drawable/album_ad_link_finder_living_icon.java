package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_ad_link_finder_living_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(11.6673f, 8.00004f);
        pathInstancePath.cubicTo(11.6673f, 5.975f, 10.0257f, 4.33337f, 8.00065f, 4.33337f);
        pathInstancePath.cubicTo(5.97561f, 4.33337f, 4.33398f, 5.975f, 4.33398f, 8.00004f);
        pathInstancePath.cubicTo(4.33398f, 10.0251f, 5.97561f, 11.6667f, 8.00065f, 11.6667f);
        pathInstancePath.cubicTo(10.0257f, 11.6667f, 11.6673f, 10.0251f, 11.6673f, 8.00004f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.6673f, 8.00004f);
        pathInstancePath2.cubicTo(14.6673f, 11.6819f, 11.6825f, 14.6667f, 8.00065f, 14.6667f);
        pathInstancePath2.cubicTo(4.31875f, 14.6667f, 1.33398f, 11.6819f, 1.33398f, 8.00004f);
        pathInstancePath2.cubicTo(1.33398f, 4.31814f, 4.31875f, 1.33337f, 8.00065f, 1.33337f);
        pathInstancePath2.cubicTo(11.6825f, 1.33337f, 14.6673f, 4.31814f, 14.6673f, 8.00004f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.334f, 8.00004f);
        pathInstancePath2.cubicTo(13.334f, 10.9456f, 10.9462f, 13.3334f, 8.00065f, 13.3334f);
        pathInstancePath2.cubicTo(5.05513f, 13.3334f, 2.66732f, 10.9456f, 2.66732f, 8.00004f);
        pathInstancePath2.cubicTo(2.66732f, 5.05452f, 5.05513f, 2.66671f, 8.00065f, 2.66671f);
        pathInstancePath2.cubicTo(10.9462f, 2.66671f, 13.334f, 5.05452f, 13.334f, 8.00004f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
