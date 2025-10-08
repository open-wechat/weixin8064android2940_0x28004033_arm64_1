package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pay_relative_cards extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(53.096363f, 32.803917f);
            pathInstancePath.cubicTo(58.012337f, 25.20893f, 59.48035f, 18.177958f, 56.649788f, 15.349924f);
            pathInstancePath.cubicTo(54.3887f, 13.090858f, 49.041027f, 13.5148f, 42.480625f, 16.961065f);
            pathInstancePath.cubicTo(41.271843f, 17.596054f, 39.776714f, 17.13178f, 39.14116f, 15.924081f);
            pathInstancePath.cubicTo(38.505604f, 14.716382f, 38.97029f, 13.22259f, 40.179073f, 12.587603f);
            pathInstancePath.cubicTo(48.437847f, 8.24916f, 55.94137f, 7.654311f, 60.146828f, 11.856011f);
            pathInstancePath.cubicTo(65.183075f, 16.887756f, 63.259426f, 26.653042f, 56.67425f, 36.37861f);
            pathInstancePath.lineTo(62.075096f, 41.774624f);
            pathInstancePath.cubicTo(63.201725f, 42.900246f, 63.201725f, 44.725235f, 62.075096f, 45.850857f);
            pathInstancePath.lineTo(45.75558f, 62.155785f);
            pathInstancePath.cubicTo(44.628952f, 63.281406f, 42.802326f, 63.281406f, 41.6757f, 62.155785f);
            pathInstancePath.lineTo(35.21662f, 55.70248f);
            pathInstancePath.cubicTo(27.329355f, 59.686134f, 19.990091f, 60.247643f, 15.850992f, 56.112244f);
            pathInstancePath.cubicTo(12.938026f, 53.20188f, 12.32466f, 48.666996f, 13.705114f, 43.373802f);
            pathInstancePath.cubicTo(14.049464f, 42.053432f, 15.399945f, 41.26196f, 16.721498f, 41.606003f);
            pathInstancePath.cubicTo(18.04305f, 41.950047f, 18.83523f, 43.29932f, 18.490881f, 44.61969f);
            pathInstancePath.cubicTo(17.509222f, 48.383747f, 17.884151f, 51.155758f, 19.348032f, 52.618332f);
            pathInstancePath.cubicTo(21.500717f, 54.769093f, 26.086487f, 54.435852f, 31.503258f, 51.99244f);
            pathInstancePath.lineTo(9.844971f, 30.353514f);
            pathInstancePath.cubicTo(8.718343f, 29.227894f, 8.718343f, 27.402903f, 9.844971f, 26.277283f);
            pathInstancePath.lineTo(26.164488f, 9.972354f);
            pathInstancePath.cubicTo(27.291117f, 8.846734f, 29.11774f, 8.846734f, 30.244368f, 9.972354f);
            pathInstancePath.lineTo(53.096363f, 32.803917f);
            pathInstancePath.lineTo(53.096363f, 32.803917f);
            pathInstancePath.close();
            pathInstancePath.moveTo(50.168877f, 36.866875f);
            pathInstancePath.lineTo(28.204428f, 14.922064f);
            pathInstancePath.lineTo(14.79911f, 28.315397f);
            pathInstancePath.lineTo(36.053898f, 49.551186f);
            pathInstancePath.cubicTo(39.2676f, 47.562f, 42.605427f, 44.945114f, 45.787563f, 41.76582f);
            pathInstancePath.cubicTo(47.39432f, 40.1605f, 48.857563f, 38.515522f, 50.168877f, 36.866875f);
            pathInstancePath.lineTo(50.168877f, 36.866875f);
            pathInstancePath.close();
            pathInstancePath.moveTo(53.691128f, 40.385975f);
            pathInstancePath.cubicTo(52.346615f, 42.03922f, 50.87389f, 43.671867f, 49.284603f, 45.25973f);
            pathInstancePath.cubicTo(46.182503f, 48.359062f, 42.90961f, 51.01471f, 39.646034f, 53.14011f);
            pathInstancePath.lineTo(43.71564f, 57.206074f);
            pathInstancePath.lineTo(57.120956f, 43.81274f);
            pathInstancePath.lineTo(53.691128f, 40.385975f);
            pathInstancePath.lineTo(53.691128f, 40.385975f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
