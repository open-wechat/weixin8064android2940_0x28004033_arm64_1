package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice2txt_hint_trans_eng extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-2130706433);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.0f, 3.0f);
        pathInstancePath.lineTo(20.0f, 3.0f);
        pathInstancePath.cubicTo(20.552284f, 3.0f, 21.0f, 3.4477153f, 21.0f, 4.0f);
        pathInstancePath.lineTo(21.0f, 20.0f);
        pathInstancePath.cubicTo(21.0f, 20.552284f, 20.552284f, 21.0f, 20.0f, 21.0f);
        pathInstancePath.lineTo(4.0f, 21.0f);
        pathInstancePath.cubicTo(3.4477153f, 21.0f, 3.0f, 20.552284f, 3.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 4.0f);
        pathInstancePath.cubicTo(3.0f, 3.4477153f, 3.4477153f, 3.0f, 4.0f, 3.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.0f, 8.0f);
        pathInstancePath.lineTo(6.0f, 16.0f);
        pathInstancePath.lineTo(11.856354f, 16.0f);
        pathInstancePath.lineTo(11.856354f, 14.957983f);
        pathInstancePath.lineTo(7.20442f, 14.957983f);
        pathInstancePath.lineTo(7.20442f, 12.414566f);
        pathInstancePath.lineTo(11.403315f, 12.414566f);
        pathInstancePath.lineTo(11.403315f, 11.372549f);
        pathInstancePath.lineTo(7.20442f, 11.372549f);
        pathInstancePath.lineTo(7.20442f, 9.042017f);
        pathInstancePath.lineTo(11.668509f, 9.042017f);
        pathInstancePath.lineTo(11.668509f, 8.0f);
        pathInstancePath.lineTo(6.0f, 8.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.867403f, 10.05042f);
        pathInstancePath.cubicTo(15.513812f, 10.05042f, 15.19337f, 10.117647f, 14.906077f, 10.274509f);
        pathInstancePath.cubicTo(14.618785f, 10.420168f, 14.364641f, 10.633053f, 14.143646f, 10.92437f);
        pathInstancePath.lineTo(14.143646f, 10.207283f);
        pathInstancePath.lineTo(12.972376f, 10.207283f);
        pathInstancePath.lineTo(12.972376f, 16.0f);
        pathInstancePath.lineTo(14.143646f, 16.0f);
        pathInstancePath.lineTo(14.143646f, 12.515407f);
        pathInstancePath.cubicTo(14.187845f, 12.044818f, 14.353591f, 11.67507f, 14.618785f, 11.406162f);
        pathInstancePath.cubicTo(14.861878f, 11.159664f, 15.160221f, 11.047619f, 15.491713f, 11.047619f);
        pathInstancePath.cubicTo(16.37569f, 11.047619f, 16.82873f, 11.540616f, 16.82873f, 12.52661f);
        pathInstancePath.lineTo(16.82873f, 16.0f);
        pathInstancePath.lineTo(18.0f, 16.0f);
        pathInstancePath.lineTo(18.0f, 12.425771f);
        pathInstancePath.cubicTo(18.0f, 10.834734f, 17.281769f, 10.05042f, 15.867403f, 10.05042f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
