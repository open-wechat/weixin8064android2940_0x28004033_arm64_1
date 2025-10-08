package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_finder_live_add_bg_music_filled extends c {
    private final int width = 28;
    private final int height = 28;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 28;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(21.7352f, 8.08397f);
            pathInstancePath.cubicTo(19.7169f, 6.43897f, 17.6986f, 6.66064f, 16.1936f, 5.08564f);
            pathInstancePath.cubicTo(15.7619f, 4.61897f, 15.5286f, 4.07064f, 15.4586f, 3.48731f);
            pathInstancePath.cubicTo(15.3302f, 2.77564f, 14.5836f, 2.63564f, 14.1052f, 2.92731f);
            pathInstancePath.cubicTo(14.0702f, 2.95064f, 14.0469f, 2.97397f, 14.0119f, 2.99731f);
            pathInstancePath.cubicTo(13.9419f, 3.05564f, 13.8836f, 3.12564f, 13.8369f, 3.19564f);
            pathInstancePath.cubicTo(13.5919f, 3.53397f, 13.4286f, 4.03564f, 13.4286f, 4.73564f);
            pathInstancePath.lineTo(13.4286f, 14.0456f);
            pathInstancePath.cubicTo(13.3702f, 17.009f, 12.8686f, 16.9273f, 10.2902f, 17.5806f);
            pathInstancePath.cubicTo(8.27191f, 18.094f, 6.59191f, 19.4473f, 6.60358f, 21.524f);
            pathInstancePath.cubicTo(6.61524f, 23.6006f, 8.44691f, 25.3273f, 10.5702f, 25.269f);
            pathInstancePath.cubicTo(15.8319f, 25.129f, 15.7619f, 19.6573f, 15.7502f, 17.394f);
            pathInstancePath.lineTo(15.7502f, 9.12231f);
            pathInstancePath.cubicTo(15.7502f, 7.95564f, 16.5436f, 8.24731f, 18.0369f, 8.79564f);
            pathInstancePath.lineTo(18.0252f, 8.79564f);
            pathInstancePath.cubicTo(18.2469f, 8.86564f, 18.4686f, 8.94731f, 18.6902f, 9.00564f);
            pathInstancePath.cubicTo(19.7402f, 9.42564f, 20.9419f, 9.92731f, 21.3269f, 10.954f);
            pathInstancePath.cubicTo(21.8169f, 12.5056f, 20.7786f, 13.9173f, 19.2619f, 14.629f);
            pathInstancePath.cubicTo(19.0402f, 14.734f, 19.1219f, 15.0723f, 19.3669f, 15.0723f);
            pathInstancePath.cubicTo(22.7736f, 15.0606f, 24.8852f, 10.534f, 21.7236f, 8.08397f);
            pathInstancePath.lineTo(21.7352f, 8.08397f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
