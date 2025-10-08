package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_makeup_icon extends c {
    private final int width = 28;
    private final int height = 28;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 28;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(21.393475f, 19.916027f);
                pathInstancePath.cubicTo(21.754166f, 20.79997f, 22.094404f, 21.4155f, 22.414192f, 21.762617f);
                pathInstancePath.cubicTo(22.733978f, 22.109735f, 23.301043f, 22.479053f, 24.115387f, 22.870573f);
                pathInstancePath.cubicTo(23.281107f, 23.283731f, 22.714043f, 23.65305f, 22.414192f, 23.978527f);
                pathInstancePath.cubicTo(22.114342f, 24.304005f, 21.774101f, 24.919535f, 21.393475f, 25.825117f);
                pathInstancePath.cubicTo(21.007917f, 24.914185f, 20.667679f, 24.298655f, 20.372757f, 23.978527f);
                pathInstancePath.cubicTo(20.077835f, 23.6584f, 19.510769f, 23.289082f, 18.671562f, 22.870573f);
                pathInstancePath.cubicTo(19.505693f, 22.457575f, 20.07276f, 22.088255f, 20.372757f, 21.762617f);
                pathInstancePath.cubicTo(20.672754f, 21.43698f, 21.012995f, 20.82145f, 21.393475f, 19.916027f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.07479f, 13.782683f);
                pathInstancePath.cubicTo(11.536113f, 14.533325f, 12.080361f, 15.220472f, 12.707535f, 15.844125f);
                pathInstancePath.cubicTo(13.334709f, 16.467777f, 14.025736f, 17.008968f, 14.780616f, 17.467701f);
                pathInstancePath.lineTo(6.2345343f, 25.103613f);
                pathInstancePath.cubicTo(5.4790735f, 25.80621f, 4.299433f, 25.786598f, 3.5680127f, 25.059284f);
                pathInstancePath.cubicTo(2.8343434f, 24.329735f, 2.8081083f, 23.155201f, 3.5084786f, 22.393978f);
                pathInstancePath.lineTo(11.07479f, 13.782683f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.496209f, 4.3632216f);
                pathInstancePath.cubicTo(15.673296f, 4.4045076f, 15.841835f, 4.476035f, 15.994328f, 4.574621f);
                pathInstancePath.cubicTo(16.372038f, 4.8188105f, 16.882631f, 5.175778f, 17.526108f, 5.6455245f);
                pathInstancePath.cubicTo(17.458948f, 5.8142138f, 17.338037f, 6.5576506f, 17.163378f, 7.875835f);
                pathInstancePath.cubicTo(18.211758f, 7.3661733f, 18.85517f, 7.0514855f, 19.093607f, 6.9317718f);
                pathInstancePath.cubicTo(19.600437f, 7.367272f, 19.768265f, 7.525198f, 20.257212f, 8.010294f);
                pathInstancePath.lineTo(20.432995f, 8.184939f);
                pathInstancePath.cubicTo(21.064613f, 8.813012f, 21.150242f, 8.902667f, 21.669514f, 9.507677f);
                pathInstancePath.cubicTo(21.52208f, 9.818608f, 21.222418f, 10.477045f, 20.77053f, 11.482988f);
                pathInstancePath.cubicTo(22.018696f, 11.198549f, 22.762114f, 11.044448f, 23.00078f, 11.020683f);
                pathInstancePath.cubicTo(23.274607f, 11.394023f, 23.851942f, 12.253206f, 24.10406f, 12.638811f);
                pathInstancePath.cubicTo(24.57741f, 13.362715f, 24.37094f, 14.331118f, 23.642927f, 14.801778f);
                pathInstancePath.cubicTo(23.490435f, 14.900365f, 23.321896f, 14.971892f, 23.144808f, 15.013178f);
                pathInstancePath.lineTo(15.794033f, 16.459486f);
                pathInstancePath.cubicTo(15.387561f, 16.372875f, 14.756321f, 15.916185f, 13.900313f, 15.089414f);
                pathInstancePath.lineTo(13.681629f, 14.875011f);
                pathInstancePath.cubicTo(12.713706f, 13.912522f, 12.182565f, 13.212341f, 12.088208f, 12.774468f);
                pathInstancePath.lineTo(13.606569f, 5.5285325f);
                pathInstancePath.cubicTo(13.804743f, 4.6878424f, 14.650783f, 4.1661196f, 15.496209f, 4.3632216f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.912097f, 2.0f);
                pathInstancePath.cubicTo(7.339378f, 3.0471327f, 7.7424307f, 3.7762995f, 8.121254f, 4.1875f);
                pathInstancePath.cubicTo(8.500078f, 4.5987005f, 9.171832f, 5.0362005f, 10.136517f, 5.5f);
                pathInstancePath.cubicTo(9.148216f, 5.9894342f, 8.476461f, 6.4269342f, 8.121254f, 6.8125f);
                pathInstancePath.cubicTo(7.766047f, 7.1980658f, 7.3629947f, 7.9272327f, 6.912097f, 9.0f);
                pathInstancePath.cubicTo(6.455361f, 7.920895f, 6.0523086f, 7.1917286f, 5.7029395f, 6.8125f);
                pathInstancePath.cubicTo(5.3535705f, 6.4332714f, 4.6818166f, 5.9957714f, 3.6876771f, 5.5f);
                pathInstancePath.cubicTo(4.675803f, 5.0107555f, 5.347557f, 4.5732555f, 5.7029395f, 4.1875f);
                pathInstancePath.cubicTo(6.058322f, 3.8017442f, 6.4613743f, 3.0725775f, 6.912097f, 2.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
