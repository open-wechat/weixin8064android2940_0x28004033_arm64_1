package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_chat_tips_icon_up extends c {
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.816f, 11.328f);
        pathInstancePath.lineTo(12.032f, 12.112f);
        pathInstancePath.lineTo(8.0f, 8.122f);
        pathInstancePath.lineTo(3.982f, 12.112f);
        pathInstancePath.lineTo(3.184f, 11.328f);
        pathInstancePath.lineTo(7.482f, 7.086f);
        pathInstancePath.cubicTo(7.63133f, 6.93667f, 7.804f, 6.862f, 8.0f, 6.862f);
        pathInstancePath.cubicTo(8.20533f, 6.862f, 8.378f, 6.93667f, 8.518f, 7.086f);
        pathInstancePath.lineTo(12.816f, 11.328f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.816f, 6.764f);
        pathInstancePath.lineTo(12.032f, 7.548f);
        pathInstancePath.lineTo(8.014f, 3.558f);
        pathInstancePath.lineTo(3.996f, 7.548f);
        pathInstancePath.lineTo(3.198f, 6.764f);
        pathInstancePath.lineTo(7.482f, 2.522f);
        pathInstancePath.cubicTo(7.63133f, 2.37267f, 7.80867f, 2.298f, 8.014f, 2.298f);
        pathInstancePath.cubicTo(8.21933f, 2.298f, 8.392f, 2.37267f, 8.532f, 2.522f);
        pathInstancePath.lineTo(12.816f, 6.764f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
