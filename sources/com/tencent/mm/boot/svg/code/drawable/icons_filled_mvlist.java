package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_mvlist extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(15.75f, 14.685259f);
                pathInstancePath.cubicTo(15.794264f, 14.685259f, 15.837733f, 14.697011f, 15.875968f, 14.719315f);
                pathInstancePath.lineTo(21.129808f, 17.784056f);
                pathInstancePath.cubicTo(21.249071f, 17.853626f, 21.289356f, 18.006704f, 21.219786f, 18.125967f);
                pathInstancePath.cubicTo(21.198057f, 18.16322f, 21.16706f, 18.194216f, 21.129808f, 18.215944f);
                pathInstancePath.lineTo(15.875968f, 21.280685f);
                pathInstancePath.cubicTo(15.756704f, 21.350256f, 15.603625f, 21.30997f, 15.534056f, 21.190708f);
                pathInstancePath.cubicTo(15.511752f, 21.152475f, 15.5f, 21.109005f, 15.5f, 21.064741f);
                pathInstancePath.lineTo(15.5f, 14.935259f);
                pathInstancePath.cubicTo(15.5f, 14.797188f, 15.611929f, 14.685259f, 15.75f, 14.685259f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 16.5f);
                pathInstancePath.cubicTo(12.552284f, 16.5f, 13.0f, 16.947716f, 13.0f, 17.5f);
                pathInstancePath.cubicTo(13.0f, 18.052284f, 12.552284f, 18.5f, 12.0f, 18.5f);
                pathInstancePath.lineTo(4.0f, 18.5f);
                pathInstancePath.cubicTo(3.4477153f, 18.5f, 3.0f, 18.052284f, 3.0f, 17.5f);
                pathInstancePath.cubicTo(3.0f, 16.947716f, 3.4477153f, 16.5f, 4.0f, 16.5f);
                pathInstancePath.lineTo(12.0f, 16.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.0f, 10.5f);
                pathInstancePath.cubicTo(20.552284f, 10.5f, 21.0f, 10.947716f, 21.0f, 11.5f);
                pathInstancePath.cubicTo(21.0f, 12.052284f, 20.552284f, 12.5f, 20.0f, 12.5f);
                pathInstancePath.lineTo(4.0f, 12.5f);
                pathInstancePath.cubicTo(3.4477153f, 12.5f, 3.0f, 12.052284f, 3.0f, 11.5f);
                pathInstancePath.cubicTo(3.0f, 10.947716f, 3.4477153f, 10.5f, 4.0f, 10.5f);
                pathInstancePath.lineTo(20.0f, 10.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.0f, 4.5f);
                pathInstancePath.cubicTo(20.552284f, 4.5f, 21.0f, 4.9477153f, 21.0f, 5.5f);
                pathInstancePath.cubicTo(21.0f, 6.0522847f, 20.552284f, 6.5f, 20.0f, 6.5f);
                pathInstancePath.lineTo(4.0f, 6.5f);
                pathInstancePath.cubicTo(3.4477153f, 6.5f, 3.0f, 6.0522847f, 3.0f, 5.5f);
                pathInstancePath.cubicTo(3.0f, 4.9477153f, 3.4477153f, 4.5f, 4.0f, 4.5f);
                pathInstancePath.lineTo(20.0f, 4.5f);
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
