package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_doodle extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(16.573029f, 16.926754f);
                pathInstancePath2.lineTo(16.701107f, 16.69323f);
                pathInstancePath2.cubicTo(16.738726f, 16.622015f, 16.771893f, 16.556192f, 16.802471f, 16.492044f);
                pathInstancePath2.lineTo(16.904024f, 16.265303f);
                pathInstancePath2.cubicTo(16.930784f, 16.200449f, 16.95088f, 16.145842f, 16.965597f, 16.100037f);
                pathInstancePath2.lineTo(16.98281f, 16.038664f);
                pathInstancePath2.lineTo(16.94387f, 16.055649f);
                pathInstancePath2.cubicTo(16.726522f, 16.148457f, 16.318117f, 16.361279f, 15.743159f, 16.74706f);
                pathInstancePath2.lineTo(15.323806f, 17.037394f);
                pathInstancePath2.lineTo(14.250887f, 17.792751f);
                pathInstancePath2.cubicTo(13.830916f, 18.079798f, 13.626141f, 18.196108f, 13.315362f, 18.34445f);
                pathInstancePath2.cubicTo(12.3956f, 18.783472f, 11.509516f, 18.761793f, 10.994085f, 17.932154f);
                pathInstancePath2.lineTo(10.915831f, 17.794392f);
                pathInstancePath2.lineTo(10.859782f, 17.664839f);
                pathInstancePath2.cubicTo(10.265171f, 15.971412f, 11.106428f, 14.331756f, 13.6474085f, 10.95341f);
                pathInstancePath2.lineTo(14.527189f, 9.790741f);
                pathInstancePath2.cubicTo(16.634024f, 6.9806023f, 17.33257f, 5.68638f, 17.092798f, 5.1618648f);
                pathInstancePath2.lineTo(17.06381f, 5.1106644f);
                pathInstancePath2.lineTo(16.950562f, 5.0690084f);
                pathInstancePath2.cubicTo(14.345053f, 4.275245f, 5.932929f, 12.0644865f, 3.925004f, 16.349222f);
                pathInstancePath2.lineTo(3.8356197f, 16.547455f);
                pathInstancePath2.lineTo(2.0f, 15.753415f);
                pathInstancePath2.cubicTo(2.8347406f, 13.823707f, 5.7845845f, 10.1759f, 8.790505f, 7.4012933f);
                pathInstancePath2.lineTo(9.316054f, 6.9246445f);
                pathInstancePath2.cubicTo(12.882582f, 3.7485921f, 15.935555f, 2.249306f, 18.055056f, 3.3685892f);
                pathInstancePath2.lineTo(18.20847f, 3.455175f);
                pathInstancePath2.lineTo(18.382767f, 3.588067f);
                pathInstancePath2.cubicTo(19.416912f, 4.573392f, 19.3092f, 5.9246187f, 18.460993f, 7.5514574f);
                pathInstancePath2.lineTo(18.25623f, 7.929876f);
                pathInstancePath2.cubicTo(17.882734f, 8.593871f, 17.438951f, 9.24129f, 16.608562f, 10.353336f);
                pathInstancePath2.lineTo(15.469514f, 11.859404f);
                pathInstancePath2.cubicTo(13.780636f, 14.086036f, 12.913852f, 15.48885f, 12.733186f, 16.363907f);
                pathInstancePath2.lineTo(12.72781f, 16.393665f);
                pathInstancePath2.lineTo(12.95797f, 16.250187f);
                pathInstancePath2.cubicTo(13.044601f, 16.193563f, 13.143432f, 16.126678f, 13.261315f, 16.045143f);
                pathInstancePath2.lineTo(14.427343f, 15.22361f);
                pathInstancePath2.cubicTo(16.080923f, 14.078917f, 17.10985f, 13.654128f, 18.129395f, 14.269537f);
                pathInstancePath2.lineTo(18.262377f, 14.355733f);
                pathInstancePath2.lineTo(18.398458f, 14.469071f);
                pathInstancePath2.cubicTo(19.195583f, 15.26259f, 19.139357f, 16.237606f, 18.607851f, 17.352629f);
                pathInstancePath2.cubicTo(18.545763f, 17.48288f, 18.479776f, 17.61088f, 18.401993f, 17.753057f);
                pathInstancePath2.lineTo(18.24281f, 18.034664f);
                pathInstancePath2.lineTo(18.286173f, 18.016106f);
                pathInstancePath2.cubicTo(18.72714f, 17.812517f, 19.262877f, 17.520872f, 19.88807f, 17.14197f);
                pathInstancePath2.lineTo(20.161469f, 16.974241f);
                pathInstancePath2.lineTo(21.216143f, 18.673553f);
                pathInstancePath2.lineTo(20.70194f, 18.98717f);
                pathInstancePath2.cubicTo(18.371616f, 20.380919f, 17.000223f, 20.790165f, 16.120792f, 19.905075f);
                pathInstancePath2.cubicTo(15.619096f, 19.40015f, 15.641642f, 18.802908f, 15.909801f, 18.156067f);
                pathInstancePath2.cubicTo(15.963402f, 18.026772f, 16.027298f, 17.894672f, 16.106846f, 17.745451f);
                pathInstancePath2.lineTo(16.314756f, 17.374825f);
                pathInstancePath2.lineTo(16.573029f, 16.926754f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
