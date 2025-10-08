package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_double_quotes extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint4.setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(18.24f, 5.64f);
                pathInstancePath.cubicTo(16.48f, 6.08f, 15.12f, 6.96f, 14.08f, 8.28f);
                pathInstancePath.cubicTo(13.04f, 9.559999f, 12.559999f, 11.12f, 12.559999f, 12.92f);
                pathInstancePath.cubicTo(12.559999f, 14.04f, 12.799999f, 15.0f, 13.32f, 15.72f);
                pathInstancePath.cubicTo(13.88f, 16.44f, 14.599999f, 16.84f, 15.5199995f, 16.84f);
                pathInstancePath.cubicTo(16.279999f, 16.84f, 16.88f, 16.6f, 17.359999f, 16.16f);
                pathInstancePath.cubicTo(17.839998f, 15.68f, 18.119999f, 15.08f, 18.119999f, 14.36f);
                pathInstancePath.cubicTo(18.119999f, 13.639999f, 17.88f, 13.08f, 17.439999f, 12.599999f);
                pathInstancePath.cubicTo(16.96f, 12.12f, 16.359999f, 11.919999f, 15.679998f, 11.919999f);
                pathInstancePath.cubicTo(15.279999f, 11.919999f, 14.959998f, 11.959999f, 14.799998f, 12.039999f);
                pathInstancePath.cubicTo(14.799998f, 11.079999f, 15.079998f, 10.199999f, 15.679998f, 9.439999f);
                pathInstancePath.cubicTo(16.319998f, 8.5599985f, 17.159998f, 7.9599986f, 18.239998f, 7.6399984f);
                pathInstancePath.lineTo(18.239998f, 5.6399984f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.32f, 5.64f);
                pathInstancePath.cubicTo(8.559999f, 6.08f, 7.2f, 6.96f, 6.2f, 8.28f);
                pathInstancePath.cubicTo(5.16f, 9.559999f, 4.64f, 11.12f, 4.64f, 12.92f);
                pathInstancePath.cubicTo(4.64f, 14.08f, 4.8799996f, 15.0f, 5.44f, 15.72f);
                pathInstancePath.cubicTo(5.96f, 16.44f, 6.6800003f, 16.84f, 7.6000004f, 16.84f);
                pathInstancePath.cubicTo(8.400001f, 16.84f, 9.040001f, 16.6f, 9.52f, 16.16f);
                pathInstancePath.cubicTo(9.96f, 15.68f, 10.200001f, 15.08f, 10.200001f, 14.36f);
                pathInstancePath.cubicTo(10.200001f, 13.639999f, 9.960001f, 13.08f, 9.4800005f, 12.599999f);
                pathInstancePath.cubicTo(9.000001f, 12.12f, 8.440001f, 11.919999f, 7.8000007f, 11.919999f);
                pathInstancePath.cubicTo(7.3600006f, 11.919999f, 7.040001f, 11.959999f, 6.8800006f, 12.039999f);
                pathInstancePath.cubicTo(6.8800006f, 11.079999f, 7.160001f, 10.199999f, 7.8000007f, 9.399999f);
                pathInstancePath.cubicTo(8.400001f, 8.5599985f, 9.240001f, 7.9599986f, 10.320001f, 7.6399984f);
                pathInstancePath.lineTo(10.320001f, 5.6399984f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
