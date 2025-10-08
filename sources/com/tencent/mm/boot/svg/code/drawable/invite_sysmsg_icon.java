package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class invite_sysmsg_icon extends c {
    private final int width = 45;
    private final int height = 45;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 45;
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
        paintInstancePaint3.setColor(-16139513);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 1.9916575f);
        pathInstancePath.cubicTo(0.0f, 0.89169544f, 0.89889205f, 0.0f, 1.9916575f, 0.0f);
        pathInstancePath.lineTo(43.008343f, 0.0f);
        pathInstancePath.cubicTo(44.108303f, 0.0f, 45.0f, 0.89889205f, 45.0f, 1.9916575f);
        pathInstancePath.lineTo(45.0f, 43.008343f);
        pathInstancePath.cubicTo(45.0f, 44.108303f, 44.10111f, 45.0f, 43.008343f, 45.0f);
        pathInstancePath.lineTo(1.9916575f, 45.0f);
        pathInstancePath.cubicTo(0.89169544f, 45.0f, 0.0f, 44.10111f, 0.0f, 43.008343f);
        pathInstancePath.lineTo(0.0f, 1.9916575f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(31.0f, 29.0f);
        pathInstancePath2.lineTo(27.0f, 29.0f);
        pathInstancePath2.lineTo(27.0f, 27.0f);
        pathInstancePath2.lineTo(31.0f, 27.0f);
        pathInstancePath2.lineTo(31.0f, 23.0f);
        pathInstancePath2.lineTo(33.0f, 23.0f);
        pathInstancePath2.lineTo(33.0f, 27.0f);
        pathInstancePath2.lineTo(37.0f, 27.0f);
        pathInstancePath2.lineTo(37.0f, 29.0f);
        pathInstancePath2.lineTo(33.0f, 29.0f);
        pathInstancePath2.lineTo(33.0f, 33.0f);
        pathInstancePath2.lineTo(31.0f, 33.0f);
        pathInstancePath2.lineTo(31.0f, 29.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(25.730555f, 35.0f);
        pathInstancePath2.lineTo(6.130553f, 35.0f);
        pathInstancePath2.cubicTo(5.440284f, 35.0f, 5.0f, 34.490055f, 5.0f, 33.845936f);
        pathInstancePath2.lineTo(5.0f, 32.11464f);
        pathInstancePath2.cubicTo(5.0f, 30.729998f, 7.1157656f, 29.698303f, 11.782929f, 27.036438f);
        pathInstancePath2.cubicTo(13.08324f, 26.29513f, 15.77804f, 25.127686f, 14.031632f, 22.438671f);
        pathInstancePath2.cubicTo(12.713493f, 20.408728f, 11.588755f, 19.536785f, 11.588755f, 16.113152f);
        pathInstancePath2.cubicTo(11.588755f, 12.560062f, 14.101395f, 9.0f, 18.0f, 9.0f);
        pathInstancePath2.cubicTo(21.898605f, 9.0f, 24.411245f, 12.560062f, 24.411245f, 16.113152f);
        pathInstancePath2.cubicTo(24.411245f, 19.536785f, 23.286507f, 20.408728f, 21.968369f, 22.438671f);
        pathInstancePath2.cubicTo(20.814322f, 24.215603f, 21.599625f, 25.328108f, 22.640343f, 26.092281f);
        pathInstancePath2.cubicTo(22.548069f, 26.631046f, 22.5f, 27.184908f, 22.5f, 27.75f);
        pathInstancePath2.cubicTo(22.5f, 29.225077f, 22.827538f, 30.623629f, 23.413855f, 31.876896f);
        pathInstancePath2.cubicTo(23.971626f, 33.069145f, 24.763592f, 34.129913f, 25.730555f, 35.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(24.0f, 28.125736f);
        pathInstancePath2.cubicTo(24.0f, 28.536228f, 24.030445f, 28.939606f, 24.089201f, 29.333736f);
        pathInstancePath2.cubicTo(24.672707f, 33.24789f, 28.048365f, 36.25f, 32.125f, 36.25f);
        pathInstancePath2.cubicTo(36.612865f, 36.25f, 40.25f, 32.612865f, 40.25f, 28.125736f);
        pathInstancePath2.cubicTo(40.25f, 23.637873f, 36.612865f, 20.0f, 32.125f, 20.0f);
        pathInstancePath2.cubicTo(27.637873f, 20.0f, 24.0f, 23.637873f, 24.0f, 28.125736f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
