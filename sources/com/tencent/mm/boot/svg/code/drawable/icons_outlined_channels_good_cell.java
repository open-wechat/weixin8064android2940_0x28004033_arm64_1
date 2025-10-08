package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_channels_good_cell extends c {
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-2565928);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(24.0f, 0.0f);
            pathInstancePath.lineTo(24.0f, 24.0f);
            pathInstancePath.lineTo(0.0f, 24.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(22.0f, 20.8f);
            pathInstancePath2.lineTo(22.0f, 22.0f);
            pathInstancePath2.lineTo(15.5f, 22.0f);
            pathInstancePath2.lineTo(15.5f, 20.8f);
            pathInstancePath2.lineTo(22.0f, 20.8f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(15.654308f, 6.7972217f);
            pathInstancePath2.lineTo(15.477115f, 9.554661f);
            pathInstancePath2.lineTo(19.486067f, 9.554661f);
            pathInstancePath2.cubicTo(20.832874f, 9.554661f, 21.845377f, 10.939997f, 21.641657f, 12.317988f);
            pathInstancePath2.lineTo(21.615135f, 12.465539f);
            pathInstancePath2.lineTo(21.311f, 13.899f);
            pathInstancePath2.lineTo(20.085f, 13.899f);
            pathInstancePath2.lineTo(20.434063f, 12.25325f);
            pathInstancePath2.lineTo(20.45456f, 12.14249f);
            pathInstancePath2.cubicTo(20.553305f, 11.474555f, 20.100386f, 10.834553f, 19.583595f, 10.761569f);
            pathInstancePath2.lineTo(19.486067f, 10.754662f);
            pathInstancePath2.lineTo(14.197527f, 10.754662f);
            pathInstancePath2.lineTo(14.456695f, 6.7215896f);
            pathInstancePath2.cubicTo(14.548167f, 5.2731385f, 13.593668f, 3.955784f, 12.86344f, 4.2762957f);
            pathInstancePath2.cubicTo(12.703644f, 4.3464336f, 12.581654f, 4.5708847f, 12.51796f, 4.990225f);
            pathInstancePath2.lineTo(12.496847f, 5.156692f);
            pathInstancePath2.lineTo(12.477716f, 5.381091f);
            pathInstancePath2.lineTo(12.454343f, 5.9851623f);
            pathInstancePath2.lineTo(12.440366f, 6.1892447f);
            pathInstancePath2.cubicTo(12.187761f, 8.674805f, 10.82563f, 11.074067f, 8.938261f, 11.51311f);
            pathInstancePath2.lineTo(8.840975f, 11.531271f);
            pathInstancePath2.lineTo(8.637804f, 11.553719f);
            pathInstancePath2.lineTo(8.456257f, 11.566079f);
            pathInstancePath2.lineTo(8.2f, 11.576f);
            pathInstancePath2.lineTo(8.2f, 19.794f);
            pathInstancePath2.lineTo(14.0f, 19.796f);
            pathInstancePath2.lineTo(14.0f, 20.996f);
            pathInstancePath2.lineTo(4.35f, 20.992437f);
            pathInstancePath2.cubicTo(3.7978618f, 20.991854f, 3.3503754f, 20.5442f, 3.35f, 19.992062f);
            pathInstancePath2.lineTo(3.35f, 11.411823f);
            pathInstancePath2.cubicTo(3.35f, 10.859539f, 3.7977152f, 10.411823f, 4.35f, 10.411823f);
            pathInstancePath2.lineTo(6.791204f, 10.411823f);
            pathInstancePath2.lineTo(8.053139f, 10.382094f);
            pathInstancePath2.lineTo(8.470286f, 10.363713f);
            pathInstancePath2.lineTo(8.638076f, 10.349261f);
            pathInstancePath2.lineTo(8.666373f, 10.344317f);
            pathInstancePath2.lineTo(8.666373f, 10.344317f);
            pathInstancePath2.cubicTo(10.021544f, 10.029075f, 11.056473f, 7.9378824f, 11.246515f, 6.067915f);
            pathInstancePath2.lineTo(11.256829f, 5.907949f);
            pathInstancePath2.lineTo(11.278582f, 5.335525f);
            pathInstancePath2.lineTo(11.300713f, 5.060455f);
            pathInstancePath2.cubicTo(11.373992f, 4.352575f, 11.599814f, 3.5204237f, 12.381148f, 3.1774807f);
            pathInstancePath2.cubicTo(14.434894f, 2.276051f, 15.767029f, 5.012321f, 15.654308f, 6.7972217f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(7.0f, 11.607f);
            pathInstancePath2.lineTo(6.791204f, 11.611823f);
            pathInstancePath2.lineTo(4.549f, 11.611f);
            pathInstancePath2.lineTo(4.549f, 19.792f);
            pathInstancePath2.lineTo(7.0f, 19.793f);
            pathInstancePath2.lineTo(7.0f, 11.607f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(22.0f, 18.1f);
            pathInstancePath2.lineTo(22.0f, 19.3f);
            pathInstancePath2.lineTo(15.5f, 19.3f);
            pathInstancePath2.lineTo(15.5f, 18.1f);
            pathInstancePath2.lineTo(22.0f, 18.1f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(22.0f, 15.4f);
            pathInstancePath2.lineTo(22.0f, 16.6f);
            pathInstancePath2.lineTo(15.5f, 16.6f);
            pathInstancePath2.lineTo(15.5f, 15.4f);
            pathInstancePath2.lineTo(22.0f, 15.4f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
