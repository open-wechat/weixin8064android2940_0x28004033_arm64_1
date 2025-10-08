package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_comment_image_flow_swipe_up extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.52612f, 8.77117f);
        pathInstancePath.lineTo(3.75488f, 4.99994f);
        pathInstancePath.lineTo(4.69769f, 4.05713f);
        pathInstancePath.lineTo(7.99752f, 7.35696f);
        pathInstancePath.lineTo(11.2974f, 4.05713f);
        pathInstancePath.lineTo(12.2402f, 4.99994f);
        pathInstancePath.lineTo(8.46893f, 8.77117f);
        pathInstancePath.cubicTo(8.20858f, 9.03152f, 7.78647f, 9.03152f, 7.52612f, 8.77117f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.52612f, 12.7712f);
        pathInstancePath2.lineTo(3.75488f, 8.99994f);
        pathInstancePath2.lineTo(4.69769f, 8.05713f);
        pathInstancePath2.lineTo(7.99752f, 11.357f);
        pathInstancePath2.lineTo(11.2974f, 8.05713f);
        pathInstancePath2.lineTo(12.2402f, 8.99994f);
        pathInstancePath2.lineTo(8.46893f, 12.7712f);
        pathInstancePath2.cubicTo(8.20858f, 13.0315f, 7.78647f, 13.0315f, 7.52612f, 12.7712f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
