package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_report_problem extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(63.803913f, 63.15811f);
                pathInstancePath.lineTo(8.195969f, 63.162773f);
                pathInstancePath.cubicTo(6.539114f, 63.16291f, 5.1958556f, 61.819878f, 5.195717f, 60.163025f);
                pathInstancePath.cubicTo(5.195673f, 59.636444f, 5.334232f, 59.11913f, 5.597469f, 58.66307f);
                pathInstancePath.lineTo(33.396782f, 10.500515f);
                pathInstancePath.cubicTo(34.225044f, 9.065542f, 36.05976f, 8.573707f, 37.49473f, 9.40197f);
                pathInstancePath.cubicTo(37.950855f, 9.665244f, 38.32964f, 10.043954f, 38.593f, 10.50003f);
                pathInstancePath.lineTo(66.401634f, 58.657925f);
                pathInstancePath.cubicTo(67.23016f, 60.092743f, 66.73867f, 61.927547f, 65.303856f, 62.75608f);
                pathInstancePath.cubicTo(64.847824f, 63.019413f, 64.33051f, 63.15807f, 63.803913f, 63.15811f);
                pathInstancePath.close();
                pathInstancePath.moveTo(33.74121f, 28.634766f);
                pathInstancePath.lineTo(34.092773f, 45.632812f);
                pathInstancePath.lineTo(37.907227f, 45.632812f);
                pathInstancePath.lineTo(38.25879f, 28.634766f);
                pathInstancePath.lineTo(33.74121f, 28.634766f);
                pathInstancePath.close();
                pathInstancePath.moveTo(35.99121f, 54.351562f);
                pathInstancePath.cubicTo(37.432617f, 54.351562f, 38.557617f, 53.24414f, 38.557617f, 51.85547f);
                pathInstancePath.cubicTo(38.557617f, 50.466797f, 37.432617f, 49.376953f, 35.99121f, 49.376953f);
                pathInstancePath.cubicTo(34.567383f, 49.376953f, 33.442383f, 50.466797f, 33.442383f, 51.85547f);
                pathInstancePath.cubicTo(33.442383f, 53.24414f, 34.567383f, 54.351562f, 35.99121f, 54.351562f);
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
