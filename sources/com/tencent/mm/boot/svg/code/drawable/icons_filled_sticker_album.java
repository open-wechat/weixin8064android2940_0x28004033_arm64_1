package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_sticker_album extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(62.4f, 6.0f);
        pathInstancePath.cubicTo(64.38822f, 6.0f, 66.0f, 7.611775f, 66.0f, 9.6f);
        pathInstancePath.lineTo(66.0f, 62.4f);
        pathInstancePath.cubicTo(66.0f, 64.38822f, 64.38822f, 66.0f, 62.4f, 66.0f);
        pathInstancePath.lineTo(9.6f, 66.0f);
        pathInstancePath.cubicTo(7.611775f, 66.0f, 6.0f, 64.38822f, 6.0f, 62.4f);
        pathInstancePath.lineTo(6.0f, 9.6f);
        pathInstancePath.cubicTo(6.0f, 7.611775f, 7.611775f, 6.0f, 9.6f, 6.0f);
        pathInstancePath.lineTo(62.4f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 15.0f);
        pathInstancePath.cubicTo(24.40202f, 15.0f, 15.0f, 24.40202f, 15.0f, 36.0f);
        pathInstancePath.cubicTo(15.0f, 47.59798f, 24.40202f, 57.0f, 36.0f, 57.0f);
        pathInstancePath.cubicTo(47.59798f, 57.0f, 57.0f, 47.59798f, 57.0f, 36.0f);
        pathInstancePath.cubicTo(57.0f, 24.40202f, 47.59798f, 15.0f, 36.0f, 15.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(47.502914f, 38.1f);
        pathInstancePath.cubicTo(46.972424f, 43.986824f, 42.024944f, 48.6f, 36.0f, 48.6f);
        pathInstancePath.cubicTo(29.975056f, 48.6f, 25.027575f, 43.986824f, 24.497086f, 38.1f);
        pathInstancePath.lineTo(24.497086f, 38.1f);
        pathInstancePath.close();
        pathInstancePath.moveTo(28.65f, 26.55f);
        pathInstancePath.cubicTo(30.389696f, 26.55f, 31.8f, 27.960302f, 31.8f, 29.7f);
        pathInstancePath.cubicTo(31.8f, 31.439697f, 30.389696f, 32.85f, 28.65f, 32.85f);
        pathInstancePath.cubicTo(26.910303f, 32.85f, 25.5f, 31.439697f, 25.5f, 29.7f);
        pathInstancePath.cubicTo(25.5f, 27.960302f, 26.910303f, 26.55f, 28.65f, 26.55f);
        pathInstancePath.close();
        pathInstancePath.moveTo(43.35f, 26.55f);
        pathInstancePath.cubicTo(45.0897f, 26.55f, 46.5f, 27.960302f, 46.5f, 29.7f);
        pathInstancePath.cubicTo(46.5f, 31.439697f, 45.0897f, 32.85f, 43.35f, 32.85f);
        pathInstancePath.cubicTo(41.610302f, 32.85f, 40.2f, 31.439697f, 40.2f, 29.7f);
        pathInstancePath.cubicTo(40.2f, 27.960302f, 41.610302f, 26.55f, 43.35f, 26.55f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
