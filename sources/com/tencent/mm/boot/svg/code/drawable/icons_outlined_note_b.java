package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_note_b extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.744681f, 20.0f);
                pathInstancePath.cubicTo(15.297873f, 20.0f, 16.531916f, 19.663866f, 17.425531f, 19.036415f);
                pathInstancePath.cubicTo(18.468084f, 18.27451f, 19.0f, 17.109243f, 19.0f, 15.540616f);
                pathInstancePath.cubicTo(19.0f, 14.464986f, 18.702127f, 13.613445f, 18.148935f, 12.941176f);
                pathInstancePath.cubicTo(17.595745f, 12.268908f, 16.829786f, 11.820728f, 15.829787f, 11.641457f);
                pathInstancePath.cubicTo(16.595745f, 11.372549f, 17.212767f, 10.946778f, 17.680851f, 10.364145f);
                pathInstancePath.cubicTo(18.127659f, 9.714286f, 18.361702f, 8.929972f, 18.361702f, 8.033613f);
                pathInstancePath.cubicTo(18.361702f, 6.7787113f, 17.957447f, 5.792717f, 17.148935f, 5.07563f);
                pathInstancePath.cubicTo(16.319149f, 4.3585434f, 15.191489f, 4.0f, 13.787234f, 4.0f);
                pathInstancePath.lineTo(7.0f, 4.0f);
                pathInstancePath.lineTo(7.0f, 20.0f);
                pathInstancePath.lineTo(13.744681f, 20.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.361702f, 10.725f);
                pathInstancePath.lineTo(8.74468f, 10.725f);
                pathInstancePath.lineTo(8.74468f, 5.4545455f);
                pathInstancePath.lineTo(13.382978f, 5.4545455f);
                pathInstancePath.cubicTo(14.446809f, 5.4545455f, 15.255319f, 5.650909f, 15.808511f, 6.0872726f);
                pathInstancePath.cubicTo(16.361702f, 6.5236363f, 16.638298f, 7.1781816f, 16.638298f, 8.050909f);
                pathInstancePath.cubicTo(16.638298f, 8.945455f, 16.340425f, 9.621819f, 15.787234f, 10.08f);
                pathInstancePath.cubicTo(15.234042f, 10.516363f, 14.425532f, 10.725f, 13.361702f, 10.725f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.595745f, 18.494545f);
                pathInstancePath.lineTo(8.74468f, 18.494545f);
                pathInstancePath.lineTo(8.74468f, 12.725f);
                pathInstancePath.lineTo(13.595745f, 12.725f);
                pathInstancePath.cubicTo(14.765958f, 12.725f, 15.6595745f, 12.930909f, 16.276596f, 13.410909f);
                pathInstancePath.cubicTo(16.914894f, 13.890909f, 17.25532f, 14.632728f, 17.25532f, 15.636364f);
                pathInstancePath.cubicTo(17.25532f, 16.64f, 16.872341f, 17.403637f, 16.127659f, 17.883636f);
                pathInstancePath.cubicTo(15.489362f, 18.276363f, 14.6595745f, 18.494545f, 13.595745f, 18.494545f);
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
