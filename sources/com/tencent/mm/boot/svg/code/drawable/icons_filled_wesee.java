package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_wesee extends c {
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
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(8.103399f, 4.0519724f);
                pathInstancePath.lineTo(5.208215f, 5.715081f);
                pathInstancePath.cubicTo(5.07932f, 5.7942767f, 5.0f, 5.9328694f, 5.0f, 6.0813613f);
                pathInstancePath.lineTo(5.0f, 17.911215f);
                pathInstancePath.cubicTo(5.0f, 18.059706f, 5.07932f, 18.1983f, 5.208215f, 18.277494f);
                pathInstancePath.lineTo(8.103399f, 19.940603f);
                pathInstancePath.cubicTo(8.232295f, 20.019798f, 8.390935f, 20.019798f, 8.529745f, 19.940603f);
                pathInstancePath.lineTo(18.791784f, 14.020727f);
                pathInstancePath.cubicTo(18.92068f, 13.941531f, 19.0f, 13.802938f, 19.0f, 13.654447f);
                pathInstancePath.lineTo(19.0f, 10.31833f);
                pathInstancePath.cubicTo(19.0f, 10.169838f, 18.92068f, 10.031245f, 18.791784f, 9.952049f);
                pathInstancePath.lineTo(8.51983f, 4.0519724f);
                pathInstancePath.cubicTo(8.390935f, 3.982676f, 8.232295f, 3.982676f, 8.103399f, 4.0519724f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.00425f, 18.970457f);
                pathInstancePath.lineTo(6.0113316f, 17.832018f);
                pathInstancePath.lineTo(8.00425f, 16.683681f);
                pathInstancePath.lineTo(8.00425f, 18.970457f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.00425f, 15.763032f);
                pathInstancePath.lineTo(5.783286f, 17.040062f);
                pathInstancePath.lineTo(5.783286f, 6.942614f);
                pathInstancePath.lineTo(8.00425f, 8.219645f);
                pathInstancePath.lineTo(8.00425f, 15.763032f);
                pathInstancePath.lineTo(8.00425f, 15.763032f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.00425f, 7.2989945f);
                pathInstancePath.lineTo(6.0212464f, 6.160557f);
                pathInstancePath.lineTo(8.00425f, 5.0320187f);
                pathInstancePath.lineTo(8.00425f, 7.2989945f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.216713f, 13.179273f);
                pathInstancePath.lineTo(16.15439f, 11.991338f);
                pathInstancePath.lineTo(18.22663f, 10.803403f);
                pathInstancePath.lineTo(18.22663f, 13.179273f);
                pathInstancePath.lineTo(18.216713f, 13.179273f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.807365f, 5.1409125f);
                pathInstancePath.lineTo(17.621813f, 10.229235f);
                pathInstancePath.lineTo(15.36119f, 11.526063f);
                pathInstancePath.lineTo(8.807365f, 7.7642694f);
                pathInstancePath.lineTo(8.807365f, 5.1409125f);
                pathInstancePath.lineTo(8.807365f, 5.1409125f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.807365f, 8.675019f);
                pathInstancePath.lineTo(14.558074f, 11.991338f);
                pathInstancePath.lineTo(8.807365f, 15.297757f);
                pathInstancePath.lineTo(8.807365f, 8.675019f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.807365f, 18.881361f);
                pathInstancePath.lineTo(8.807365f, 16.218407f);
                pathInstancePath.lineTo(15.36119f, 12.446713f);
                pathInstancePath.lineTo(17.631727f, 13.753442f);
                pathInstancePath.lineTo(8.807365f, 18.881361f);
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
