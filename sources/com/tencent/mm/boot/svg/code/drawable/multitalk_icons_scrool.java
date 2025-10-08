package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class multitalk_icons_scrool extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(17.25f, 13.5f);
        pathInstancePath.lineTo(17.25064f, 18.628893f);
        pathInstancePath.lineTo(19.68198f, 16.1967f);
        pathInstancePath.lineTo(20.742641f, 17.257359f);
        pathInstancePath.lineTo(17.56064f, 20.438892f);
        pathInstancePath.lineTo(17.56066f, 20.43934f);
        pathInstancePath.lineTo(16.853554f, 21.146446f);
        pathInstancePath.cubicTo(16.65829f, 21.34171f, 16.34171f, 21.34171f, 16.146446f, 21.146446f);
        pathInstancePath.lineTo(16.146446f, 21.146446f);
        pathInstancePath.lineTo(12.2573595f, 17.257359f);
        pathInstancePath.lineTo(13.31802f, 16.1967f);
        pathInstancePath.lineTo(15.750641f, 18.628893f);
        pathInstancePath.lineTo(15.75f, 13.5f);
        pathInstancePath.lineTo(17.25f, 13.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.25f, 15.0f);
        pathInstancePath.lineTo(8.25f, 16.5f);
        pathInstancePath.lineTo(6.75f, 16.5f);
        pathInstancePath.lineTo(6.75f, 15.0f);
        pathInstancePath.lineTo(8.25f, 15.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.25f, 12.0f);
        pathInstancePath.lineTo(8.25f, 13.5f);
        pathInstancePath.lineTo(6.75f, 13.5f);
        pathInstancePath.lineTo(6.75f, 12.0f);
        pathInstancePath.lineTo(8.25f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.25f, 10.5f);
        pathInstancePath.lineTo(17.25f, 12.0f);
        pathInstancePath.lineTo(15.75f, 12.0f);
        pathInstancePath.lineTo(15.75f, 10.5f);
        pathInstancePath.lineTo(17.25f, 10.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.8535533f, 2.8535533f);
        pathInstancePath.lineTo(11.7426405f, 6.7426405f);
        pathInstancePath.lineTo(10.68198f, 7.803301f);
        pathInstancePath.lineTo(8.250641f, 5.3711066f);
        pathInstancePath.lineTo(8.25f, 10.5f);
        pathInstancePath.lineTo(6.75f, 10.5f);
        pathInstancePath.lineTo(6.750641f, 5.3711066f);
        pathInstancePath.lineTo(4.3180194f, 7.803301f);
        pathInstancePath.lineTo(3.2573593f, 6.7426405f);
        pathInstancePath.lineTo(7.1464467f, 2.8535533f);
        pathInstancePath.cubicTo(7.3417087f, 2.6582913f, 7.6582913f, 2.6582913f, 7.8535533f, 2.8535533f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.25f, 7.5f);
        pathInstancePath.lineTo(17.25f, 9.0f);
        pathInstancePath.lineTo(15.75f, 9.0f);
        pathInstancePath.lineTo(15.75f, 7.5f);
        pathInstancePath.lineTo(17.25f, 7.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
