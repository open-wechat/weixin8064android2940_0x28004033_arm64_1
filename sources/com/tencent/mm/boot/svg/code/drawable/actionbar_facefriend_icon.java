package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class actionbar_facefriend_icon extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.1f, 59.4f);
        pathInstancePath.lineTo(54.9f, 59.4f);
        pathInstancePath.lineTo(54.9f, 57.94639f);
        pathInstancePath.cubicTo(54.9f, 57.25818f, 54.19404f, 56.13006f, 53.57943f, 55.83026f);
        pathInstancePath.lineTo(36.59837f, 47.54712f);
        pathInstancePath.cubicTo(32.018623f, 45.31318f, 30.886719f, 39.90874f, 34.16801f, 36.019104f);
        pathInstancePath.lineTo(35.25261f, 34.733425f);
        pathInstancePath.cubicTo(36.906586f, 32.772804f, 38.4f, 28.693172f, 38.4f, 26.130558f);
        pathInstancePath.lineTo(38.4f, 21.000622f);
        pathInstancePath.cubicTo(38.4f, 16.364742f, 34.63677f, 12.6f, 30.0f, 12.6f);
        pathInstancePath.cubicTo(25.368927f, 12.6f, 21.6f, 16.365608f, 21.6f, 20.998741f);
        pathInstancePath.lineTo(21.6f, 26.127872f);
        pathInstancePath.cubicTo(21.6f, 28.696991f, 23.08724f, 32.76145f, 24.747236f, 34.728935f);
        pathInstancePath.lineTo(25.831833f, 36.01444f);
        pathInstancePath.cubicTo(29.11991f, 39.91158f, 27.975643f, 45.31095f, 23.402159f, 47.54276f);
        pathInstancePath.lineTo(6.4210987f, 55.82933f);
        pathInstancePath.cubicTo(5.8110514f, 56.127026f, 5.1f, 57.26603f, 5.1f, 57.94639f);
        pathInstancePath.lineTo(5.1f, 59.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.995739f, 37.050415f);
        pathInstancePath.cubicTo(19.788954f, 34.434856f, 18.0f, 29.548489f, 18.0f, 26.127872f);
        pathInstancePath.lineTo(18.0f, 20.998741f);
        pathInstancePath.cubicTo(18.0f, 14.37202f, 23.386068f, 9.0f, 30.0f, 9.0f);
        pathInstancePath.cubicTo(36.62742f, 9.0f, 42.0f, 14.378941f, 42.0f, 21.000622f);
        pathInstancePath.lineTo(42.0f, 26.130558f);
        pathInstancePath.cubicTo(42.0f, 29.547888f, 40.202797f, 34.44858f, 38.00426f, 37.054718f);
        pathInstancePath.lineTo(36.919662f, 38.340397f);
        pathInstancePath.cubicTo(35.151096f, 40.43685f, 35.703564f, 43.105194f, 38.176647f, 44.31153f);
        pathInstancePath.lineTo(55.157707f, 52.594673f);
        pathInstancePath.cubicTo(57.003605f, 53.49508f, 58.5f, 55.87551f, 58.5f, 57.94639f);
        pathInstancePath.lineTo(58.5f, 60.004684f);
        pathInstancePath.cubicTo(58.5f, 61.65895f, 57.147224f, 63.0f, 55.495712f, 63.0f);
        pathInstancePath.lineTo(4.5042887f, 63.0f);
        pathInstancePath.cubicTo(2.8450658f, 63.0f, 1.5f, 61.667267f, 1.5f, 60.004684f);
        pathInstancePath.lineTo(1.5f, 57.94639f);
        pathInstancePath.cubicTo(1.5f, 55.891125f, 2.9944527f, 53.495724f, 4.842293f, 52.593998f);
        pathInstancePath.lineTo(21.823353f, 44.30743f);
        pathInstancePath.cubicTo(24.28613f, 43.10562f, 24.858778f, 40.443787f, 23.080336f, 38.33592f);
        pathInstancePath.lineTo(21.995739f, 37.050415f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(42.77773f, 12.601175f);
        pathInstancePath2.cubicTo(43.87313f, 12.211928f, 45.052574f, 12.0f, 46.281265f, 12.0f);
        pathInstancePath2.lineTo(46.718735f, 12.0f);
        pathInstancePath2.cubicTo(52.488968f, 12.0f, 57.166668f, 16.679132f, 57.166668f, 22.426958f);
        pathInstancePath2.lineTo(57.166668f, 26.224447f);
        pathInstancePath2.cubicTo(57.166668f, 29.100399f, 55.586826f, 33.146996f, 53.64127f, 35.259216f);
        pathInstancePath2.lineTo(52.45809f, 36.54375f);
        pathInstancePath2.cubicTo(50.89642f, 38.2392f, 51.303f, 40.420994f, 53.385597f, 41.426277f);
        pathInstancePath2.lineTo(67.68544f, 48.328896f);
        pathInstancePath2.cubicTo(69.239876f, 49.07923f, 70.5f, 51.097424f, 70.5f, 52.831097f);
        pathInstancePath2.lineTo(70.5f, 54.92409f);
        pathInstancePath2.cubicTo(70.5f, 56.070583f, 69.562706f, 57.0f, 68.40664f, 57.0f);
        pathInstancePath2.lineTo(61.5f, 57.0f);
        pathInstancePath2.cubicTo(61.5f, 55.734264f, 60.82772f, 54.570892f, 59.73675f, 53.942154f);
        pathInstancePath2.lineTo(47.184334f, 46.708065f);
        pathInstancePath2.cubicTo(45.729706f, 45.869747f, 44.833332f, 44.318584f, 44.833332f, 42.63968f);
        pathInstancePath2.lineTo(44.833332f, 19.23913f);
        pathInstancePath2.cubicTo(44.833332f, 16.775564f, 44.074463f, 14.4892435f, 42.77773f, 12.601175f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(61.5f, 53.4f);
        pathInstancePath2.lineTo(66.9f, 53.4f);
        pathInstancePath2.lineTo(66.9f, 52.831097f);
        pathInstancePath2.cubicTo(66.9f, 52.475437f, 66.42734f, 51.719067f, 66.120476f, 51.570946f);
        pathInstancePath2.lineTo(51.82064f, 44.668327f);
        pathInstancePath2.cubicTo(47.562214f, 42.612762f, 46.61134f, 37.57765f, 49.810184f, 34.10478f);
        pathInstancePath2.lineTo(50.993362f, 32.820244f);
        pathInstancePath2.cubicTo(52.327118f, 31.37223f, 53.566666f, 28.196087f, 53.566666f, 26.224447f);
        pathInstancePath2.lineTo(53.566666f, 22.426958f);
        pathInstancePath2.cubicTo(53.566666f, 18.664661f, 50.498043f, 15.6f, 46.718735f, 15.6f);
        pathInstancePath2.lineTo(46.281265f, 15.6f);
        pathInstancePath2.cubicTo(45.615555f, 15.6f, 44.966045f, 15.693862f, 44.34456f, 15.876227f);
        pathInstancePath2.cubicTo(44.662544f, 16.941574f, 44.833332f, 18.070406f, 44.833332f, 19.23913f);
        pathInstancePath2.lineTo(44.833332f, 42.63968f);
        pathInstancePath2.cubicTo(44.833332f, 44.318584f, 45.729706f, 45.869747f, 47.184334f, 46.708065f);
        pathInstancePath2.lineTo(59.73675f, 53.942154f);
        pathInstancePath2.cubicTo(60.82772f, 54.570892f, 61.5f, 55.734264f, 61.5f, 56.993443f);
        pathInstancePath2.lineTo(61.5f, 53.4f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
