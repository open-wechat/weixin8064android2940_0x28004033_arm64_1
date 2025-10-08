package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_duddle extends c {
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(44.430546f, 20.098555f);
            pathInstancePath2.cubicTo(35.796257f, 22.485422f, 23.661943f, 32.74663f, 16.620869f, 46.05238f);
            pathInstancePath2.lineTo(12.643434f, 43.94762f);
            pathInstancePath2.cubicTo(20.245993f, 29.580816f, 33.361794f, 18.48963f, 43.231533f, 15.761231f);
            pathInstancePath2.cubicTo(47.055542f, 14.704119f, 50.05951f, 15.430939f, 50.94257f, 18.308987f);
            pathInstancePath2.cubicTo(51.626526f, 20.53812f, 50.546776f, 23.27621f, 48.298676f, 26.003262f);
            pathInstancePath2.cubicTo(44.513027f, 30.595423f, 40.259773f, 37.587383f, 38.06009f, 42.7219f);
            pathInstancePath2.cubicTo(37.80053f, 43.327766f, 37.57674f, 43.892372f, 37.3912f, 44.407986f);
            pathInstancePath2.cubicTo(42.81765f, 40.3719f, 46.63874f, 38.876896f, 49.13517f, 40.479836f);
            pathInstancePath2.cubicTo(51.517227f, 42.009335f, 51.378086f, 44.97728f, 49.62865f, 48.784992f);
            pathInstancePath2.cubicTo(50.701393f, 48.220657f, 52.006596f, 47.471478f, 53.518982f, 46.542164f);
            pathInstancePath2.lineTo(55.874874f, 50.37619f);
            pathInstancePath2.cubicTo(51.87137f, 52.836224f, 49.154423f, 54.184273f, 47.411106f, 54.478592f);
            pathInstancePath2.cubicTo(43.4441f, 55.14833f, 42.811646f, 51.909317f, 44.601807f, 48.72885f);
            pathInstancePath2.cubicTo(45.55203f, 47.040653f, 46.138824f, 45.60154f, 46.326122f, 44.58755f);
            pathInstancePath2.cubicTo(46.3457f, 44.481575f, 46.359947f, 44.385365f, 46.36971f, 44.29958f);
            pathInstancePath2.cubicTo(45.48328f, 44.54977f, 42.980667f, 45.798183f, 39.469227f, 48.4765f);
            pathInstancePath2.cubicTo(36.263023f, 50.922f, 33.275475f, 51.461197f, 32.392006f, 48.005173f);
            pathInstancePath2.cubicTo(31.978731f, 46.388496f, 32.57282f, 44.103054f, 33.9237f, 40.949825f);
            pathInstancePath2.cubicTo(36.29147f, 35.422955f, 40.768135f, 28.063726f, 44.826424f, 23.140837f);
            pathInstancePath2.cubicTo(46.042713f, 21.665424f, 46.621895f, 20.39011f, 46.656567f, 19.821276f);
            pathInstancePath2.cubicTo(46.21567f, 19.744463f, 45.457436f, 19.814678f, 44.430546f, 20.098555f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
