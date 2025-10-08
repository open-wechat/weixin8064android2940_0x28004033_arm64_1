package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class finder_live_audio_tips extends c {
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
                canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.571068f, 4.5f);
                pathInstancePath.cubicTo(15.380712f, 6.4194174f, 16.5f, 9.071068f, 16.5f, 12.0f);
                pathInstancePath.cubicTo(16.5f, 14.928932f, 15.380712f, 17.580582f, 13.571068f, 19.5f);
                pathInstancePath.lineTo(12.510407f, 18.375f);
                pathInstancePath.cubicTo(14.095152f, 16.694124f, 15.0f, 14.425054f, 15.0f, 12.0f);
                pathInstancePath.cubicTo(15.0f, 9.574946f, 14.095152f, 7.305876f, 12.510407f, 5.625f);
                pathInstancePath.lineTo(13.571068f, 4.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.096194f, 7.125f);
                pathInstancePath.cubicTo(12.272463f, 8.372622f, 13.0f, 10.096194f, 13.0f, 12.0f);
                pathInstancePath.cubicTo(13.0f, 13.903806f, 12.272463f, 15.627378f, 11.096194f, 16.875f);
                pathInstancePath.lineTo(10.035534f, 15.75f);
                pathInstancePath.cubicTo(10.968138f, 14.760825f, 11.5f, 13.427082f, 11.5f, 12.0f);
                pathInstancePath.cubicTo(11.5f, 10.572918f, 10.968138f, 9.239176f, 10.035534f, 8.25f);
                pathInstancePath.lineTo(11.096194f, 7.125f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.621321f, 9.75f);
                pathInstancePath.cubicTo(9.164213f, 10.325825f, 9.5f, 11.121321f, 9.5f, 12.0f);
                pathInstancePath.cubicTo(9.5f, 12.878679f, 9.164213f, 13.674175f, 8.621321f, 14.25f);
                pathInstancePath.lineTo(8.621321f, 14.25f);
                pathInstancePath.lineTo(6.5f, 12.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
