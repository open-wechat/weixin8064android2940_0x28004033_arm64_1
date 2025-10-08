package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wechat_pay_medium extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(5.1001f, 20.4315f);
                pathInstancePath.cubicTo(5.04821f, 20.8243f, 5.45199f, 21.1185f, 5.80999f, 20.9488f);
                pathInstancePath.lineTo(8.76815f, 19.5463f);
                pathInstancePath.cubicTo(9.78194f, 19.8404f, 10.869f, 20.0f, 12.0f, 20.0f);
                pathInstancePath.cubicTo(17.5228f, 20.0f, 22.0f, 16.1944f, 22.0f, 11.5f);
                pathInstancePath.cubicTo(22.0f, 6.80558f, 17.5228f, 3.0f, 12.0f, 3.0f);
                pathInstancePath.cubicTo(6.47715f, 3.0f, 2.0f, 6.80558f, 2.0f, 11.5f);
                pathInstancePath.cubicTo(2.0f, 14.0581f, 3.32945f, 16.3523f, 5.43312f, 17.9105f);
                pathInstancePath.lineTo(5.1001f, 20.4315f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.82784f, 18.8062f);
                pathInstancePath.lineTo(7.0359f, 17.2311f);
                pathInstancePath.lineTo(6.32596f, 16.7052f);
                pathInstancePath.cubicTo(4.54095f, 15.383f, 3.5f, 13.5092f, 3.5f, 11.5f);
                pathInstancePath.cubicTo(3.5f, 7.85334f, 7.06775f, 4.5f, 12.0f, 4.5f);
                pathInstancePath.cubicTo(14.9155f, 4.5f, 17.3542f, 5.67168f, 18.8611f, 7.38304f);
                pathInstancePath.lineTo(10.303f, 11.2123f);
                pathInstancePath.cubicTo(9.97563f, 11.3598f, 9.59424f, 11.3205f, 9.30386f, 11.1092f);
                pathInstancePath.lineTo(6.8974f, 9.35812f);
                pathInstancePath.cubicTo(6.56664f, 9.11744f, 6.13059f, 9.46971f, 6.29638f, 9.84367f);
                pathInstancePath.lineTo(8.32891f, 14.407f);
                pathInstancePath.cubicTo(8.52538f, 14.8481f, 9.06491f, 15.0159f, 9.47692f, 14.7641f);
                pathInstancePath.lineTo(19.6826f, 8.52602f);
                pathInstancePath.cubicTo(20.2105f, 9.4464f, 20.5f, 10.4613f, 20.5f, 11.5f);
                pathInstancePath.cubicTo(20.5f, 15.1467f, 16.9323f, 18.5f, 12.0f, 18.5f);
                pathInstancePath.cubicTo(11.0102f, 18.5f, 10.0638f, 18.3603f, 9.18609f, 18.1057f);
                pathInstancePath.lineTo(8.63967f, 17.9472f);
                pathInstancePath.lineTo(6.82784f, 18.8062f);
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
