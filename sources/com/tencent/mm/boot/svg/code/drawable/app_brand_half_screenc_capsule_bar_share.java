package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_half_screenc_capsule_bar_share extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(13.003701f, 2.9980292f);
                pathInstancePath2.cubicTo(13.267266f, 2.9980292f, 13.520174f, 3.1020815f, 13.707429f, 3.2875595f);
                pathInstancePath2.lineTo(20.878723f, 10.3907995f);
                pathInstancePath2.cubicTo(21.240923f, 10.74956f, 21.271357f, 11.316653f, 20.968204f, 11.710394f);
                pathInstancePath2.lineTo(20.878723f, 11.811739f);
                pathInstancePath2.lineTo(13.707429f, 18.91498f);
                pathInstancePath2.cubicTo(13.315047f, 19.303637f, 12.68189f, 19.30062f, 12.293232f, 18.908237f);
                pathInstancePath2.cubicTo(12.107754f, 18.720982f, 12.003701f, 18.468075f, 12.003701f, 18.20451f);
                pathInstancePath2.lineTo(12.003701f, 14.921581f);
                pathInstancePath2.cubicTo(9.665079f, 15.109543f, 6.2516403f, 16.491343f, 4.4758644f, 20.821827f);
                pathInstancePath2.cubicTo(4.180841f, 21.541285f, 3.457108f, 21.535069f, 3.2995987f, 20.60254f);
                pathInstancePath2.cubicTo(2.0531158f, 13.222767f, 6.2516403f, 8.214798f, 12.003701f, 7.3083787f);
                pathInstancePath2.lineTo(12.003701f, 3.9980292f);
                pathInstancePath2.cubicTo(12.003701f, 3.4457445f, 12.451417f, 2.9980292f, 13.003701f, 2.9980292f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(13.203f, 4.478f);
                pathInstancePath2.lineTo(13.203702f, 8.334088f);
                pathInstancePath2.lineTo(12.190495f, 8.493752f);
                pathInstancePath2.cubicTo(7.364929f, 9.254172f, 4.214323f, 13.013382f, 4.2834125f, 18.252748f);
                pathInstancePath2.lineTo(4.29f, 18.54f);
                pathInstancePath2.lineTo(4.3153105f, 18.498507f);
                pathInstancePath2.cubicTo(6.0892243f, 15.641751f, 8.769406f, 14.066792f, 11.62178f, 13.75265f);
                pathInstancePath2.lineTo(11.907564f, 13.725438f);
                pathInstancePath2.lineTo(13.203702f, 13.6212635f);
                pathInstancePath2.lineTo(13.203f, 17.724f);
                pathInstancePath2.lineTo(19.891f, 11.101f);
                pathInstancePath2.lineTo(13.203f, 4.478f);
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
