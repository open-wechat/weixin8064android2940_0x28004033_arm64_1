package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_choose_song_regular extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.3121f, 11.9975f);
        pathInstancePath.cubicTo(13.777f, 11.8114f, 15.141f, 10.967f, 15.9363f, 9.58952f);
        pathInstancePath.cubicTo(17.2873f, 7.24949f, 16.4855f, 4.2573f, 14.1455f, 2.90628f);
        pathInstancePath.cubicTo(11.8055f, 1.55527f, 8.81326f, 2.35702f, 7.46224f, 4.69705f);
        pathInstancePath.cubicTo(6.67364f, 6.06295f, 6.61852f, 7.65104f, 7.17467f, 9.00524f);
        pathInstancePath.lineTo(3.22623f, 17.0588f);
        pathInstancePath.cubicTo(2.71399f, 18.1036f, 3.09873f, 19.3667f, 4.10646f, 19.9485f);
        pathInstancePath.cubicTo(5.08831f, 20.5153f, 6.33979f, 20.2482f, 7.00457f, 19.3298f);
        pathInstancePath.lineTo(12.3121f, 11.9975f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.7931f, 8.92952f);
        pathInstancePath.cubicTo(14.2692f, 9.83687f, 13.4085f, 10.428f, 12.4565f, 10.6347f);
        pathInstancePath.cubicTo(10.9135f, 10.0048f, 9.72779f, 9.32074f, 8.29518f, 8.22745f);
        pathInstancePath.cubicTo(8.00034f, 7.30105f, 8.08262f, 6.26252f, 8.60539f, 5.35705f);
        pathInstancePath.cubicTo(9.59191f, 3.64837f, 11.7768f, 3.06293f, 13.4855f, 4.04944f);
        pathInstancePath.cubicTo(15.1942f, 5.03595f, 15.7796f, 7.22084f, 14.7931f, 8.92952f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.24203f, 9.82673f);
        pathInstancePath.lineTo(4.41145f, 17.6399f);
        pathInstancePath.cubicTo(4.20486f, 18.0613f, 4.36003f, 18.5707f, 4.76646f, 18.8053f);
        pathInstancePath.cubicTo(5.16245f, 19.0339f, 5.66719f, 18.9262f, 5.9353f, 18.5558f);
        pathInstancePath.lineTo(11.0652f, 11.4689f);
        pathInstancePath.cubicTo(10.0705f, 11.0079f, 9.18403f, 10.492f, 8.24203f, 9.82673f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.3999f, 21.0f);
        pathInstancePath2.lineTo(16.3999f, 17.5999f);
        pathInstancePath2.lineTo(13.0f, 17.5999f);
        pathInstancePath2.lineTo(13.0f, 16.3999f);
        pathInstancePath2.lineTo(16.3999f, 16.3999f);
        pathInstancePath2.lineTo(16.3999f, 13.0f);
        pathInstancePath2.lineTo(17.5999f, 13.0f);
        pathInstancePath2.lineTo(17.5999f, 16.3999f);
        pathInstancePath2.lineTo(21.0f, 16.3999f);
        pathInstancePath2.lineTo(21.0f, 17.5999f);
        pathInstancePath2.lineTo(17.5999f, 17.5999f);
        pathInstancePath2.lineTo(17.5999f, 21.0f);
        pathInstancePath2.lineTo(16.3999f, 21.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
