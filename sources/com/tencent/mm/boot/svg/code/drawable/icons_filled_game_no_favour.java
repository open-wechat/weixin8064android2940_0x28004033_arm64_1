package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_game_no_favour extends c {
    private final int width = 16;
    private final int height = 17;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 17;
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
            paintInstancePaint3.setColor(-2130706433);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(2.43618f, 2.02016f);
            pathInstancePath.cubicTo(2.39192f, 1.93924f, 2.27571f, 1.93924f, 2.23146f, 2.02016f);
            pathInstancePath.lineTo(1.52526f, 3.3114f);
            pathInstancePath.cubicTo(1.51455f, 3.33097f, 1.49845f, 3.34707f, 1.47888f, 3.35778f);
            pathInstancePath.lineTo(0.187638f, 4.06398f);
            pathInstancePath.cubicTo(0.106725f, 4.10823f, 0.106725f, 4.22444f, 0.187638f, 4.26869f);
            pathInstancePath.lineTo(1.47888f, 4.9749f);
            pathInstancePath.cubicTo(1.49845f, 4.9856f, 1.51455f, 5.0017f, 1.52526f, 5.02127f);
            pathInstancePath.lineTo(2.23146f, 6.31252f);
            pathInstancePath.cubicTo(2.27571f, 6.39343f, 2.39192f, 6.39343f, 2.43618f, 6.31252f);
            pathInstancePath.lineTo(3.14238f, 5.02127f);
            pathInstancePath.cubicTo(3.15308f, 5.0017f, 3.16918f, 4.9856f, 3.18876f, 4.9749f);
            pathInstancePath.lineTo(4.48f, 4.26869f);
            pathInstancePath.cubicTo(4.56091f, 4.22444f, 4.56091f, 4.10823f, 4.48f, 4.06398f);
            pathInstancePath.lineTo(3.18876f, 3.35778f);
            pathInstancePath.cubicTo(3.16918f, 3.34707f, 3.15308f, 3.33097f, 3.14238f, 3.3114f);
            pathInstancePath.lineTo(2.43618f, 2.02016f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.65071f, 2.4668f);
            pathInstancePath.cubicTo(9.56391f, 2.24262f, 9.24671f, 2.24262f, 9.1599f, 2.4668f);
            pathInstancePath.lineTo(7.57924f, 6.54916f);
            pathInstancePath.cubicTo(7.55681f, 6.60709f, 7.51461f, 6.65521f, 7.4601f, 6.68502f);
            pathInstancePath.lineTo(4.5643f, 8.26879f);
            pathInstancePath.cubicTo(4.38179f, 8.36861f, 4.38179f, 8.63073f, 4.5643f, 8.73055f);
            pathInstancePath.lineTo(7.4601f, 10.3143f);
            pathInstancePath.cubicTo(7.51461f, 10.3441f, 7.55681f, 10.3923f, 7.57924f, 10.4502f);
            pathInstancePath.lineTo(9.1599f, 14.5325f);
            pathInstancePath.cubicTo(9.24671f, 14.7567f, 9.56391f, 14.7567f, 9.65071f, 14.5325f);
            pathInstancePath.lineTo(11.2314f, 10.4502f);
            pathInstancePath.cubicTo(11.2538f, 10.3923f, 11.296f, 10.3441f, 11.3505f, 10.3143f);
            pathInstancePath.lineTo(14.2463f, 8.73055f);
            pathInstancePath.cubicTo(14.4288f, 8.63073f, 14.4288f, 8.36861f, 14.2463f, 8.26879f);
            pathInstancePath.lineTo(11.3505f, 6.68502f);
            pathInstancePath.cubicTo(11.296f, 6.65521f, 11.2538f, 6.60709f, 11.2314f, 6.54916f);
            pathInstancePath.lineTo(9.65071f, 2.4668f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
