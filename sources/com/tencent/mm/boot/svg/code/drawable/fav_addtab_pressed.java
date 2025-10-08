package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_addtab_pressed extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.2071068f, 14.207107f);
                pathInstancePath.cubicTo(2.8165824f, 13.816583f, 2.8165824f, 13.183417f, 3.2071068f, 12.792893f);
                pathInstancePath.lineTo(12.707107f, 3.2928932f);
                pathInstancePath.cubicTo(12.894643f, 3.105357f, 13.148997f, 3.0f, 13.414213f, 3.0f);
                pathInstancePath.lineTo(20.0f, 3.0f);
                pathInstancePath.cubicTo(20.552284f, 3.0f, 21.0f, 3.4477153f, 21.0f, 4.0f);
                pathInstancePath.lineTo(21.0f, 10.585787f);
                pathInstancePath.cubicTo(21.0f, 10.851003f, 20.894644f, 11.105357f, 20.707108f, 11.292893f);
                pathInstancePath.lineTo(11.207107f, 20.792892f);
                pathInstancePath.cubicTo(10.816583f, 21.183418f, 10.183417f, 21.183418f, 9.792893f, 20.792892f);
                pathInstancePath.lineTo(3.2071068f, 14.207107f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 10.0f);
                pathInstancePath.cubicTo(17.10457f, 10.0f, 18.0f, 9.104569f, 18.0f, 8.0f);
                pathInstancePath.cubicTo(18.0f, 6.8954306f, 17.10457f, 6.0f, 16.0f, 6.0f);
                pathInstancePath.cubicTo(14.895431f, 6.0f, 14.0f, 6.8954306f, 14.0f, 8.0f);
                pathInstancePath.cubicTo(14.0f, 9.104569f, 14.895431f, 10.0f, 16.0f, 10.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
