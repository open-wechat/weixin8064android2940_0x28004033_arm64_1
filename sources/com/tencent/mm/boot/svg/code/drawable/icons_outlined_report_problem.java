package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_report_problem extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(35.995144f, 13.200261f);
            pathInstancePath.lineTo(9.23486f, 59.562687f);
            pathInstancePath.lineTo(62.764397f, 59.5582f);
            pathInstancePath.lineTo(35.995144f, 13.200261f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.195969f, 63.162773f);
            pathInstancePath.cubicTo(6.539114f, 63.16291f, 5.1958556f, 61.819878f, 5.195717f, 60.163025f);
            pathInstancePath.cubicTo(5.195673f, 59.636444f, 5.334232f, 59.11913f, 5.597469f, 58.66307f);
            pathInstancePath.lineTo(33.396782f, 10.500515f);
            pathInstancePath.cubicTo(34.225044f, 9.065542f, 36.05976f, 8.573707f, 37.49473f, 9.40197f);
            pathInstancePath.cubicTo(37.950855f, 9.665244f, 38.32964f, 10.043954f, 38.593f, 10.50003f);
            pathInstancePath.lineTo(66.401634f, 58.657925f);
            pathInstancePath.cubicTo(67.23016f, 60.092743f, 66.73867f, 61.927547f, 65.303856f, 62.75608f);
            pathInstancePath.cubicTo(64.847824f, 63.019413f, 64.33051f, 63.15807f, 63.803913f, 63.15811f);
            pathInstancePath.lineTo(8.195969f, 63.162773f);
            pathInstancePath.close();
            pathInstancePath.moveTo(34.117676f, 29.862305f);
            pathInstancePath.lineTo(37.882324f, 29.862305f);
            pathInstancePath.lineTo(37.589355f, 44.027344f);
            pathInstancePath.lineTo(34.410645f, 44.027344f);
            pathInstancePath.lineTo(34.117676f, 29.862305f);
            pathInstancePath.close();
            pathInstancePath.moveTo(35.992676f, 51.29297f);
            pathInstancePath.cubicTo(34.806152f, 51.29297f, 33.868652f, 50.370117f, 33.868652f, 49.21289f);
            pathInstancePath.cubicTo(33.868652f, 48.055664f, 34.806152f, 47.14746f, 35.992676f, 47.14746f);
            pathInstancePath.cubicTo(37.193848f, 47.14746f, 38.131348f, 48.055664f, 38.131348f, 49.21289f);
            pathInstancePath.cubicTo(38.131348f, 50.370117f, 37.193848f, 51.29297f, 35.992676f, 51.29297f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
