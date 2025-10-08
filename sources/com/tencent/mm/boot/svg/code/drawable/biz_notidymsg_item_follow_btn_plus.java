package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_notidymsg_item_follow_btn_plus extends c {
    private final int width = 10;
    private final int height = 10;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 10;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(4.5835f, 4.58325f);
                pathInstancePath.lineTo(4.5835f, 1.45825f);
                pathInstancePath.lineTo(5.41683f, 1.45825f);
                pathInstancePath.lineTo(5.41683f, 4.58325f);
                pathInstancePath.lineTo(8.54183f, 4.58325f);
                pathInstancePath.lineTo(8.54183f, 5.41659f);
                pathInstancePath.lineTo(5.41683f, 5.41659f);
                pathInstancePath.lineTo(5.41683f, 8.54159f);
                pathInstancePath.lineTo(4.5835f, 8.54159f);
                pathInstancePath.lineTo(4.5835f, 5.41659f);
                pathInstancePath.lineTo(1.4585f, 5.41659f);
                pathInstancePath.lineTo(1.4585f, 4.58325f);
                pathInstancePath.lineTo(4.5835f, 4.58325f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
