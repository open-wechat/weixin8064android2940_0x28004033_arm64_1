package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_selected_grey_small extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 60;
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
                canvas.saveLayerAlpha(null, 76, 31);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(60.0f, 30.37037f);
                pathInstancePath.cubicTo(60.0f, 13.431111f, 46.56889f, 0.0f, 29.62963f, 0.0f);
                pathInstancePath.cubicTo(13.431111f, 0.0f, 0.0f, 13.431111f, 0.0f, 30.37037f);
                pathInstancePath.cubicTo(0.0f, 46.56889f, 13.431111f, 60.0f, 29.62963f, 60.0f);
                pathInstancePath.cubicTo(46.56889f, 60.0f, 60.0f, 46.56889f, 60.0f, 30.37037f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(25.909903f, 38.28427f);
                pathInstancePath2.lineTo(17.65165f, 30.02602f);
                pathInstancePath2.lineTo(15.0f, 32.67767f);
                pathInstancePath2.lineTo(24.142136f, 41.819805f);
                pathInstancePath2.cubicTo(25.118446f, 42.796116f, 26.701359f, 42.796116f, 27.67767f, 41.819805f);
                pathInstancePath2.lineTo(46.845825f, 22.65165f);
                pathInstancePath2.lineTo(46.845825f, 22.65165f);
                pathInstancePath2.lineTo(44.19417f, 20.0f);
                pathInstancePath2.lineTo(25.909903f, 38.28427f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
