package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_new_year_pag_video_add_emoji extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(20.6f, 16.0f);
                pathInstancePath.lineTo(20.6f, 19.4f);
                pathInstancePath.lineTo(24.0f, 19.4f);
                pathInstancePath.lineTo(24.0f, 20.6f);
                pathInstancePath.lineTo(20.6f, 20.6f);
                pathInstancePath.lineTo(20.6f, 24.0f);
                pathInstancePath.lineTo(19.4f, 24.0f);
                pathInstancePath.lineTo(19.4f, 20.6f);
                pathInstancePath.lineTo(16.0f, 20.6f);
                pathInstancePath.lineTo(16.0f, 19.4f);
                pathInstancePath.lineTo(19.4f, 19.4f);
                pathInstancePath.lineTo(19.4f, 16.0f);
                pathInstancePath.lineTo(20.6f, 16.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.0f, 2.0f);
                pathInstancePath.cubicTo(16.522848f, 2.0f, 21.0f, 6.4771523f, 21.0f, 12.0f);
                pathInstancePath.cubicTo(21.0f, 12.685278f, 20.93107f, 13.354457f, 20.799765f, 14.00098f);
                pathInstancePath.lineTo(19.57154f, 14.000824f);
                pathInstancePath.cubicTo(19.72099f, 13.358054f, 19.8f, 12.688254f, 19.8f, 12.0f);
                pathInstancePath.cubicTo(19.8f, 7.139894f, 15.8601055f, 3.2f, 11.0f, 3.2f);
                pathInstancePath.cubicTo(6.139894f, 3.2f, 2.2f, 7.139894f, 2.2f, 12.0f);
                pathInstancePath.cubicTo(2.2f, 16.860106f, 6.139894f, 20.8f, 11.0f, 20.8f);
                pathInstancePath.cubicTo(12.053849f, 20.8f, 13.064432f, 20.614754f, 14.000962f, 20.275047f);
                pathInstancePath.lineTo(14.000882f, 21.54192f);
                pathInstancePath.cubicTo(13.053585f, 21.839546f, 12.04553f, 22.0f, 11.0f, 22.0f);
                pathInstancePath.cubicTo(5.4771523f, 22.0f, 1.0f, 17.522848f, 1.0f, 12.0f);
                pathInstancePath.cubicTo(1.0f, 6.4771523f, 5.4771523f, 2.0f, 11.0f, 2.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.0f, 12.5f);
                pathInstancePath.cubicTo(17.0f, 15.813708f, 14.313708f, 18.5f, 11.0f, 18.5f);
                pathInstancePath.cubicTo(7.6862917f, 18.5f, 5.0f, 15.813708f, 5.0f, 12.5f);
                pathInstancePath.lineTo(17.0f, 12.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.648779f, 13.7f);
                pathInstancePath.lineTo(6.351221f, 13.7f);
                pathInstancePath.cubicTo(6.8840723f, 15.770272f, 8.763392f, 17.3f, 11.0f, 17.3f);
                pathInstancePath.cubicTo(13.236608f, 17.3f, 15.115928f, 15.770272f, 15.648779f, 13.7f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.5f, 7.5f);
                pathInstancePath.cubicTo(8.328427f, 7.5f, 9.0f, 8.171573f, 9.0f, 9.0f);
                pathInstancePath.cubicTo(9.0f, 9.828427f, 8.328427f, 10.5f, 7.5f, 10.5f);
                pathInstancePath.cubicTo(6.6715727f, 10.5f, 6.0f, 9.828427f, 6.0f, 9.0f);
                pathInstancePath.cubicTo(6.0f, 8.171573f, 6.6715727f, 7.5f, 7.5f, 7.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.5f, 7.5f);
                pathInstancePath.cubicTo(15.328427f, 7.5f, 16.0f, 8.171573f, 16.0f, 9.0f);
                pathInstancePath.cubicTo(16.0f, 9.828427f, 15.328427f, 10.5f, 14.5f, 10.5f);
                pathInstancePath.cubicTo(13.671573f, 10.5f, 13.0f, 9.828427f, 13.0f, 9.0f);
                pathInstancePath.cubicTo(13.0f, 8.171573f, 13.671573f, 7.5f, 14.5f, 7.5f);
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
