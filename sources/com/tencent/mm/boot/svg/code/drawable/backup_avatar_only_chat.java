package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class backup_avatar_only_chat extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-352965);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath.lineTo(36.0f, 0.0f);
        pathInstancePath.cubicTo(38.20914f, 0.0f, 40.0f, 1.7908609f, 40.0f, 4.0f);
        pathInstancePath.lineTo(40.0f, 36.0f);
        pathInstancePath.cubicTo(40.0f, 38.20914f, 38.20914f, 40.0f, 36.0f, 40.0f);
        pathInstancePath.lineTo(4.0f, 40.0f);
        pathInstancePath.cubicTo(1.7908609f, 40.0f, 0.0f, 38.20914f, 0.0f, 36.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(33.3334f, 19.3333f);
        pathInstancePath2.cubicTo(33.3334f, 25.5926f, 27.3639f, 30.6667f, 20.0001f, 30.6667f);
        pathInstancePath2.cubicTo(18.4948f, 30.6667f, 17.0477f, 30.4546f, 15.698f, 30.0638f);
        pathInstancePath2.lineTo(11.7207f, 31.9709f);
        pathInstancePath2.cubicTo(11.6072f, 32.0254f, 11.4806f, 32.0465f, 11.3555f, 32.032f);
        pathInstancePath2.cubicTo(10.9898f, 31.9895f, 10.7278f, 31.6585f, 10.7703f, 31.2928f);
        pathInstancePath2.lineTo(11.1731f, 27.8276f);
        pathInstancePath2.cubicTo(8.40941f, 25.7511f, 6.66675f, 22.7152f, 6.66675f, 19.3333f);
        pathInstancePath2.cubicTo(6.66675f, 13.0741f, 12.6363f, 8.0f, 20.0001f, 8.0f);
        pathInstancePath2.cubicTo(27.3639f, 8.0f, 33.3334f, 13.0741f, 33.3334f, 19.3333f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.3334f, 24.3801f);
        pathInstancePath2.cubicTo(13.3334f, 24.8969f, 13.7523f, 25.3158f, 14.2691f, 25.3158f);
        pathInstancePath2.lineTo(25.7311f, 25.3158f);
        pathInstancePath2.cubicTo(26.2478f, 25.3158f, 26.6667f, 24.8969f, 26.6667f, 24.3801f);
        pathInstancePath2.lineTo(26.6667f, 24.1337f);
        pathInstancePath2.cubicTo(26.6667f, 23.6492f, 26.3167f, 23.0924f, 25.8849f, 22.8818f);
        pathInstancePath2.lineTo(21.9127f, 20.9442f);
        pathInstancePath2.cubicTo(21.3342f, 20.662f, 21.205f, 20.0379f, 21.6187f, 19.5475f);
        pathInstancePath2.lineTo(21.8724f, 19.2467f);
        pathInstancePath2.cubicTo(22.3867f, 18.6371f, 22.8071f, 17.4907f, 22.8071f, 16.6914f);
        pathInstancePath2.lineTo(22.8071f, 15.4914f);
        pathInstancePath2.cubicTo(22.8071f, 13.9424f, 21.5504f, 12.6842f, 20.0001f, 12.6842f);
        pathInstancePath2.cubicTo(18.453f, 12.6842f, 17.1931f, 13.9408f, 17.1931f, 15.4909f);
        pathInstancePath2.lineTo(17.1931f, 16.6907f);
        pathInstancePath2.cubicTo(17.1931f, 17.4909f, 17.6115f, 18.6339f, 18.1277f, 19.2457f);
        pathInstancePath2.lineTo(18.3814f, 19.5464f);
        pathInstancePath2.cubicTo(18.7975f, 20.0395f, 18.6635f, 20.6621f, 18.0874f, 20.9433f);
        pathInstancePath2.lineTo(14.1152f, 22.8816f);
        pathInstancePath2.cubicTo(13.683f, 23.0926f, 13.3334f, 23.6529f, 13.3334f, 24.1337f);
        pathInstancePath2.lineTo(13.3334f, 24.3801f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
