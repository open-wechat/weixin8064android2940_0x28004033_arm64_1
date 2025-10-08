package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_qqmusic extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                pathInstancePath.moveTo(18.372496f, 2.8502698f);
                pathInstancePath.lineTo(18.388624f, 3.0441446f);
                pathInstancePath.cubicTo(21.180046f, 5.038913f, 23.0f, 8.30692f, 23.0f, 12.0f);
                pathInstancePath.cubicTo(23.0f, 18.075132f, 18.075132f, 23.0f, 12.0f, 23.0f);
                pathInstancePath.cubicTo(5.9248676f, 23.0f, 1.0f, 18.075132f, 1.0f, 12.0f);
                pathInstancePath.cubicTo(1.0f, 5.9248676f, 5.9248676f, 1.0f, 12.0f, 1.0f);
                pathInstancePath.cubicTo(13.508068f, 1.0f, 14.945256f, 1.3034767f, 16.253824f, 1.8526912f);
                pathInstancePath.cubicTo(14.491923f, 2.6855428f, 13.080966f, 3.0549493f, 9.4463215f, 3.365224f);
                pathInstancePath.cubicTo(8.114638f, 3.419226f, 7.822844f, 3.9873922f, 8.570937f, 5.0697227f);
                pathInstancePath.lineTo(8.6657f, 5.20207f);
                pathInstancePath.lineTo(13.248832f, 13.1414995f);
                pathInstancePath.cubicTo(12.849658f, 13.049127f, 12.431204f, 13.0f, 12.0f, 13.0f);
                pathInstancePath.cubicTo(9.238576f, 13.0f, 7.0f, 15.014719f, 7.0f, 17.5f);
                pathInstancePath.cubicTo(7.0f, 19.985281f, 9.238576f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.cubicTo(14.761424f, 22.0f, 17.0f, 19.985281f, 17.0f, 17.5f);
                pathInstancePath.cubicTo(17.0f, 16.89559f, 16.867601f, 16.31901f, 16.62878f, 15.792655f);
                pathInstancePath.lineTo(16.51999f, 15.570215f);
                pathInstancePath.lineTo(16.478785f, 15.497319f);
                pathInstancePath.lineTo(16.440762f, 15.43f);
                pathInstancePath.lineTo(16.440762f, 15.43f);
                pathInstancePath.lineTo(16.401527f, 15.363338f);
                pathInstancePath.lineTo(12.0f, 7.7038918f);
                pathInstancePath.lineTo(12.371978f, 7.4556355f);
                pathInstancePath.cubicTo(14.694061f, 5.8769765f, 16.342192f, 4.1984005f, 17.31637f, 2.4199083f);
                pathInstancePath.lineTo(17.315317f, 2.4193087f);
                pathInstancePath.cubicTo(17.750837f, 1.5128536f, 17.97853f, 1.0038981f, 17.998402f, 0.8924422f);
                pathInstancePath.cubicTo(18.019985f, 0.77137804f, 18.248217f, 1.4391421f, 18.372496f, 2.8502698f);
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
