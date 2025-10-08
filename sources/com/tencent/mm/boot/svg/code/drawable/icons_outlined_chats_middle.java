package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_chats_middle extends c {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16726153);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(26.00236f, 54.803513f);
            pathInstancePath.lineTo(27.321718f, 55.185577f);
            pathInstancePath.cubicTo(30.085625f, 55.985954f, 33.006626f, 56.4f, 36.0f, 56.4f);
            pathInstancePath.cubicTo(50.69829f, 56.4f, 62.4f, 46.45355f, 62.4f, 34.5f);
            pathInstancePath.cubicTo(62.4f, 22.546453f, 50.69829f, 12.6f, 36.0f, 12.6f);
            pathInstancePath.cubicTo(21.30171f, 12.6f, 9.6f, 22.546453f, 9.6f, 34.5f);
            pathInstancePath.cubicTo(9.6f, 40.72777f, 12.770791f, 46.57829f, 18.301785f, 50.73409f);
            pathInstancePath.lineTo(19.95378f, 51.97534f);
            pathInstancePath.lineTo(19.24858f, 58.042023f);
            pathInstancePath.lineTo(26.00236f, 54.803513f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 60.0f);
            pathInstancePath.cubicTo(32.61305f, 60.0f, 29.357191f, 59.52292f, 26.320362f, 58.64351f);
            pathInstancePath.lineTo(17.371504f, 62.934578f);
            pathInstancePath.cubicTo(17.116058f, 63.057068f, 16.831148f, 63.104713f, 16.54975f, 63.072006f);
            pathInstancePath.cubicTo(15.726863f, 62.976353f, 15.137323f, 62.231728f, 15.232977f, 61.40884f);
            pathInstancePath.lineTo(16.139269f, 53.6122f);
            pathInstancePath.cubicTo(9.920994f, 48.94f, 6.0f, 42.109215f, 6.0f, 34.5f);
            pathInstancePath.cubicTo(6.0f, 20.416739f, 19.431458f, 9.0f, 36.0f, 9.0f);
            pathInstancePath.cubicTo(52.568542f, 9.0f, 66.0f, 20.416739f, 66.0f, 34.5f);
            pathInstancePath.cubicTo(66.0f, 48.58326f, 52.568542f, 60.0f, 36.0f, 60.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
