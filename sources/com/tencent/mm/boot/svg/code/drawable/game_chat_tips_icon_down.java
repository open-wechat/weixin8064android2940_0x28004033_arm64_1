package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_chat_tips_icon_down extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(3.184f, 8.954f);
            pathInstancePath.lineTo(3.968f, 8.17f);
            pathInstancePath.lineTo(8.0f, 12.16f);
            pathInstancePath.lineTo(12.018f, 8.17f);
            pathInstancePath.lineTo(12.816f, 8.954f);
            pathInstancePath.lineTo(8.518f, 13.196f);
            pathInstancePath.cubicTo(8.36867f, 13.3453f, 8.19133f, 13.42f, 7.986f, 13.42f);
            pathInstancePath.cubicTo(7.79f, 13.42f, 7.622f, 13.3453f, 7.482f, 13.196f);
            pathInstancePath.lineTo(3.184f, 8.954f);
            pathInstancePath.close();
            pathInstancePath.moveTo(3.212f, 4.474f);
            pathInstancePath.lineTo(3.996f, 3.69f);
            pathInstancePath.lineTo(8.014f, 7.68f);
            pathInstancePath.lineTo(12.032f, 3.69f);
            pathInstancePath.lineTo(12.83f, 4.474f);
            pathInstancePath.lineTo(8.546f, 8.716f);
            pathInstancePath.cubicTo(8.39667f, 8.86533f, 8.21933f, 8.94f, 8.014f, 8.94f);
            pathInstancePath.cubicTo(7.80867f, 8.94f, 7.636f, 8.86533f, 7.496f, 8.716f);
            pathInstancePath.lineTo(3.212f, 4.474f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
