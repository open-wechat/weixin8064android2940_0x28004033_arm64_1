package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fts_web_video_brightness_icon extends c {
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
            pathInstancePath2.moveTo(72.0f, 102.0f);
            pathInstancePath2.cubicTo(55.431458f, 102.0f, 42.0f, 88.56854f, 42.0f, 72.0f);
            pathInstancePath2.cubicTo(42.0f, 55.431458f, 55.431458f, 42.0f, 72.0f, 42.0f);
            pathInstancePath2.cubicTo(88.56854f, 42.0f, 102.0f, 55.431458f, 102.0f, 72.0f);
            pathInstancePath2.cubicTo(102.0f, 88.56854f, 88.56854f, 102.0f, 72.0f, 102.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(72.0f, 96.0f);
            pathInstancePath2.cubicTo(85.25484f, 96.0f, 96.0f, 85.25484f, 96.0f, 72.0f);
            pathInstancePath2.cubicTo(96.0f, 58.745167f, 85.25484f, 48.0f, 72.0f, 48.0f);
            pathInstancePath2.cubicTo(72.0f, 64.35864f, 72.0f, 82.30664f, 72.0f, 96.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(3.0f, 69.0f);
            pathInstancePath2.lineTo(30.0f, 69.0f);
            pathInstancePath2.lineTo(30.0f, 75.0f);
            pathInstancePath2.lineTo(3.0f, 75.0f);
            pathInstancePath2.lineTo(3.0f, 69.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(69.0f, 3.0f);
            pathInstancePath2.lineTo(75.0f, 3.0f);
            pathInstancePath2.lineTo(75.0f, 30.0f);
            pathInstancePath2.lineTo(69.0f, 30.0f);
            pathInstancePath2.lineTo(69.0f, 3.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(69.0f, 114.0f);
            pathInstancePath2.lineTo(75.0f, 114.0f);
            pathInstancePath2.lineTo(75.0f, 141.0f);
            pathInstancePath2.lineTo(69.0f, 141.0f);
            pathInstancePath2.lineTo(69.0f, 114.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(114.0f, 69.0f);
            pathInstancePath2.lineTo(141.0f, 69.0f);
            pathInstancePath2.lineTo(141.0f, 75.0f);
            pathInstancePath2.lineTo(114.0f, 75.0f);
            pathInstancePath2.lineTo(114.0f, 69.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(25.330952f, 21.088312f);
            pathInstancePath2.lineTo(44.422836f, 40.180195f);
            pathInstancePath2.lineTo(40.180195f, 44.422836f);
            pathInstancePath2.lineTo(21.088312f, 25.330952f);
            pathInstancePath2.lineTo(25.330952f, 21.088312f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(118.669044f, 21.088312f);
            pathInstancePath2.lineTo(122.91169f, 25.330952f);
            pathInstancePath2.lineTo(103.8198f, 44.422836f);
            pathInstancePath2.lineTo(99.57716f, 40.180195f);
            pathInstancePath2.lineTo(118.669044f, 21.088312f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(40.180195f, 99.57716f);
            pathInstancePath2.lineTo(44.422836f, 103.8198f);
            pathInstancePath2.lineTo(25.330952f, 122.91169f);
            pathInstancePath2.lineTo(21.088312f, 118.669044f);
            pathInstancePath2.lineTo(40.180195f, 99.57716f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(103.8198f, 99.57716f);
            pathInstancePath2.lineTo(122.91169f, 118.669044f);
            pathInstancePath2.lineTo(118.669044f, 122.91169f);
            pathInstancePath2.lineTo(99.57716f, 103.8198f);
            pathInstancePath2.lineTo(103.8198f, 99.57716f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
