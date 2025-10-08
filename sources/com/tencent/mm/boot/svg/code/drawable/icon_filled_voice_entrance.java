package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_voice_entrance extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(13.4348f, 3.39133f);
            pathInstancePath.cubicTo(13.4348f, 2.59892f, 12.7924f, 1.95654f, 12.0f, 1.95654f);
            pathInstancePath.cubicTo(11.2076f, 1.95654f, 10.5652f, 2.59892f, 10.5652f, 3.39133f);
            pathInstancePath.lineTo(10.5652f, 20.6087f);
            pathInstancePath.cubicTo(10.5652f, 21.4011f, 11.2076f, 22.0435f, 12.0f, 22.0435f);
            pathInstancePath.cubicTo(12.7924f, 22.0435f, 13.4348f, 21.4011f, 13.4348f, 20.6087f);
            pathInstancePath.cubicTo(13.4348f, 20.6087f, 13.4348f, 16.7826f, 13.4348f, 14.8696f);
            pathInstancePath.cubicTo(13.4348f, 14.0488f, 14.1439f, 13.0329f, 15.3478f, 13.0329f);
            pathInstancePath.cubicTo(16.5518f, 13.0329f, 17.2609f, 13.9131f, 17.2609f, 14.8696f);
            pathInstancePath.cubicTo(17.2609f, 15.8261f, 17.2609f, 17.2609f, 17.2609f, 17.2609f);
            pathInstancePath.cubicTo(17.2609f, 18.0533f, 17.9032f, 18.6957f, 18.6957f, 18.6957f);
            pathInstancePath.cubicTo(19.4881f, 18.6957f, 20.1304f, 18.0533f, 20.1304f, 17.2609f);
            pathInstancePath.cubicTo(20.1304f, 17.2609f, 20.1304f, 15.8261f, 20.1304f, 14.8696f);
            pathInstancePath.cubicTo(20.1304f, 13.0329f, 21.6607f, 12.3706f, 23.0f, 12.0f);
            pathInstancePath.cubicTo(21.6607f, 11.6295f, 20.1304f, 10.9239f, 20.1304f, 9.13046f);
            pathInstancePath.cubicTo(20.1304f, 8.17393f, 20.1304f, 6.73915f, 20.1304f, 6.73915f);
            pathInstancePath.cubicTo(20.1304f, 5.94674f, 19.4881f, 5.30437f, 18.6957f, 5.30437f);
            pathInstancePath.cubicTo(17.9032f, 5.30437f, 17.2609f, 5.94674f, 17.2609f, 6.73915f);
            pathInstancePath.cubicTo(17.2609f, 6.73915f, 17.2609f, 8.17393f, 17.2609f, 9.13046f);
            pathInstancePath.cubicTo(17.2609f, 10.0151f, 16.5334f, 10.9239f, 15.3478f, 10.9239f);
            pathInstancePath.cubicTo(14.1622f, 10.9239f, 13.4348f, 10.0151f, 13.4348f, 9.13046f);
            pathInstancePath.cubicTo(13.4348f, 7.07596f, 13.4348f, 3.39133f, 13.4348f, 3.39133f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(5.30435f, 5.30437f);
            pathInstancePath2.cubicTo(6.09676f, 5.30437f, 6.73913f, 5.94674f, 6.73913f, 6.73915f);
            pathInstancePath2.lineTo(6.73913f, 17.2609f);
            pathInstancePath2.cubicTo(6.73913f, 18.0533f, 6.09676f, 18.6957f, 5.30435f, 18.6957f);
            pathInstancePath2.cubicTo(4.51194f, 18.6957f, 3.86957f, 18.0533f, 3.86957f, 17.2609f);
            pathInstancePath2.cubicTo(3.86957f, 17.2609f, 3.86957f, 16.7062f, 3.86957f, 14.8696f);
            pathInstancePath2.cubicTo(3.86957f, 13.0329f, 2.29418f, 12.3581f, 1.0f, 12.0f);
            pathInstancePath2.cubicTo(2.35773f, 11.6244f, 3.86957f, 10.9239f, 3.86957f, 9.13046f);
            pathInstancePath2.cubicTo(3.86957f, 7.33698f, 3.86957f, 6.73915f, 3.86957f, 6.73915f);
            pathInstancePath2.cubicTo(3.86957f, 5.94674f, 4.51194f, 5.30437f, 5.30435f, 5.30437f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
