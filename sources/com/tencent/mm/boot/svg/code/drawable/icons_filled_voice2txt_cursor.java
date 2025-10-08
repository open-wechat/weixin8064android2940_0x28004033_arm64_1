package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_voice2txt_cursor extends c {
    private final int width = 24;
    private final int height = 10;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 24;
        }
        if (i16 == 1) {
            return 10;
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
            pathInstancePath.moveTo(0.5f, -2.1316282E-14f);
            pathInstancePath.lineTo(23.500662f, -2.1316282E-14f);
            pathInstancePath.cubicTo(22.163176f, -2.1316282E-14f, 20.431269f, 1.6341983f, 19.457546f, 2.697338f);
            pathInstancePath.lineTo(14.130131f, 8.638686f);
            pathInstancePath.cubicTo(13.588587f, 9.242793f, 12.756226f, 9.584702f, 12.0f, 9.584702f);
            pathInstancePath.cubicTo(11.231155f, 9.584702f, 10.457203f, 9.293136f, 9.870531f, 8.638686f);
            pathInstancePath.lineTo(4.6710873f, 2.8385649f);
            pathInstancePath.cubicTo(3.727653f, 1.7861383f, 1.8982798f, -2.1316282E-14f, 0.5f, -2.1316282E-14f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
