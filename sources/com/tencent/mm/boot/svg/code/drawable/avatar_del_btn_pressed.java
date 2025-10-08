package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class avatar_del_btn_pressed extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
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
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(11.0f, 15.0f);
            pathInstancePath.lineTo(44.0f, 15.0f);
            pathInstancePath.lineTo(44.0f, 48.0f);
            pathInstancePath.lineTo(11.0f, 48.0f);
            pathInstancePath.lineTo(11.0f, 15.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-2012855);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(30.0f, 28.37868f);
            pathInstancePath2.lineTo(20.454058f, 18.832739f);
            pathInstancePath2.lineTo(18.332739f, 20.954058f);
            pathInstancePath2.lineTo(27.87868f, 30.5f);
            pathInstancePath2.lineTo(18.332739f, 40.04594f);
            pathInstancePath2.lineTo(20.454058f, 42.167263f);
            pathInstancePath2.lineTo(30.0f, 32.62132f);
            pathInstancePath2.lineTo(39.54594f, 42.167263f);
            pathInstancePath2.lineTo(41.667263f, 40.04594f);
            pathInstancePath2.lineTo(32.12132f, 30.5f);
            pathInstancePath2.lineTo(41.667263f, 20.954058f);
            pathInstancePath2.lineTo(39.54594f, 18.832739f);
            pathInstancePath2.lineTo(30.0f, 28.37868f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(30.0f, 60.0f);
            pathInstancePath2.cubicTo(13.4314575f, 60.0f, 0.0f, 46.568542f, 0.0f, 30.0f);
            pathInstancePath2.cubicTo(0.0f, 13.4314575f, 13.4314575f, 0.0f, 30.0f, 0.0f);
            pathInstancePath2.cubicTo(46.568542f, 0.0f, 60.0f, 13.4314575f, 60.0f, 30.0f);
            pathInstancePath2.cubicTo(60.0f, 46.568542f, 46.568542f, 60.0f, 30.0f, 60.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
