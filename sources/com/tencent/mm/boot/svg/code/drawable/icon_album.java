package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_album extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        pathInstancePath.moveTo(3.0f, 8.0f);
        pathInstancePath.cubicTo(3.0f, 5.64298f, 3.0f, 4.46447f, 3.73223f, 3.73223f);
        pathInstancePath.cubicTo(4.46447f, 3.0f, 5.64298f, 3.0f, 8.0f, 3.0f);
        pathInstancePath.lineTo(16.0f, 3.0f);
        pathInstancePath.cubicTo(18.357f, 3.0f, 19.5355f, 3.0f, 20.2678f, 3.73223f);
        pathInstancePath.cubicTo(21.0f, 4.46447f, 21.0f, 5.64298f, 21.0f, 8.0f);
        pathInstancePath.lineTo(21.0f, 16.0f);
        pathInstancePath.cubicTo(21.0f, 18.357f, 21.0f, 19.5355f, 20.2678f, 20.2678f);
        pathInstancePath.cubicTo(19.5355f, 21.0f, 18.357f, 21.0f, 16.0f, 21.0f);
        pathInstancePath.lineTo(8.0f, 21.0f);
        pathInstancePath.cubicTo(5.64298f, 21.0f, 4.46447f, 21.0f, 3.73223f, 20.2678f);
        pathInstancePath.cubicTo(3.0f, 19.5355f, 3.0f, 18.357f, 3.0f, 16.0f);
        pathInstancePath.lineTo(3.0f, 8.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.0f, 4.2f);
        pathInstancePath.lineTo(16.0f, 4.2f);
        pathInstancePath.cubicTo(17.2124f, 4.2f, 18.001f, 4.20255f, 18.5833f, 4.28083f);
        pathInstancePath.cubicTo(19.131f, 4.35447f, 19.3132f, 4.47477f, 19.4192f, 4.58076f);
        pathInstancePath.cubicTo(19.5252f, 4.68675f, 19.6455f, 4.869f, 19.7192f, 5.41672f);
        pathInstancePath.cubicTo(19.7975f, 5.99896f, 19.8f, 6.78756f, 19.8f, 8.0f);
        pathInstancePath.lineTo(19.8f, 16.0f);
        pathInstancePath.cubicTo(19.8f, 17.2124f, 19.7975f, 18.001f, 19.7192f, 18.5833f);
        pathInstancePath.cubicTo(19.6455f, 19.131f, 19.5252f, 19.3132f, 19.4192f, 19.4192f);
        pathInstancePath.cubicTo(19.3132f, 19.5252f, 19.131f, 19.6455f, 18.5833f, 19.7192f);
        pathInstancePath.cubicTo(18.001f, 19.7975f, 17.2124f, 19.8f, 16.0f, 19.8f);
        pathInstancePath.lineTo(8.0f, 19.8f);
        pathInstancePath.cubicTo(6.78756f, 19.8f, 5.99896f, 19.7975f, 5.41672f, 19.7192f);
        pathInstancePath.cubicTo(4.869f, 19.6455f, 4.68675f, 19.5252f, 4.58076f, 19.4192f);
        pathInstancePath.cubicTo(4.47477f, 19.3132f, 4.35447f, 19.131f, 4.28083f, 18.5833f);
        pathInstancePath.cubicTo(4.20255f, 18.001f, 4.2f, 17.2124f, 4.2f, 16.0f);
        pathInstancePath.lineTo(4.2f, 8.0f);
        pathInstancePath.cubicTo(4.2f, 6.78756f, 4.20255f, 5.99896f, 4.28083f, 5.41672f);
        pathInstancePath.cubicTo(4.35447f, 4.869f, 4.47477f, 4.68675f, 4.58076f, 4.58076f);
        pathInstancePath.cubicTo(4.68675f, 4.47477f, 4.869f, 4.35447f, 5.41672f, 4.28083f);
        pathInstancePath.cubicTo(5.99896f, 4.20255f, 6.78756f, 4.2f, 8.0f, 4.2f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.7341f, 9.25596f);
        pathInstancePath2.cubicTo(14.7942f, 8.48991f, 13.8543f, 8.59314f, 13.1534f, 7.85969f);
        pathInstancePath2.cubicTo(12.9524f, 7.64237f, 12.8437f, 7.38702f, 12.8111f, 7.11537f);
        pathInstancePath2.cubicTo(12.7514f, 6.78396f, 12.4037f, 6.71876f, 12.1809f, 6.85459f);
        pathInstancePath2.cubicTo(12.1646f, 6.86545f, 12.1538f, 6.87632f, 12.1375f, 6.88719f);
        pathInstancePath2.cubicTo(12.1049f, 6.91435f, 12.0777f, 6.94695f, 12.056f, 6.97955f);
        pathInstancePath2.cubicTo(11.9419f, 7.1371f, 11.8658f, 7.37072f, 11.8658f, 7.6967f);
        pathInstancePath2.lineTo(11.8658f, 12.0322f);
        pathInstancePath2.cubicTo(11.8386f, 13.4122f, 11.605f, 13.3741f, 10.4043f, 13.6784f);
        pathInstancePath2.cubicTo(9.46444f, 13.9174f, 8.6821f, 14.5477f, 8.68753f, 15.5147f);
        pathInstancePath2.cubicTo(8.69296f, 16.4818f, 9.54594f, 17.2859f, 10.5347f, 17.2587f);
        pathInstancePath2.cubicTo(12.985f, 17.1935f, 12.9524f, 14.6455f, 12.947f, 13.5915f);
        pathInstancePath2.lineTo(12.947f, 9.73949f);
        pathInstancePath2.cubicTo(12.947f, 9.1962f, 13.3164f, 9.33202f, 14.0118f, 9.58737f);
        pathInstancePath2.lineTo(14.0064f, 9.58737f);
        pathInstancePath2.cubicTo(14.1096f, 9.61997f, 14.2129f, 9.658f, 14.3161f, 9.68516f);
        pathInstancePath2.cubicTo(14.805f, 9.88075f, 15.3646f, 10.1144f, 15.5439f, 10.5925f);
        pathInstancePath2.cubicTo(15.7721f, 11.3151f, 15.2886f, 11.9724f, 14.5823f, 12.3039f);
        pathInstancePath2.cubicTo(14.4791f, 12.3527f, 14.5171f, 12.5103f, 14.6312f, 12.5103f);
        pathInstancePath2.cubicTo(16.2176f, 12.5049f, 17.201f, 10.3969f, 15.7287f, 9.25596f);
        pathInstancePath2.lineTo(15.7341f, 9.25596f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
