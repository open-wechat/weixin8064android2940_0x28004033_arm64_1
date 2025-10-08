package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_profile_publish_pic_icon extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(1.99445f, 2.66663f);
                pathInstancePath.lineTo(14.0054f, 2.66663f);
                pathInstancePath.cubicTo(14.363f, 2.66663f, 14.6666f, 2.98738f, 14.6666f, 3.38306f);
                pathInstancePath.lineTo(14.6666f, 12.6169f);
                pathInstancePath.cubicTo(14.6666f, 13.0141f, 14.3706f, 13.3333f, 14.0054f, 13.3333f);
                pathInstancePath.lineTo(1.99445f, 13.3333f);
                pathInstancePath.cubicTo(1.63679f, 13.3333f, 1.33325f, 13.0125f, 1.33325f, 12.6169f);
                pathInstancePath.lineTo(1.33325f, 3.38306f);
                pathInstancePath.cubicTo(1.33325f, 2.98586f, 1.62928f, 2.66663f, 1.99445f, 2.66663f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.3333f, 9.1209f);
                pathInstancePath.lineTo(12.1702f, 8.06335f);
                pathInstancePath.cubicTo(11.8711f, 7.79491f, 11.3808f, 7.78958f, 11.0727f, 8.05162f);
                pathInstancePath.lineTo(9.5512f, 9.34544f);
                pathInstancePath.lineTo(6.56692f, 6.72335f);
                pathInstancePath.cubicTo(6.26967f, 6.46218f, 5.77445f, 6.45008f, 5.46608f, 6.69946f);
                pathInstancePath.lineTo(2.66659f, 8.96346f);
                pathInstancePath.lineTo(2.66659f, 3.99996f);
                pathInstancePath.lineTo(13.3333f, 3.99996f);
                pathInstancePath.lineTo(13.3333f, 9.1209f);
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
