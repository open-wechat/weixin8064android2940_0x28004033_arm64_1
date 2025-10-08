package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_finder_live_add_bg_music extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            pathInstancePath.moveTo(18.3999f, 7.23011f);
            pathInstancePath.cubicTo(16.9299f, 6.02011f, 14.3099f, 5.84011f, 13.3399f, 4.23011f);
            pathInstancePath.cubicTo(13.2599f, 4.08011f, 13.1199f, 3.78011f, 13.0699f, 3.38011f);
            pathInstancePath.cubicTo(13.0399f, 3.15011f, 12.9699f, 2.97011f, 12.8499f, 2.84011f);
            pathInstancePath.cubicTo(12.8099f, 2.80011f, 12.7599f, 2.77011f, 12.7099f, 2.75011f);
            pathInstancePath.cubicTo(12.7099f, 2.75011f, 12.6999f, 2.75011f, 12.6899f, 2.75011f);
            pathInstancePath.cubicTo(12.6699f, 2.75011f, 12.6499f, 2.73011f, 12.6299f, 2.72011f);
            pathInstancePath.cubicTo(12.1899f, 2.62011f, 11.9299f, 2.94011f, 11.9299f, 4.08011f);
            pathInstancePath.lineTo(11.9299f, 12.2601f);
            pathInstancePath.cubicTo(11.9299f, 15.5101f, 11.1399f, 14.8201f, 9.11992f, 15.3301f);
            pathInstancePath.cubicTo(7.64992f, 15.7001f, 6.41992f, 16.6901f, 6.41992f, 18.2101f);
            pathInstancePath.cubicTo(6.41992f, 19.7301f, 7.64992f, 20.9601f, 9.16992f, 20.9601f);
            pathInstancePath.cubicTo(13.2499f, 20.9601f, 13.1299f, 16.7201f, 13.1299f, 15.1001f);
            pathInstancePath.lineTo(13.1299f, 14.9301f);
            pathInstancePath.lineTo(13.1299f, 8.00011f);
            pathInstancePath.cubicTo(13.1299f, 6.47011f, 14.2299f, 6.66011f, 16.1299f, 7.35011f);
            pathInstancePath.cubicTo(17.1999f, 7.75011f, 18.2199f, 8.21011f, 18.6299f, 9.33011f);
            pathInstancePath.cubicTo(18.9699f, 10.6001f, 18.2399f, 11.7501f, 17.1199f, 12.3701f);
            pathInstancePath.cubicTo(16.9099f, 12.4901f, 17.0399f, 12.8101f, 17.2699f, 12.7401f);
            pathInstancePath.cubicTo(19.5299f, 12.0501f, 20.7099f, 9.01011f, 18.3999f, 7.25011f);
            pathInstancePath.lineTo(18.3999f, 7.23011f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
