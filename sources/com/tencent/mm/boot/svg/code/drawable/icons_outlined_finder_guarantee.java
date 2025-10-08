package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_finder_guarantee extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(19.085281f, 11.3f);
                pathInstancePath.lineTo(20.114f, 13.785f);
                pathInstancePath.lineTo(22.6f, 14.814718f);
                pathInstancePath.lineTo(21.57f, 17.3f);
                pathInstancePath.lineTo(22.6f, 19.785282f);
                pathInstancePath.lineTo(20.114f, 20.815f);
                pathInstancePath.lineTo(19.085281f, 23.3f);
                pathInstancePath.lineTo(16.601f, 22.27f);
                pathInstancePath.lineTo(14.114718f, 23.3f);
                pathInstancePath.lineTo(13.085f, 20.814f);
                pathInstancePath.lineTo(10.6f, 19.785282f);
                pathInstancePath.lineTo(11.629f, 17.3f);
                pathInstancePath.lineTo(10.6f, 14.814718f);
                pathInstancePath.lineTo(13.085f, 13.785f);
                pathInstancePath.lineTo(14.114718f, 11.3f);
                pathInstancePath.lineTo(16.6f, 12.329f);
                pathInstancePath.lineTo(19.085281f, 11.3f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.9f, 2.0f);
                pathInstancePath.cubicTo(13.094873f, 2.0f, 14.888303f, 3.7272098f, 14.99498f, 5.895662f);
                pathInstancePath.lineTo(15.0f, 6.1002073f);
                pathInstancePath.lineTo(15.0f, 7.810186f);
                pathInstancePath.cubicTo(15.0f, 8.378009f, 14.8549595f, 9.064487f, 14.619086f, 9.721629f);
                pathInstancePath.lineTo(12.666573f, 9.722405f);
                pathInstancePath.cubicTo(12.936394f, 9.18022f, 13.148006f, 8.503905f, 13.1917f, 7.9933066f);
                pathInstancePath.lineTo(13.2f, 7.810186f);
                pathInstancePath.lineTo(13.2f, 6.1002073f);
                pathInstancePath.cubicTo(13.2f, 4.8308916f, 12.169283f, 3.8f, 10.9f, 3.8f);
                pathInstancePath.cubicTo(9.684916f, 3.8f, 8.686417f, 4.7475257f, 8.605318f, 5.9423842f);
                pathInstancePath.lineTo(8.6f, 6.0995803f);
                pathInstancePath.lineTo(8.6f, 7.8092904f);
                pathInstancePath.cubicTo(8.6f, 8.490754f, 8.986784f, 9.600282f, 9.421697f, 10.211891f);
                pathInstancePath.lineTo(9.531231f, 10.353884f);
                pathInstancePath.lineTo(9.892763f, 10.782385f);
                pathInstancePath.cubicTo(10.038452f, 10.95506f, 10.162149f, 11.135617f, 10.264423f, 11.321381f);
                pathInstancePath.lineTo(10.338748f, 14.021461f);
                pathInstancePath.cubicTo(10.08699f, 14.52508f, 9.680304f, 14.967156f, 9.132157f, 15.284082f);
                pathInstancePath.lineTo(8.919998f, 15.396938f);
                pathInstancePath.lineTo(3.259645f, 18.159128f);
                pathInstancePath.cubicTo(3.2344224f, 18.171436f, 3.1473832f, 18.305244f, 3.1135764f, 18.376564f);
                pathInstancePath.lineTo(3.105f, 18.399f);
                pathInstancePath.lineTo(8.999f, 18.399f);
                pathInstancePath.lineTo(8.999f, 20.2f);
                pathInstancePath.lineTo(2.4014297f, 20.2f);
                pathInstancePath.cubicTo(1.8344731f, 20.2f, 1.3663678f, 19.774776f, 1.3064736f, 19.221884f);
                pathInstancePath.lineTo(1.3f, 19.101562f);
                pathInstancePath.lineTo(1.3f, 18.415462f);
                pathInstancePath.cubicTo(1.3f, 17.740154f, 1.7531078f, 16.969309f, 2.3420715f, 16.611605f);
                pathInstancePath.lineTo(2.4702418f, 16.541462f);
                pathInstancePath.lineTo(8.130595f, 13.779273f);
                pathInstancePath.cubicTo(8.852521f, 13.426981f, 9.045517f, 12.683131f, 8.601926f, 12.053035f);
                pathInstancePath.lineTo(8.5170145f, 11.943125f);
                pathInstancePath.lineTo(8.155482f, 11.514624f);
                pathInstancePath.cubicTo(7.451301f, 10.680003f, 6.8761177f, 9.176112f, 6.8069706f, 8.032833f);
                pathInstancePath.lineTo(6.8f, 7.8092904f);
                pathInstancePath.lineTo(6.8f, 6.0995803f);
                pathInstancePath.cubicTo(6.8f, 3.8374517f, 8.63812f, 2.0f, 10.9f, 2.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.629467f, 15.427956f);
                pathInstancePath.lineTo(16.01531f, 18.04132f);
                pathInstancePath.lineTo(14.67788f, 16.704155f);
                pathInstancePath.lineTo(13.852379f, 17.529655f);
                pathInstancePath.lineTo(16.015574f, 19.692852f);
                pathInstancePath.lineTo(19.45497f, 16.253456f);
                pathInstancePath.lineTo(18.629467f, 15.427956f);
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
