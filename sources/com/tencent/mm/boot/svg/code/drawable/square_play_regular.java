package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class square_play_regular extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.158f, 8.06612f);
        pathInstancePath.lineTo(15.7978f, 11.6311f);
        pathInstancePath.cubicTo(15.9992f, 11.7584f, 16.0605f, 12.0268f, 15.9346f, 12.2305f);
        pathInstancePath.cubicTo(15.9f, 12.2865f, 15.8532f, 12.3338f, 15.7978f, 12.3688f);
        pathInstancePath.lineTo(10.158f, 15.9338f);
        pathInstancePath.cubicTo(9.9566f, 16.0611f, 9.69126f, 15.9992f, 9.56537f, 15.7955f);
        pathInstancePath.cubicTo(9.52265f, 15.7264f, 9.5f, 15.6465f, 9.5f, 15.565f);
        pathInstancePath.lineTo(9.5f, 8.43498f);
        pathInstancePath.cubicTo(9.5f, 8.19475f, 9.69255f, 8.0f, 9.93008f, 8.0f);
        pathInstancePath.cubicTo(10.0107f, 8.0f, 10.0897f, 8.02291f, 10.158f, 8.06612f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.6778f, 14.2822f);
        pathInstancePath.lineTo(14.2882f, 12.0f);
        pathInstancePath.lineTo(10.6778f, 9.71776f);
        pathInstancePath.lineTo(10.6778f, 14.2822f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.0f, 3.0f);
        pathInstancePath2.cubicTo(4.0f, 2.44772f, 4.44772f, 2.0f, 5.0f, 2.0f);
        pathInstancePath2.lineTo(19.0f, 2.0f);
        pathInstancePath2.cubicTo(19.5523f, 2.0f, 20.0f, 2.44772f, 20.0f, 3.0f);
        pathInstancePath2.lineTo(20.0f, 21.0f);
        pathInstancePath2.cubicTo(20.0f, 21.5523f, 19.5523f, 22.0f, 19.0f, 22.0f);
        pathInstancePath2.lineTo(5.0f, 22.0f);
        pathInstancePath2.cubicTo(4.44772f, 22.0f, 4.0f, 21.5523f, 4.0f, 21.0f);
        pathInstancePath2.lineTo(4.0f, 3.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(5.2f, 3.2f);
        pathInstancePath2.lineTo(5.2f, 20.8f);
        pathInstancePath2.lineTo(18.8f, 20.8f);
        pathInstancePath2.lineTo(18.8f, 3.2f);
        pathInstancePath2.lineTo(5.2f, 3.2f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
