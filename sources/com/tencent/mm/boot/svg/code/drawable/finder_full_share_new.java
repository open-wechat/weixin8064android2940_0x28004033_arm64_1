package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_full_share_new extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(39.01172f, 8.992188f);
            pathInstancePath.cubicTo(39.80078f, 8.992188f, 40.558594f, 9.304688f, 41.121094f, 9.863281f);
            pathInstancePath.lineTo(62.63672f, 31.171875f);
            pathInstancePath.cubicTo(63.722656f, 32.25f, 63.8125f, 33.94922f, 62.90625f, 35.132812f);
            pathInstancePath.lineTo(62.63672f, 35.433594f);
            pathInstancePath.lineTo(41.121094f, 56.746094f);
            pathInstancePath.cubicTo(39.945312f, 57.910156f, 38.046875f, 57.902344f, 36.878906f, 56.726562f);
            pathInstancePath.cubicTo(36.32422f, 56.164062f, 36.01172f, 55.402344f, 36.01172f, 54.61328f);
            pathInstancePath.lineTo(36.01172f, 44.765625f);
            pathInstancePath.cubicTo(28.996094f, 45.328125f, 18.753906f, 49.472656f, 13.425781f, 62.464844f);
            pathInstancePath.cubicTo(12.542969f, 64.625f, 10.371094f, 64.60547f, 9.898438f, 61.808594f);
            pathInstancePath.cubicTo(6.160156f, 39.66797f, 18.753906f, 24.644531f, 36.01172f, 21.925781f);
            pathInstancePath.lineTo(36.01172f, 11.992188f);
            pathInstancePath.cubicTo(36.01172f, 10.335938f, 37.35547f, 8.992188f, 39.01172f, 8.992188f);
            pathInstancePath.close();
            pathInstancePath.moveTo(40.507812f, 15.589844f);
            pathInstancePath.lineTo(40.51172f, 25.773438f);
            pathInstancePath.lineTo(36.710938f, 26.371094f);
            pathInstancePath.cubicTo(23.515625f, 28.449219f, 14.644531f, 38.210938f, 13.8125f, 52.08203f);
            pathInstancePath.lineTo(13.777344f, 52.660156f);
            pathInstancePath.lineTo(13.914062f, 52.48047f);
            pathInstancePath.cubicTo(19.324219f, 45.26953f, 26.832031f, 41.23828f, 34.765625f, 40.36328f);
            pathInstancePath.lineTo(35.652344f, 40.277344f);
            pathInstancePath.lineTo(40.51172f, 39.88672f);
            pathInstancePath.lineTo(40.507812f, 51.015625f);
            pathInstancePath.lineTo(58.39453f, 33.304688f);
            pathInstancePath.close();
            pathInstancePath.moveTo(40.507812f, 15.589844f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
