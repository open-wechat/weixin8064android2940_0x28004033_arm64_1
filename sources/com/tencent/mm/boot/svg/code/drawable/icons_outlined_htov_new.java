package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_htov_new extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(18.0f, 10.0f);
        pathInstancePath.cubicTo(18.552284f, 10.0f, 19.0f, 10.447716f, 19.0f, 11.0f);
        pathInstancePath.lineTo(19.0f, 19.0f);
        pathInstancePath.cubicTo(19.0f, 19.552284f, 18.552284f, 20.0f, 18.0f, 20.0f);
        pathInstancePath.lineTo(5.0f, 20.0f);
        pathInstancePath.cubicTo(4.4477153f, 20.0f, 4.0f, 19.552284f, 4.0f, 19.0f);
        pathInstancePath.lineTo(4.0f, 11.0f);
        pathInstancePath.cubicTo(4.0f, 10.447716f, 4.4477153f, 10.0f, 5.0f, 10.0f);
        pathInstancePath.lineTo(18.0f, 10.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.5f, 11.5f);
        pathInstancePath.lineTo(5.5f, 11.5f);
        pathInstancePath.lineTo(5.5f, 18.5f);
        pathInstancePath.lineTo(17.5f, 18.5f);
        pathInstancePath.lineTo(17.5f, 11.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.0f, 4.25f);
        pathInstancePath.cubicTo(19.648605f, 4.25f, 22.621082f, 7.144847f, 22.745918f, 10.763028f);
        pathInstancePath.lineTo(22.75f, 11.0f);
        pathInstancePath.lineTo(21.25f, 11.0f);
        pathInstancePath.cubicTo(21.25f, 8.172993f, 19.01555f, 5.8678684f, 16.216404f, 5.7543793f);
        pathInstancePath.lineTo(16.0f, 5.75f);
        pathInstancePath.lineTo(16.0f, 4.25f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.579505f, 2.079505f);
        pathInstancePath.lineTo(16.640165f, 3.140165f);
        pathInstancePath.lineTo(15.53f, 4.249505f);
        pathInstancePath.lineTo(16.0f, 4.25f);
        pathInstancePath.lineTo(16.0f, 5.75f);
        pathInstancePath.lineTo(15.31f, 5.749505f);
        pathInstancePath.lineTo(16.640165f, 7.079505f);
        pathInstancePath.lineTo(15.579505f, 8.140165f);
        pathInstancePath.lineTo(13.079505f, 5.640165f);
        pathInstancePath.cubicTo(12.813238f, 5.3738985f, 12.789032f, 4.957235f, 13.0068865f, 4.6636233f);
        pathInstancePath.lineTo(13.079505f, 4.579505f);
        pathInstancePath.lineTo(15.579505f, 2.079505f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
