package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_forward_pressed extends c {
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
        pathInstancePath.moveTo(12.75f, 4.3664327f);
        pathInstancePath.lineTo(12.75f, 7.0f);
        pathInstancePath.lineTo(19.001043f, 7.0f);
        pathInstancePath.cubicTo(19.550869f, 7.0f, 20.0f, 7.4458385f, 20.0f, 7.9958086f);
        pathInstancePath.lineTo(20.0f, 21.004192f);
        pathInstancePath.cubicTo(20.0f, 21.55108f, 19.554161f, 22.0f, 19.004192f, 22.0f);
        pathInstancePath.lineTo(4.9958086f, 22.0f);
        pathInstancePath.cubicTo(4.4489202f, 22.0f, 4.0f, 21.554161f, 4.0f, 21.004192f);
        pathInstancePath.lineTo(4.0f, 7.9958086f);
        pathInstancePath.cubicTo(4.0f, 7.4489202f, 4.447248f, 7.0f, 4.9989567f, 7.0f);
        pathInstancePath.lineTo(11.25f, 7.0f);
        pathInstancePath.lineTo(11.25f, 4.376435f);
        pathInstancePath.lineTo(9.5305f, 6.0961943f);
        pathInstancePath.lineTo(8.47f, 5.035534f);
        pathInstancePath.lineTo(11.29784f, 2.2070534f);
        pathInstancePath.cubicTo(11.688335f, 1.8164996f, 12.3215f, 1.8164518f, 12.712053f, 2.2069466f);
        pathInstancePath.cubicTo(12.71209f, 2.2069821f, 12.712125f, 2.207018f, 12.71216f, 2.2070534f);
        pathInstancePath.lineTo(12.712053f, 2.2071602f);
        pathInstancePath.lineTo(15.54f, 5.035534f);
        pathInstancePath.lineTo(14.479501f, 6.0961943f);
        pathInstancePath.lineTo(12.75f, 4.3664327f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.25f, 7.0f);
        pathInstancePath.lineTo(11.25f, 13.5f);
        pathInstancePath.lineTo(12.75f, 13.5f);
        pathInstancePath.lineTo(12.75f, 7.0f);
        pathInstancePath.lineTo(11.25f, 7.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
