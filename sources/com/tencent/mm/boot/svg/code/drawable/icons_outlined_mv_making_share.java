package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mv_making_share extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.5f, 4.5f);
        pathInstancePath.lineTo(13.5f, 5.7f);
        pathInstancePath.lineTo(4.7f, 5.7f);
        pathInstancePath.lineTo(4.7f, 19.3f);
        pathInstancePath.lineTo(18.3f, 19.3f);
        pathInstancePath.lineTo(18.3f, 10.5f);
        pathInstancePath.lineTo(19.5f, 10.5f);
        pathInstancePath.lineTo(19.5f, 19.5f);
        pathInstancePath.cubicTo(19.5f, 20.052284f, 19.052284f, 20.5f, 18.5f, 20.5f);
        pathInstancePath.lineTo(4.5f, 20.5f);
        pathInstancePath.cubicTo(3.9477153f, 20.5f, 3.5f, 20.052284f, 3.5f, 19.5f);
        pathInstancePath.lineTo(3.5f, 5.5f);
        pathInstancePath.cubicTo(3.5f, 4.9477153f, 3.9477153f, 4.5f, 4.5f, 4.5f);
        pathInstancePath.lineTo(13.5f, 4.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.885072f, 9.5f);
        pathInstancePath.cubicTo(9.952085f, 9.5f, 10.017937f, 9.5187235f, 10.07612f, 9.554318f);
        pathInstancePath.lineTo(10.07612f, 9.554318f);
        pathInstancePath.lineTo(14.305912f, 12.14202f);
        pathInstancePath.lineTo(14.34122f, 12.166408f);
        pathInstancePath.cubicTo(14.49836f, 12.2883215f, 14.547677f, 12.519997f, 14.449199f, 12.704505f);
        pathInstancePath.cubicTo(14.415085f, 12.768418f, 14.36561f, 12.821387f, 14.305912f, 12.857909f);
        pathInstancePath.lineTo(14.305912f, 12.857909f);
        pathInstancePath.lineTo(10.07612f, 15.445611f);
        pathInstancePath.lineTo(10.038569f, 15.465797f);
        pathInstancePath.cubicTo(9.860685f, 15.548844f, 9.649215f, 15.476714f, 9.550735f, 15.292206f);
        pathInstancePath.cubicTo(9.5174885f, 15.229914f, 9.5f, 15.159411f, 9.5f, 15.0876665f);
        pathInstancePath.lineTo(9.5f, 15.0876665f);
        pathInstancePath.lineTo(9.5f, 9.912263f);
        pathInstancePath.lineTo(9.501988f, 9.870111f);
        pathInstancePath.cubicTo(9.521708f, 9.662226f, 9.685694f, 9.5f, 9.885072f, 9.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.5f, 1.5f);
        pathInstancePath.lineTo(19.499f, 4.499f);
        pathInstancePath.lineTo(22.5f, 4.5f);
        pathInstancePath.lineTo(22.5f, 5.7f);
        pathInstancePath.lineTo(19.499f, 5.699f);
        pathInstancePath.lineTo(19.5f, 8.7f);
        pathInstancePath.lineTo(18.3f, 8.7f);
        pathInstancePath.lineTo(18.299f, 5.699f);
        pathInstancePath.lineTo(15.3f, 5.7f);
        pathInstancePath.lineTo(15.3f, 4.5f);
        pathInstancePath.lineTo(18.299f, 4.499f);
        pathInstancePath.lineTo(18.3f, 1.5f);
        pathInstancePath.lineTo(19.5f, 1.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
