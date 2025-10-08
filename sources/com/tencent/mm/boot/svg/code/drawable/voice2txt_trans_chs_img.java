package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice2txt_trans_chs_img extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.3333335f, 4.0f);
        pathInstancePath.lineTo(26.666666f, 4.0f);
        pathInstancePath.cubicTo(27.403046f, 4.0f, 28.0f, 4.596954f, 28.0f, 5.3333335f);
        pathInstancePath.lineTo(28.0f, 26.666666f);
        pathInstancePath.cubicTo(28.0f, 27.403046f, 27.403046f, 28.0f, 26.666666f, 28.0f);
        pathInstancePath.lineTo(5.3333335f, 28.0f);
        pathInstancePath.cubicTo(4.596954f, 28.0f, 4.0f, 27.403046f, 4.0f, 26.666666f);
        pathInstancePath.lineTo(4.0f, 5.3333335f);
        pathInstancePath.cubicTo(4.0f, 4.596954f, 4.596954f, 4.0f, 5.3333335f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.597333f, 11.797334f);
        pathInstancePath.lineTo(9.597333f, 13.322667f);
        pathInstancePath.lineTo(11.826667f, 13.322667f);
        pathInstancePath.cubicTo(12.442667f, 15.449333f, 13.542666f, 17.312f, 15.126667f, 18.925333f);
        pathInstancePath.cubicTo(13.601334f, 20.216f, 11.665334f, 21.154667f, 9.333333f, 21.756f);
        pathInstancePath.lineTo(10.154667f, 23.105333f);
        pathInstancePath.cubicTo(12.545333f, 22.430666f, 14.569333f, 21.36f, 16.212f, 19.908f);
        pathInstancePath.cubicTo(17.766666f, 21.198668f, 19.717333f, 22.284f, 22.064f, 23.164f);
        pathInstancePath.lineTo(22.914667f, 21.858667f);
        pathInstancePath.cubicTo(20.685333f, 21.037333f, 18.808f, 20.04f, 17.297333f, 18.837334f);
        pathInstancePath.cubicTo(18.646667f, 17.356f, 19.673334f, 15.522667f, 20.377333f, 13.322667f);
        pathInstancePath.lineTo(22.592f, 13.322667f);
        pathInstancePath.lineTo(22.592f, 11.797334f);
        pathInstancePath.lineTo(17.048f, 11.797334f);
        pathInstancePath.cubicTo(16.608f, 10.844f, 16.124f, 10.022667f, 15.596f, 9.333333f);
        pathInstancePath.lineTo(14.056f, 9.890667f);
        pathInstancePath.cubicTo(14.584f, 10.492f, 15.038667f, 11.122666f, 15.4053335f, 11.797334f);
        pathInstancePath.lineTo(9.597333f, 11.797334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.293333f, 13.322667f);
        pathInstancePath.lineTo(18.793333f, 13.322667f);
        pathInstancePath.cubicTo(18.221333f, 15.097333f, 17.356f, 16.622667f, 16.212f, 17.884f);
        pathInstancePath.cubicTo(14.862667f, 16.564f, 13.894667f, 15.053333f, 13.293333f, 13.322667f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
