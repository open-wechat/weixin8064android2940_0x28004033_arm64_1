package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_quotation_circle extends c {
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
                paintInstancePaint3.setColor(-1946157056);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 17.5228f, 6.47715f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.cubicTo(17.5228f, 22.0f, 22.0f, 17.5228f, 22.0f, 12.0f);
                pathInstancePath.cubicTo(22.0f, 6.47715f, 17.5228f, 2.0f, 12.0f, 2.0f);
                pathInstancePath.cubicTo(6.47715f, 2.0f, 2.0f, 6.47715f, 2.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.8f, 12.0f);
                pathInstancePath.cubicTo(20.8f, 16.8601f, 16.8601f, 20.8f, 12.0f, 20.8f);
                pathInstancePath.cubicTo(7.13989f, 20.8f, 3.2f, 16.8601f, 3.2f, 12.0f);
                pathInstancePath.cubicTo(3.2f, 7.13989f, 7.13989f, 3.2f, 12.0f, 3.2f);
                pathInstancePath.cubicTo(16.8601f, 3.2f, 20.8f, 7.13989f, 20.8f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.0f, 9.70698f);
                pathInstancePath.lineTo(10.193f, 9.70698f);
                pathInstancePath.cubicTo(10.2698f, 8.7093f, 10.9395f, 8.08837f, 11.993f, 8.08837f);
                pathInstancePath.cubicTo(13.0326f, 8.08837f, 13.7023f, 8.72326f, 13.7023f, 9.58837f);
                pathInstancePath.cubicTo(13.7023f, 10.3349f, 13.3884f, 10.7744f, 12.5791f, 11.2698f);
                pathInstancePath.cubicTo(11.6233f, 11.8419f, 11.1767f, 12.4698f, 11.1837f, 13.3907f);
                pathInstancePath.lineTo(11.1837f, 14.0326f);
                pathInstancePath.lineTo(12.4047f, 14.0326f);
                pathInstancePath.lineTo(12.4047f, 13.5791f);
                pathInstancePath.cubicTo(12.4047f, 12.8465f, 12.6558f, 12.4558f, 13.5419f, 11.9326f);
                pathInstancePath.cubicTo(14.4349f, 11.3953f, 15.0f, 10.6209f, 15.0f, 9.52558f);
                pathInstancePath.cubicTo(15.0f, 8.08837f, 13.8f, 7.0f, 12.0419f, 7.0f);
                pathInstancePath.cubicTo(10.0814f, 7.0f, 9.07674f, 8.2f, 9.0f, 9.70698f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.593f, 16.4186f);
                pathInstancePath.cubicTo(12.593f, 16.8651f, 12.2512f, 17.214f, 11.7977f, 17.214f);
                pathInstancePath.cubicTo(11.3512f, 17.214f, 11.0023f, 16.8651f, 11.0023f, 16.4186f);
                pathInstancePath.cubicTo(11.0023f, 15.9651f, 11.3512f, 15.6233f, 11.7977f, 15.6233f);
                pathInstancePath.cubicTo(12.2512f, 15.6233f, 12.593f, 15.9651f, 12.593f, 16.4186f);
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
