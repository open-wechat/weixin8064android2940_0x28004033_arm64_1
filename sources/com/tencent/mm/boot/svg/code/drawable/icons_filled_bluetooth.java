package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_bluetooth extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(35.557423f, 5.8705916f);
                pathInstancePath.lineTo(50.848534f, 21.151468f);
                pathInstancePath.cubicTo(52.021313f, 22.32183f, 52.02195f, 24.221327f, 50.85077f, 25.393291f);
                pathInstancePath.cubicTo(50.8505f, 25.393564f, 50.850224f, 25.393835f, 50.849136f, 25.393291f);
                pathInstancePath.lineTo(40.242115f, 35.99924f);
                pathInstancePath.lineTo(40.242115f, 35.99924f);
                pathInstancePath.lineTo(50.849262f, 46.606583f);
                pathInstancePath.cubicTo(52.020676f, 47.77823f, 52.020706f, 49.677643f, 50.84933f, 50.84933f);
                pathInstancePath.lineTo(35.55782f, 66.14209f);
                pathInstancePath.cubicTo(34.972057f, 66.7279f, 34.022312f, 66.727936f, 33.4365f, 66.14217f);
                pathInstancePath.cubicTo(33.15517f, 65.86086f, 32.997116f, 65.47932f, 32.997116f, 65.08147f);
                pathInstancePath.lineTo(32.997116f, 43.244244f);
                pathInstancePath.lineTo(32.997116f, 43.244244f);
                pathInstancePath.lineTo(21.150757f, 55.091885f);
                pathInstancePath.lineTo(16.908117f, 50.849243f);
                pathInstancePath.lineTo(31.755117f, 35.99924f);
                pathInstancePath.lineTo(16.908117f, 21.150757f);
                pathInstancePath.lineTo(21.150757f, 16.908117f);
                pathInstancePath.lineTo(32.997116f, 28.754242f);
                pathInstancePath.lineTo(32.997116f, 6.931607f);
                pathInstancePath.cubicTo(32.997116f, 6.1031795f, 33.66869f, 5.431607f, 34.497116f, 5.431607f);
                pathInstancePath.cubicTo(34.894768f, 5.431607f, 35.276146f, 5.5895042f, 35.557423f, 5.8705916f);
                pathInstancePath.close();
                pathInstancePath.moveTo(38.997116f, 43.24124f);
                pathInstancePath.lineTo(38.997116f, 54.218243f);
                pathInstancePath.lineTo(44.487118f, 48.72824f);
                pathInstancePath.lineTo(38.997116f, 43.24124f);
                pathInstancePath.close();
                pathInstancePath.moveTo(38.997116f, 17.795242f);
                pathInstancePath.lineTo(38.997116f, 28.757242f);
                pathInstancePath.lineTo(44.478115f, 23.276243f);
                pathInstancePath.lineTo(38.997116f, 17.795242f);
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
