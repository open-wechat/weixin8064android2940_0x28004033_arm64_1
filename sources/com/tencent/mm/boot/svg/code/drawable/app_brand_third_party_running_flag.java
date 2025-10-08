package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_third_party_running_flag extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(16777215);
        paintInstancePaint5.setColor(-1);
        paintInstancePaint5.setStrokeWidth(1.2f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.72445f, 3.0f);
        pathInstancePath.cubicTo(16.5315f, 3.0f, 17.4348f, 3.0f, 18.40755f, 3.3075f);
        pathInstancePath.cubicTo(19.46955f, 3.69405f, 20.30595f, 4.53045f, 20.6925f, 5.59245f);
        pathInstancePath.cubicTo(21.0f, 6.56505f, 21.0f, 7.46865f, 21.0f, 9.27555f);
        pathInstancePath.lineTo(21.0f, 14.72445f);
        pathInstancePath.cubicTo(21.0f, 16.5315f, 21.0f, 17.4348f, 20.6925f, 18.40755f);
        pathInstancePath.cubicTo(20.30595f, 19.46955f, 19.46955f, 20.30595f, 18.40755f, 20.69235f);
        pathInstancePath.cubicTo(17.4348f, 21.0f, 16.5315f, 21.0f, 14.72445f, 21.0f);
        pathInstancePath.lineTo(9.27555f, 21.0f);
        pathInstancePath.cubicTo(7.4685f, 21.0f, 6.56505f, 21.0f, 5.59245f, 20.69235f);
        pathInstancePath.cubicTo(4.53045f, 20.30595f, 3.69405f, 19.46955f, 3.3075f, 18.40755f);
        pathInstancePath.cubicTo(3.0f, 17.4348f, 3.0f, 16.5315f, 3.0f, 14.72445f);
        pathInstancePath.lineTo(3.0f, 9.27555f);
        pathInstancePath.cubicTo(3.0f, 7.46865f, 3.0f, 6.56505f, 3.3075f, 5.59245f);
        pathInstancePath.cubicTo(3.69405f, 4.53045f, 4.53045f, 3.69405f, 5.59245f, 3.3075f);
        pathInstancePath.cubicTo(6.56505f, 3.0f, 7.4685f, 3.0f, 9.27555f, 3.0f);
        pathInstancePath.lineTo(14.72445f, 3.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
