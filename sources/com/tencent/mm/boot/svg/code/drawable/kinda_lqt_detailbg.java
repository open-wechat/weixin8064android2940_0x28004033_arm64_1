package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.liteapp.r;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_lqt_detailbg extends c {
    private final int width = 750;
    private final int height = r.CTRL_INDEX;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 750;
        }
        if (i16 == 1) {
            return r.CTRL_INDEX;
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
            paintInstancePaint3.setColor(-870400);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(750.0f, 0.0f);
            pathInstancePath.lineTo(750.0f, 1334.0f);
            pathInstancePath.lineTo(0.0f, 1334.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-877312);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(68.52344f, 1334.0f);
            pathInstancePath2.lineTo(849.0469f, 377.4297f);
            pathInstancePath2.lineTo(5.891446E-14f, 199.80469f);
            pathInstancePath2.lineTo(0.0f, 1334.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.saveLayerAlpha(null, 69, 31);
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint6);
            canvas.restore();
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint7.setColor(-748799);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(801.0469f, 102.0f);
            pathInstancePath3.lineTo(-62.109375f, 375.08594f);
            pathInstancePath3.lineTo(-62.109375f, 657.77344f);
            pathInstancePath3.lineTo(785.65625f, 1323.5469f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            canvas.saveLayerAlpha(null, 39, 31);
            Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint7, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
            canvas.drawPath(pathInstancePath3, paintInstancePaint8);
            canvas.restore();
            Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint9.setColor(-25344);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(-88.0f, 1217.8438f);
            pathInstancePath4.lineTo(903.0781f, 1441.7344f);
            pathInstancePath4.lineTo(855.39844f, 671.83594f);
            pathInstancePath4.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
            canvas.saveLayerAlpha(null, 103, 31);
            Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint9, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
            canvas.drawPath(pathInstancePath4, paintInstancePaint10);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
