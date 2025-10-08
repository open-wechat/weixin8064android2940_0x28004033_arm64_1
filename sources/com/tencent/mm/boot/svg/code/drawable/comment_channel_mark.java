package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class comment_channel_mark extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                paintInstancePaint3.setColor(-2130706433);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.8191f, 5.18372f);
                pathInstancePath.lineTo(12.7134f, 2.65039f);
                pathInstancePath.lineTo(11.1134f, 2.65039f);
                pathInstancePath.lineTo(10.2193f, 5.18306f);
                pathInstancePath.lineTo(8.48317f, 5.18347f);
                pathInstancePath.lineTo(7.91836f, 6.78347f);
                pathInstancePath.lineTo(9.65451f, 6.78306f);
                pathInstancePath.lineTo(7.34796f, 13.3171f);
                pathInstancePath.lineTo(8.94796f, 13.3171f);
                pathInstancePath.lineTo(9.84248f, 10.7831f);
                pathInstancePath.lineTo(11.7089f, 10.7837f);
                pathInstancePath.lineTo(12.2737f, 9.18373f);
                pathInstancePath.lineTo(10.4073f, 9.18306f);
                pathInstancePath.lineTo(11.2543f, 6.78372f);
                pathInstancePath.lineTo(13.1209f, 6.78372f);
                pathInstancePath.lineTo(13.6858f, 5.18372f);
                pathInstancePath.lineTo(11.8191f, 5.18372f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.4066f, 9.18311f);
                pathInstancePath.lineTo(8.71334f, 2.65044f);
                pathInstancePath.lineTo(7.11334f, 2.65044f);
                pathInstancePath.lineTo(6.21929f, 5.18311f);
                pathInstancePath.lineTo(4.35239f, 5.18377f);
                pathInstancePath.lineTo(3.78758f, 6.78377f);
                pathInstancePath.lineTo(5.65448f, 6.78311f);
                pathInstancePath.lineTo(4.80703f, 9.18377f);
                pathInstancePath.lineTo(2.94036f, 9.18377f);
                pathInstancePath.lineTo(2.37555f, 10.7838f);
                pathInstancePath.lineTo(4.24222f, 10.7838f);
                pathInstancePath.lineTo(3.34793f, 13.3171f);
                pathInstancePath.lineTo(4.94793f, 13.3171f);
                pathInstancePath.lineTo(5.84178f, 10.7831f);
                pathInstancePath.lineTo(7.57964f, 10.7835f);
                pathInstancePath.lineTo(8.14445f, 9.18353f);
                pathInstancePath.lineTo(6.4066f, 9.18311f);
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
