package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_collect_security extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.9993334f, 10.666333f);
        pathInstancePath.lineTo(1.3333334f, 10.666667f);
        pathInstancePath.lineTo(1.3333334f, 10.666667f);
        pathInstancePath.lineTo(1.3333334f, 9.333333f);
        pathInstancePath.cubicTo(1.3333334f, 5.819692f, 4.0515366f, 2.940921f, 7.499815f, 2.685148f);
        pathInstancePath.lineTo(7.5f, 1.8333334f);
        pathInstancePath.lineTo(7.5080557f, 1.7434577f);
        pathInstancePath.cubicTo(7.5503917f, 1.5102085f, 7.75454f, 1.3333334f, 8.0f, 1.3333334f);
        pathInstancePath.cubicTo(8.276142f, 1.3333334f, 8.5f, 1.557191f, 8.5f, 1.8333334f);
        pathInstancePath.lineTo(8.500185f, 2.685148f);
        pathInstancePath.cubicTo(11.948463f, 2.940921f, 14.666667f, 5.819692f, 14.666667f, 9.333333f);
        pathInstancePath.lineTo(14.666667f, 9.333333f);
        pathInstancePath.lineTo(14.666667f, 10.666667f);
        pathInstancePath.lineTo(8.999333f, 10.666333f);
        pathInstancePath.lineTo(9.0f, 12.666667f);
        pathInstancePath.cubicTo(9.0f, 13.771236f, 8.104569f, 14.666667f, 7.0f, 14.666667f);
        pathInstancePath.cubicTo(5.8954306f, 14.666667f, 5.0f, 13.771236f, 5.0f, 12.666667f);
        pathInstancePath.lineTo(6.0f, 12.666667f);
        pathInstancePath.cubicTo(6.0f, 13.218951f, 6.4477153f, 13.666667f, 7.0f, 13.666667f);
        pathInstancePath.cubicTo(7.5522847f, 13.666667f, 8.0f, 13.218951f, 8.0f, 12.666667f);
        pathInstancePath.lineTo(7.9993334f, 10.666333f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.0f, 3.6666667f);
        pathInstancePath.cubicTo(4.8703866f, 3.6666667f, 2.3333333f, 6.2037196f, 2.3333333f, 9.333333f);
        pathInstancePath.lineTo(2.3333333f, 9.333333f);
        pathInstancePath.lineTo(2.3333333f, 9.666667f);
        pathInstancePath.lineTo(13.666667f, 9.666667f);
        pathInstancePath.lineTo(13.666667f, 9.333333f);
        pathInstancePath.cubicTo(13.666667f, 6.2037196f, 11.129614f, 3.6666667f, 8.0f, 3.6666667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.646446f, 4.9797797f);
        pathInstancePath.lineTo(10.353554f, 5.686887f);
        pathInstancePath.lineTo(7.686887f, 8.353554f);
        pathInstancePath.cubicTo(7.4916244f, 8.548816f, 7.175042f, 8.548816f, 6.9797797f, 8.353554f);
        pathInstancePath.lineTo(6.9797797f, 8.353554f);
        pathInstancePath.lineTo(5.6464467f, 7.0202203f);
        pathInstancePath.lineTo(6.3535533f, 6.313113f);
        pathInstancePath.lineTo(7.3333335f, 7.2928934f);
        pathInstancePath.lineTo(9.646446f, 4.9797797f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
