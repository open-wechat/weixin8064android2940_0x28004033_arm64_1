package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_icons_outlined_top extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(38.12132f, 18.665476f);
                pathInstancePath.lineTo(56.334522f, 36.87868f);
                pathInstancePath.cubicTo(57.506096f, 38.05025f, 57.506096f, 39.94975f, 56.334522f, 41.12132f);
                pathInstancePath.cubicTo(55.771915f, 41.68393f, 55.008854f, 42.0f, 54.213203f, 42.0f);
                pathInstancePath.lineTo(47.999798f, 41.999798f);
                pathInstancePath.lineTo(48.0f, 63.0f);
                pathInstancePath.cubicTo(48.0f, 64.65685f, 46.656853f, 66.0f, 45.0f, 66.0f);
                pathInstancePath.lineTo(27.0f, 66.0f);
                pathInstancePath.cubicTo(25.343145f, 66.0f, 24.0f, 64.65685f, 24.0f, 63.0f);
                pathInstancePath.lineTo(23.999796f, 41.999798f);
                pathInstancePath.lineTo(17.786797f, 42.0f);
                pathInstancePath.cubicTo(16.129942f, 42.0f, 14.786797f, 40.656853f, 14.786797f, 39.0f);
                pathInstancePath.cubicTo(14.786797f, 38.20435f, 15.102867f, 37.441288f, 15.665476f, 36.87868f);
                pathInstancePath.lineTo(33.87868f, 18.665476f);
                pathInstancePath.cubicTo(35.05025f, 17.493904f, 36.94975f, 17.493904f, 38.12132f, 18.665476f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 21.636f);
                pathInstancePath.lineTo(19.233f, 38.4f);
                pathInstancePath.lineTo(27.599762f, 38.399677f);
                pathInstancePath.lineTo(27.6f, 62.4f);
                pathInstancePath.lineTo(44.4f, 62.4f);
                pathInstancePath.lineTo(44.39976f, 38.399677f);
                pathInstancePath.lineTo(52.764f, 38.4f);
                pathInstancePath.lineTo(36.0f, 21.636f);
                pathInstancePath.close();
                pathInstancePath.moveTo(60.0f, 9.0f);
                pathInstancePath.lineTo(60.0f, 12.6f);
                pathInstancePath.lineTo(12.0f, 12.6f);
                pathInstancePath.lineTo(12.0f, 9.0f);
                pathInstancePath.lineTo(60.0f, 9.0f);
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
