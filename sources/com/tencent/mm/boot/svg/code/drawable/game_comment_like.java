package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_like extends c {
    private final int width = 14;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 14;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(9.03533f, 2.31129f);
                pathInstancePath.cubicTo(9.39243f, 2.83733f, 9.48831f, 3.39232f, 9.48831f, 4.55906f);
                pathInstancePath.cubicTo(9.48831f, 4.67052f, 9.47788f, 4.75267f, 9.4692f, 4.821f);
                pathInstancePath.cubicTo(9.45309f, 4.94783f, 9.44303f, 5.02702f, 9.517f, 5.15752f);
                pathInstancePath.cubicTo(9.75612f, 5.16143f, 10.9667f, 5.24271f, 11.2976f, 5.36213f);
                pathInstancePath.cubicTo(11.7084f, 5.51042f, 12.0235f, 5.74888f, 12.1836f, 6.10581f);
                pathInstancePath.cubicTo(12.7554f, 7.37982f, 12.0376f, 10.8182f, 10.6948f, 11.9236f);
                pathInstancePath.cubicTo(10.3745f, 12.1874f, 9.79272f, 12.2157f, 9.25342f, 12.2419f);
                pathInstancePath.cubicTo(9.11427f, 12.2487f, 8.97794f, 12.2553f, 8.84967f, 12.2658f);
                pathInstancePath.cubicTo(8.46015f, 12.2976f, 6.46578f, 12.2934f, 2.90231f, 12.2707f);
                pathInstancePath.cubicTo(2.40592f, 12.2677f, 2.00391f, 11.8691f, 2.00391f, 11.3755f);
                pathInstancePath.lineTo(2.00391f, 7.12855f);
                pathInstancePath.cubicTo(2.00391f, 6.63283f, 2.41041f, 6.23338f, 2.90907f, 6.23338f);
                pathInstancePath.lineTo(4.00263f, 6.23338f);
                pathInstancePath.cubicTo(4.275f, 6.23338f, 4.52972f, 6.20782f, 4.83362f, 6.14094f);
                pathInstancePath.cubicTo(5.04803f, 6.09373f, 5.22618f, 6.00888f, 5.55349f, 5.81696f);
                pathInstancePath.cubicTo(5.92034f, 5.60188f, 6.13651f, 5.35778f, 6.29879f, 4.92868f);
                pathInstancePath.cubicTo(6.39054f, 4.68569f, 6.42169f, 4.44731f, 6.45506f, 3.74197f);
                pathInstancePath.cubicTo(6.45948f, 3.64858f, 6.46059f, 3.61919f, 6.46811f, 3.40718f);
                pathInstancePath.cubicTo(6.50221f, 2.44568f, 6.60416f, 2.1031f, 7.13666f, 1.85582f);
                pathInstancePath.cubicTo(7.84834f, 1.52528f, 8.69848f, 1.81497f, 9.03533f, 2.31129f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.45618f, 2.70445f);
                pathInstancePath.cubicTo(8.28824f, 2.457f, 7.7931f, 2.32277f, 7.43151f, 2.49071f);
                pathInstancePath.cubicTo(7.22295f, 2.58756f, 7.19522f, 2.65574f, 7.16769f, 3.43201f);
                pathInstancePath.cubicTo(7.15988f, 3.65196f, 7.15878f, 3.68031f, 7.15429f, 3.77506f);
                pathInstancePath.cubicTo(7.11752f, 4.55251f, 7.07927f, 4.84335f, 6.95355f, 5.1763f);
                pathInstancePath.cubicTo(6.73801f, 5.74623f, 6.42065f, 6.12001f, 5.90758f, 6.42082f);
                pathInstancePath.cubicTo(5.62439f, 6.58687f, 5.42623f, 6.68789f, 5.23028f, 6.75567f);
                pathInstancePath.lineTo(5.23028f, 11.5837f);
                pathInstancePath.cubicTo(7.46412f, 11.5937f, 8.53906f, 11.5889f, 8.79256f, 11.5682f);
                pathInstancePath.cubicTo(8.93221f, 11.5567f, 9.08779f, 11.5562f, 9.2455f, 11.5556f);
                pathInstancePath.cubicTo(9.63826f, 11.5541f, 10.0442f, 11.5526f, 10.2499f, 11.3832f);
                pathInstancePath.cubicTo(11.2171f, 10.587f, 12.0689f, 7.55969f, 11.545f, 6.39242f);
                pathInstancePath.cubicTo(11.4766f, 6.24004f, 11.3254f, 6.1164f, 11.0599f, 6.02055f);
                pathInstancePath.cubicTo(10.8382f, 5.94051f, 9.72418f, 5.89951f, 9.54145f, 5.89615f);
                pathInstancePath.cubicTo(9.34901f, 5.8993f, 9.12852f, 5.84916f, 8.94402f, 5.73556f);
                pathInstancePath.cubicTo(8.69075f, 5.57961f, 8.72039f, 5.31524f, 8.75763f, 4.9832f);
                pathInstancePath.lineTo(8.75763f, 4.9832f);
                pathInstancePath.cubicTo(8.77238f, 4.8516f, 8.78833f, 4.70938f, 8.78833f, 4.55907f);
                pathInstancePath.cubicTo(8.78833f, 3.4875f, 8.70748f, 3.07464f, 8.45618f, 2.70445f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.53028f, 11.5802f);
                pathInstancePath.lineTo(4.53028f, 6.90263f);
                pathInstancePath.cubicTo(4.35549f, 6.92364f, 4.18316f, 6.93339f, 4.00264f, 6.93339f);
                pathInstancePath.lineTo(2.90909f, 6.93339f);
                pathInstancePath.cubicTo(2.7941f, 6.93339f, 2.70392f, 7.02239f, 2.70392f, 7.12856f);
                pathInstancePath.lineTo(2.70392f, 11.3755f);
                pathInstancePath.cubicTo(2.70392f, 11.4817f, 2.79267f, 11.57f, 2.90679f, 11.5707f);
                pathInstancePath.cubicTo(3.4973f, 11.5745f, 4.03756f, 11.5777f, 4.53028f, 11.5802f);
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
