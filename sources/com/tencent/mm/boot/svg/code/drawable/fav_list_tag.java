package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_list_tag extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(4.25911f, 13.9146f);
                pathInstancePath.cubicTo(3.91363f, 13.5691f, 3.91363f, 13.009f, 4.25911f, 12.6635f);
                pathInstancePath.lineTo(12.6635f, 4.25911f);
                pathInstancePath.cubicTo(12.8294f, 4.09321f, 13.0544f, 4.0f, 13.2891f, 4.0f);
                pathInstancePath.lineTo(19.1153f, 4.0f);
                pathInstancePath.cubicTo(19.6039f, 4.0f, 20.0f, 4.39608f, 20.0f, 4.88467f);
                pathInstancePath.lineTo(20.0f, 10.7109f);
                pathInstancePath.cubicTo(20.0f, 10.9456f, 19.9068f, 11.1706f, 19.7409f, 11.3365f);
                pathInstancePath.lineTo(11.3365f, 19.7409f);
                pathInstancePath.cubicTo(10.991f, 20.0864f, 10.4309f, 20.0864f, 10.0854f, 19.7409f);
                pathInstancePath.lineTo(4.25911f, 13.9146f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.8002f, 10.6938f);
                pathInstancePath.lineTo(18.8002f, 5.2f);
                pathInstancePath.lineTo(13.3064f, 5.2f);
                pathInstancePath.lineTo(5.2002f, 13.3062f);
                pathInstancePath.lineTo(10.694f, 18.8f);
                pathInstancePath.lineTo(18.8002f, 10.6938f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.75f, 9.5f);
                pathInstancePath.cubicTo(16.4404f, 9.5f, 17.0f, 8.94036f, 17.0f, 8.25f);
                pathInstancePath.cubicTo(17.0f, 7.55964f, 16.4404f, 7.0f, 15.75f, 7.0f);
                pathInstancePath.cubicTo(15.0596f, 7.0f, 14.5f, 7.55964f, 14.5f, 8.25f);
                pathInstancePath.cubicTo(14.5f, 8.94036f, 15.0596f, 9.5f, 15.75f, 9.5f);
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
