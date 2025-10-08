package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_star_identify_enterprise extends c {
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
        paintInstancePaint3.setColor(-15432210);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(49.13859f, 8.140941f);
        pathInstancePath.lineTo(53.44235f, 18.53124f);
        pathInstancePath.lineTo(63.834362f, 22.836712f);
        pathInstancePath.cubicTo(64.912f, 23.283083f, 65.423744f, 24.518536f, 64.97737f, 25.596172f);
        pathInstancePath.lineTo(60.672184f, 35.985615f);
        pathInstancePath.lineTo(64.97737f, 46.37913f);
        pathInstancePath.cubicTo(65.423744f, 47.456768f, 64.912f, 48.692223f, 63.834362f, 49.13859f);
        pathInstancePath.lineTo(53.441765f, 53.441395f);
        pathInstancePath.lineTo(49.13859f, 63.834362f);
        pathInstancePath.cubicTo(48.692223f, 64.912f, 47.456768f, 65.423744f, 46.37913f, 64.97737f);
        pathInstancePath.lineTo(35.98739f, 60.671234f);
        pathInstancePath.lineTo(25.596172f, 64.97737f);
        pathInstancePath.cubicTo(24.518536f, 65.423744f, 23.283083f, 64.912f, 22.836712f, 63.834362f);
        pathInstancePath.lineTo(18.53161f, 53.44081f);
        pathInstancePath.lineTo(8.140941f, 49.13859f);
        pathInstancePath.cubicTo(7.063304f, 48.692223f, 6.551563f, 47.456768f, 6.9979343f, 46.37913f);
        pathInstancePath.lineTo(11.301771f, 35.98644f);
        pathInstancePath.lineTo(6.9979343f, 25.596172f);
        pathInstancePath.cubicTo(6.551563f, 24.518536f, 7.063304f, 23.283083f, 8.140941f, 22.836712f);
        pathInstancePath.lineTo(18.532192f, 18.530659f);
        pathInstancePath.lineTo(22.836712f, 8.140941f);
        pathInstancePath.cubicTo(23.283083f, 7.063304f, 24.518536f, 6.551563f, 25.596172f, 6.9979343f);
        pathInstancePath.lineTo(35.98657f, 11.300819f);
        pathInstancePath.lineTo(46.37913f, 6.9979343f);
        pathInstancePath.cubicTo(47.456768f, 6.551563f, 48.692223f, 7.063304f, 49.13859f, 8.140941f);
        pathInstancePath.close();
        pathInstancePath.moveTo(49.26826f, 25.62f);
        pathInstancePath.lineTo(32.47031f, 42.41795f);
        pathInstancePath.lineTo(24.172613f, 34.12025f);
        pathInstancePath.lineTo(21.0f, 37.292862f);
        pathInstancePath.lineTo(31.119827f, 47.42001f);
        pathInstancePath.lineTo(31.119827f, 47.42001f);
        pathInstancePath.lineTo(31.24193f, 47.53261f);
        pathInstancePath.cubicTo(31.996153f, 48.16834f, 33.124615f, 48.131176f, 33.834908f, 47.420784f);
        pathInstancePath.lineTo(33.834908f, 47.420784f);
        pathInstancePath.lineTo(52.455845f, 28.807583f);
        pathInstancePath.lineTo(49.26826f, 25.62f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
