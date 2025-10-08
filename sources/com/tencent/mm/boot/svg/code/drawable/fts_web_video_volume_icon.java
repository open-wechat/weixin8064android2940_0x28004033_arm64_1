package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fts_web_video_volume_icon extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 144;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-2565928);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(144.0f, 0.0f);
            pathInstancePath.lineTo(144.0f, 144.0f);
            pathInstancePath.lineTo(0.0f, 144.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(78.44484f, 44.162613f);
            pathInstancePath2.cubicTo(84.704666f, 51.292156f, 88.5f, 60.63898f, 88.5f, 70.87225f);
            pathInstancePath2.cubicTo(88.5f, 81.723785f, 84.23221f, 91.57853f, 77.28353f, 98.84956f);
            pathInstancePath2.lineTo(72.523056f, 95.138885f);
            pathInstancePath2.cubicTo(78.69114f, 88.90604f, 82.5f, 80.33395f, 82.5f, 70.87225f);
            pathInstancePath2.cubicTo(82.5f, 61.983555f, 79.138504f, 53.87998f, 73.6174f, 47.763412f);
            pathInstancePath2.lineTo(78.44484f, 44.162613f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(100.12927f, 27.988129f);
            pathInstancePath2.cubicTo(109.732765f, 39.648514f, 115.5f, 54.58688f, 115.5f, 70.87225f);
            pathInstancePath2.cubicTo(115.5f, 87.98085f, 109.13496f, 103.60282f, 98.64374f, 115.499306f);
            pathInstancePath2.lineTo(93.90192f, 111.80317f);
            pathInstancePath2.cubicTo(103.60352f, 100.93096f, 109.5f, 86.5902f, 109.5f, 70.87225f);
            pathInstancePath2.cubicTo(109.5f, 55.931896f, 104.17251f, 42.23584f, 95.3136f, 31.580154f);
            pathInstancePath2.lineTo(100.12927f, 27.988129f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(120.587326f, 12.728405f);
            pathInstancePath2.cubicTo(133.35962f, 28.652878f, 141.0f, 48.87031f, 141.0f, 70.87225f);
            pathInstancePath2.cubicTo(141.0f, 93.89153f, 132.63672f, 114.95747f, 118.78293f, 131.1973f);
            pathInstancePath2.lineTo(114.045685f, 127.50474f);
            pathInstancePath2.cubicTo(127.1076f, 112.28587f, 135.0f, 92.50075f, 135.0f, 70.87225f);
            pathInstancePath2.cubicTo(135.0f, 50.21541f, 127.8008f, 31.240032f, 115.77455f, 16.318272f);
            pathInstancePath2.lineTo(120.587326f, 12.728405f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(6.0f, 54.0f);
            pathInstancePath2.lineTo(27.0f, 54.0f);
            pathInstancePath2.lineTo(56.9668f, 32.595142f);
            pathInstancePath2.lineTo(56.9668f, 32.595142f);
            pathInstancePath2.cubicTo(57.416214f, 32.27413f, 58.040764f, 32.378223f, 58.361774f, 32.827637f);
            pathInstancePath2.cubicTo(58.477894f, 32.990208f, 58.54266f, 33.18383f, 58.547718f, 33.38355f);
            pathInstancePath2.lineTo(59.347828f, 64.964676f);
            pathInstancePath2.lineTo(58.533905f, 110.598976f);
            pathInstancePath2.lineTo(58.533905f, 110.598976f);
            pathInstancePath2.cubicTo(58.524055f, 111.15118f, 58.068428f, 111.590836f, 57.51623f, 111.580986f);
            pathInstancePath2.cubicTo(57.313927f, 111.57738f, 57.117477f, 111.51248f, 56.952827f, 111.394875f);
            pathInstancePath2.lineTo(27.0f, 90.0f);
            pathInstancePath2.lineTo(6.0f, 90.0f);
            pathInstancePath2.cubicTo(4.343146f, 90.0f, 3.0f, 88.65685f, 3.0f, 87.0f);
            pathInstancePath2.lineTo(3.0f, 57.0f);
            pathInstancePath2.lineTo(3.0f, 57.0f);
            pathInstancePath2.cubicTo(3.0f, 55.343147f, 4.343146f, 54.0f, 6.0f, 54.0f);
            pathInstancePath2.lineTo(6.0f, 54.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
