package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_hdr extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 30;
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
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.32812f, 20.0f);
        pathInstancePath.lineTo(3.39258f, 20.0f);
        pathInstancePath.lineTo(3.39258f, 15.8438f);
        pathInstancePath.lineTo(7.83594f, 15.8438f);
        pathInstancePath.lineTo(7.83594f, 20.0f);
        pathInstancePath.lineTo(9.90039f, 20.0f);
        pathInstancePath.lineTo(9.90039f, 10.1357f);
        pathInstancePath.lineTo(7.83594f, 10.1357f);
        pathInstancePath.lineTo(7.83594f, 14.1416f);
        pathInstancePath.lineTo(3.39258f, 14.1416f);
        pathInstancePath.lineTo(3.39258f, 10.1357f);
        pathInstancePath.lineTo(1.32812f, 10.1357f);
        pathInstancePath.lineTo(1.32812f, 20.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.541f, 20.0f);
        pathInstancePath.lineTo(15.3076f, 20.0f);
        pathInstancePath.cubicTo(18.2676f, 20.0f, 20.0107f, 18.1611f, 20.0107f, 15.0303f);
        pathInstancePath.lineTo(20.0107f, 15.0166f);
        pathInstancePath.cubicTo(20.0107f, 11.8926f, 18.2607f, 10.1357f, 15.3076f, 10.1357f);
        pathInstancePath.lineTo(11.541f, 10.1357f);
        pathInstancePath.lineTo(11.541f, 20.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.6055f, 18.291f);
        pathInstancePath.lineTo(13.6055f, 11.8379f);
        pathInstancePath.lineTo(15.0615f, 11.8379f);
        pathInstancePath.cubicTo(16.873f, 11.8379f, 17.9053f, 12.9658f, 17.9053f, 15.0234f);
        pathInstancePath.lineTo(17.9053f, 15.0371f);
        pathInstancePath.cubicTo(17.9053f, 17.1699f, 16.9072f, 18.291f, 15.0615f, 18.291f);
        pathInstancePath.lineTo(13.6055f, 18.291f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.3438f, 20.0f);
        pathInstancePath.lineTo(23.4082f, 20.0f);
        pathInstancePath.lineTo(23.4082f, 16.4248f);
        pathInstancePath.lineTo(25.0625f, 16.4248f);
        pathInstancePath.lineTo(26.9014f, 20.0f);
        pathInstancePath.lineTo(29.2393f, 20.0f);
        pathInstancePath.lineTo(27.1611f, 16.1172f);
        pathInstancePath.cubicTo(28.2549f, 15.6865f, 28.9453f, 14.6064f, 28.9453f, 13.3076f);
        pathInstancePath.lineTo(28.9453f, 13.2939f);
        pathInstancePath.cubicTo(28.9453f, 11.3115f, 27.6328f, 10.1357f, 25.418f, 10.1357f);
        pathInstancePath.lineTo(21.3438f, 10.1357f);
        pathInstancePath.lineTo(21.3438f, 20.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.4082f, 14.8594f);
        pathInstancePath.lineTo(23.4082f, 11.749f);
        pathInstancePath.lineTo(25.165f, 11.749f);
        pathInstancePath.cubicTo(26.1836f, 11.749f, 26.833f, 12.3506f, 26.833f, 13.2939f);
        pathInstancePath.lineTo(26.833f, 13.3076f);
        pathInstancePath.cubicTo(26.833f, 14.2783f, 26.2178f, 14.8594f, 25.1924f, 14.8594f);
        pathInstancePath.lineTo(23.4082f, 14.8594f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
