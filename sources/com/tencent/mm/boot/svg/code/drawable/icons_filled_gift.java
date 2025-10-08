package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_gift extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            paintInstancePaint3.setColor(-2112620);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.8f, 17.3334f);
            pathInstancePath.cubicTo(12.8f, 15.5654f, 14.232f, 14.1334f, 16.0f, 14.1334f);
            pathInstancePath.cubicTo(17.768f, 14.1334f, 19.2f, 15.5654f, 19.2f, 17.3334f);
            pathInstancePath.cubicTo(19.2f, 19.1014f, 17.768f, 20.5334f, 16.0f, 20.5334f);
            pathInstancePath.cubicTo(14.232f, 20.5334f, 12.8f, 19.1014f, 12.8f, 17.3334f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.2134f, 19.1734f);
            pathInstancePath.cubicTo(11.28f, 18.5441f, 11.592f, 17.9041f, 11.7334f, 17.3494f);
            pathInstancePath.cubicTo(11.7334f, 17.3441f, 11.7334f, 17.3387f, 11.7334f, 17.3334f);
            pathInstancePath.cubicTo(11.7334f, 17.3281f, 11.7334f, 17.3227f, 11.7334f, 17.3174f);
            pathInstancePath.cubicTo(11.5734f, 16.6907f, 11.192f, 15.9547f, 11.1974f, 15.2481f);
            pathInstancePath.cubicTo(11.2027f, 14.8027f, 11.4427f, 14.4027f, 11.8294f, 14.1814f);
            pathInstancePath.cubicTo(12.448f, 13.8267f, 13.2747f, 13.7867f, 13.904f, 13.6134f);
            pathInstancePath.cubicTo(14.352f, 13.1814f, 14.7787f, 12.5094f, 15.3654f, 12.1681f);
            pathInstancePath.cubicTo(15.7574f, 11.9414f, 16.24f, 11.9414f, 16.6294f, 12.1681f);
            pathInstancePath.cubicTo(17.2134f, 12.5094f, 17.6427f, 13.1814f, 18.0907f, 13.6134f);
            pathInstancePath.cubicTo(18.6667f, 13.7707f, 19.4054f, 13.8214f, 20.0f, 14.0987f);
            pathInstancePath.lineTo(25.064f, 11.1734f);
            pathInstancePath.cubicTo(26.0534f, 10.6027f, 26.664f, 9.54408f, 26.664f, 8.40275f);
            pathInstancePath.lineTo(26.664f, 6.13341f);
            pathInstancePath.cubicTo(26.664f, 4.21875f, 25.112f, 2.66675f, 23.1974f, 2.66675f);
            pathInstancePath.lineTo(8.80004f, 2.66675f);
            pathInstancePath.cubicTo(6.88537f, 2.66675f, 5.33337f, 4.21875f, 5.33337f, 6.13341f);
            pathInstancePath.lineTo(5.33337f, 22.5681f);
            pathInstancePath.lineTo(11.2134f, 19.1734f);
            pathInstancePath.close();
            pathInstancePath.moveTo(20.7867f, 15.4934f);
            pathInstancePath.cubicTo(20.72f, 16.1227f, 20.408f, 16.7627f, 20.2667f, 17.3174f);
            pathInstancePath.cubicTo(20.2667f, 17.3227f, 20.2667f, 17.3281f, 20.2667f, 17.3334f);
            pathInstancePath.cubicTo(20.2667f, 17.3387f, 20.2667f, 17.3441f, 20.2667f, 17.3494f);
            pathInstancePath.cubicTo(20.4267f, 17.9761f, 20.808f, 18.7121f, 20.8027f, 19.4187f);
            pathInstancePath.cubicTo(20.7974f, 19.8641f, 20.5574f, 20.2641f, 20.1707f, 20.4854f);
            pathInstancePath.cubicTo(19.552f, 20.8401f, 18.7254f, 20.8801f, 18.096f, 21.0534f);
            pathInstancePath.cubicTo(17.648f, 21.4854f, 17.2214f, 22.1574f, 16.6347f, 22.4987f);
            pathInstancePath.cubicTo(16.2427f, 22.7254f, 15.76f, 22.7254f, 15.3707f, 22.4987f);
            pathInstancePath.cubicTo(14.7867f, 22.1574f, 14.3574f, 21.4854f, 13.9094f, 21.0534f);
            pathInstancePath.cubicTo(13.3334f, 20.8961f, 12.5947f, 20.8454f, 12.0f, 20.5681f);
            pathInstancePath.lineTo(6.52271f, 23.7307f);
            pathInstancePath.cubicTo(5.78671f, 24.1547f, 5.33604f, 24.9387f, 5.33604f, 25.7867f);
            pathInstancePath.lineTo(5.33604f, 25.8667f);
            pathInstancePath.cubicTo(5.33604f, 27.7814f, 6.88804f, 29.3334f, 8.80271f, 29.3334f);
            pathInstancePath.lineTo(23.2027f, 29.3334f);
            pathInstancePath.cubicTo(25.1174f, 29.3334f, 26.6694f, 27.7814f, 26.6694f, 25.8667f);
            pathInstancePath.lineTo(26.6694f, 12.0987f);
            pathInstancePath.lineTo(20.7894f, 15.4934f);
            pathInstancePath.lineTo(20.7867f, 15.4934f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
