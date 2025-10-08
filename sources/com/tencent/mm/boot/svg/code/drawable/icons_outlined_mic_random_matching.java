package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class icons_outlined_mic_random_matching extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.5f, 25.1279f);
                pathInstancePath.cubicTo(22.5f, 28.5485f, 24.289f, 33.4349f, 26.4957f, 36.0504f);
                pathInstancePath.lineTo(27.5803f, 37.3359f);
                pathInstancePath.cubicTo(29.3588f, 39.4438f, 28.7861f, 42.1056f, 26.3234f, 43.3074f);
                pathInstancePath.lineTo(9.34229f, 51.594f);
                pathInstancePath.cubicTo(7.49445f, 52.4957f, 6.0f, 54.8911f, 6.0f, 56.9464f);
                pathInstancePath.lineTo(6.0f, 59.0047f);
                pathInstancePath.cubicTo(6.0f, 60.6673f, 7.34507f, 62.0f, 9.00429f, 62.0f);
                pathInstancePath.lineTo(44.2715f, 62.0f);
                pathInstancePath.cubicTo(43.3704f, 60.9089f, 42.6069f, 59.7f, 42.0075f, 58.3999f);
                pathInstancePath.lineTo(9.59985f, 58.3999f);
                pathInstancePath.lineTo(9.59985f, 56.9462f);
                pathInstancePath.cubicTo(9.59985f, 56.2659f, 10.3109f, 55.1269f, 10.921f, 54.8292f);
                pathInstancePath.lineTo(27.902f, 46.5426f);
                pathInstancePath.cubicTo(32.4755f, 44.3108f, 33.6198f, 38.9114f, 30.3317f, 35.0143f);
                pathInstancePath.lineTo(29.2471f, 33.7288f);
                pathInstancePath.cubicTo(27.5871f, 31.7613f, 26.0999f, 27.6968f, 26.0999f, 25.1277f);
                pathInstancePath.lineTo(26.0999f, 19.9986f);
                pathInstancePath.cubicTo(26.0999f, 15.3655f, 29.8688f, 11.5999f, 34.4999f, 11.5999f);
                pathInstancePath.cubicTo(39.1366f, 11.5999f, 42.8999f, 15.3646f, 42.8999f, 20.0005f);
                pathInstancePath.lineTo(42.8999f, 25.1304f);
                pathInstancePath.cubicTo(42.8999f, 27.693f, 41.4064f, 31.7727f, 39.7525f, 33.7333f);
                pathInstancePath.lineTo(38.6679f, 35.019f);
                pathInstancePath.cubicTo(35.3866f, 38.9086f, 36.5185f, 44.313f, 41.0982f, 46.547f);
                pathInstancePath.lineTo(41.2354f, 46.6139f);
                pathInstancePath.cubicTo(41.595f, 45.4524f, 42.0794f, 44.3458f, 42.673f, 43.3098f);
                pathInstancePath.cubicTo(40.203f, 42.1026f, 39.652f, 39.4358f, 41.4197f, 37.3404f);
                pathInstancePath.lineTo(42.5043f, 36.0547f);
                pathInstancePath.cubicTo(44.7028f, 33.4486f, 46.5f, 28.5479f, 46.5f, 25.1306f);
                pathInstancePath.lineTo(46.5f, 20.0006f);
                pathInstancePath.cubicTo(46.5f, 13.3789f, 41.1274f, 8.0f, 34.5f, 8.0f);
                pathInstancePath.cubicTo(27.8861f, 8.0f, 22.5f, 13.372f, 22.5f, 19.9987f);
                pathInstancePath.lineTo(22.5f, 25.1279f);
                pathInstancePath.close();
                pathInstancePath.moveTo(49.7999f, 45.3388f);
                pathInstancePath.cubicTo(49.9324f, 41.4478f, 52.6313f, 38.5999f, 57.5489f, 38.5999f);
                pathInstancePath.cubicTo(62.0856f, 38.5999f, 65.1157f, 41.2159f, 65.1157f, 44.8586f);
                pathInstancePath.cubicTo(65.1157f, 47.3919f, 63.8573f, 49.1636f, 61.6055f, 50.5047f);
                pathInstancePath.cubicTo(59.4364f, 51.7631f, 58.8238f, 52.6241f, 58.8238f, 54.2799f);
                pathInstancePath.lineTo(58.8238f, 55.2402f);
                pathInstancePath.lineTo(54.9824f, 55.2402f);
                pathInstancePath.lineTo(54.9659f, 54.0646f);
                pathInstancePath.cubicTo(54.8169f, 51.6141f, 55.7772f, 50.1239f, 58.0621f, 48.7827f);
                pathInstancePath.cubicTo(60.1153f, 47.5409f, 60.8107f, 46.6468f, 60.8107f, 45.0076f);
                pathInstancePath.cubicTo(60.8107f, 43.2525f, 59.4199f, 41.9776f, 57.3336f, 41.9776f);
                pathInstancePath.cubicTo(55.1977f, 41.9776f, 53.8234f, 43.2856f, 53.691f, 45.3388f);
                pathInstancePath.lineTo(49.7999f, 45.3388f);
                pathInstancePath.close();
                pathInstancePath.moveTo(56.9528f, 63.0215f);
                pathInstancePath.cubicTo(55.6116f, 63.0215f, 54.5354f, 61.9784f, 54.5354f, 60.6703f);
                pathInstancePath.cubicTo(54.5354f, 59.3623f, 55.6116f, 58.3357f, 56.9528f, 58.3357f);
                pathInstancePath.cubicTo(58.294f, 58.3357f, 59.3536f, 59.3623f, 59.3536f, 60.6703f);
                pathInstancePath.cubicTo(59.3536f, 61.9784f, 58.294f, 63.0215f, 56.9528f, 63.0215f);
                pathInstancePath.close();
                canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
