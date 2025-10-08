package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_location_regular extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.0652f, 21.2432f);
            pathInstancePath.cubicTo(12.063f, 21.2412f, 12.0609f, 21.2393f, 12.0587f, 21.2375f);
            pathInstancePath.lineTo(12.0652f, 21.2432f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.2468f, 20.9686f);
            pathInstancePath.cubicTo(12.4829f, 20.7558f, 12.7473f, 20.5078f, 13.0328f, 20.2279f);
            pathInstancePath.cubicTo(13.8506f, 19.4261f, 14.6689f, 18.5335f, 15.4302f, 17.5769f);
            pathInstancePath.cubicTo(17.4693f, 15.0144f, 18.7114f, 12.4871f, 18.7955f, 10.2397f);
            pathInstancePath.cubicTo(18.7985f, 10.1593f, 18.8f, 10.0794f, 18.8f, 10.0f);
            pathInstancePath.cubicTo(18.8f, 6.24446f, 15.7555f, 3.2f, 12.0f, 3.2f);
            pathInstancePath.cubicTo(8.24446f, 3.2f, 5.2f, 6.24446f, 5.2f, 10.0f);
            pathInstancePath.cubicTo(5.2f, 10.0794f, 5.20151f, 10.1593f, 5.20451f, 10.2397f);
            pathInstancePath.cubicTo(5.28861f, 12.4871f, 6.53066f, 15.0144f, 8.56983f, 17.5769f);
            pathInstancePath.cubicTo(9.33111f, 18.5335f, 10.1494f, 19.4261f, 10.9672f, 20.2279f);
            pathInstancePath.cubicTo(11.2527f, 20.5078f, 11.5171f, 20.7558f, 11.7532f, 20.9686f);
            pathInstancePath.cubicTo(11.8635f, 21.0681f, 11.947f, 21.1414f, 12.0f, 21.187f);
            pathInstancePath.cubicTo(12.053f, 21.1414f, 12.1365f, 21.0681f, 12.2468f, 20.9686f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.2617f, 22.1345f);
            pathInstancePath.cubicTo(11.2617f, 22.1345f, 4.0f, 16.0183f, 4.0f, 10.0f);
            pathInstancePath.cubicTo(4.0f, 5.58172f, 7.58172f, 2.0f, 12.0f, 2.0f);
            pathInstancePath.cubicTo(16.4183f, 2.0f, 20.0f, 5.58172f, 20.0f, 10.0f);
            pathInstancePath.cubicTo(20.0f, 16.0183f, 12.7383f, 22.1345f, 12.7383f, 22.1345f);
            pathInstancePath.cubicTo(12.3336f, 22.506f, 11.6695f, 22.502f, 11.2617f, 22.1345f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 12.8f);
            pathInstancePath.cubicTo(13.5464f, 12.8f, 14.8f, 11.5464f, 14.8f, 10.0f);
            pathInstancePath.cubicTo(14.8f, 8.4536f, 13.5464f, 7.2f, 12.0f, 7.2f);
            pathInstancePath.cubicTo(10.4536f, 7.2f, 9.2f, 8.4536f, 9.2f, 10.0f);
            pathInstancePath.cubicTo(9.2f, 11.5464f, 10.4536f, 12.8f, 12.0f, 12.8f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 14.0f);
            pathInstancePath.cubicTo(9.79086f, 14.0f, 8.0f, 12.2091f, 8.0f, 10.0f);
            pathInstancePath.cubicTo(8.0f, 7.79086f, 9.79086f, 6.0f, 12.0f, 6.0f);
            pathInstancePath.cubicTo(14.2091f, 6.0f, 16.0f, 7.79086f, 16.0f, 10.0f);
            pathInstancePath.cubicTo(16.0f, 12.2091f, 14.2091f, 14.0f, 12.0f, 14.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
