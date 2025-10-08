package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_volume_off extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
        }
        if (i16 != 2) {
            return 0;
        }
        Canvas canvas = (Canvas) objArr[0];
        Looper looper = (Looper) objArr[1];
        Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
        float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
        pathInstancePath.lineTo(32.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.53033f, 7.46967f);
        pathInstancePath2.lineTo(14.029f, 10.96867f);
        pathInstancePath2.lineTo(16.292892f, 8.707107f);
        pathInstancePath2.cubicTo(16.683418f, 8.316583f, 17.316582f, 8.316583f, 17.707108f, 8.707107f);
        pathInstancePath2.cubicTo(17.894644f, 8.894643f, 18.0f, 9.148997f, 18.0f, 9.414213f);
        pathInstancePath2.lineTo(18.0f, 14.93967f);
        pathInstancePath2.lineTo(26.08668f, 23.02602f);
        pathInstancePath2.lineTo(25.02602f, 24.08668f);
        pathInstancePath2.lineTo(9.46967f, 8.53033f);
        pathInstancePath2.lineTo(10.53033f, 7.46967f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(10.939f, 11.999213f);
        pathInstancePath2.lineTo(18.0f, 19.060213f);
        pathInstancePath2.lineTo(18.0f, 22.585787f);
        pathInstancePath2.cubicTo(18.0f, 23.138071f, 17.552284f, 23.585787f, 17.0f, 23.585787f);
        pathInstancePath2.cubicTo(16.734783f, 23.585787f, 16.480429f, 23.480429f, 16.292892f, 23.292892f);
        pathInstancePath2.lineTo(13.0f, 19.999214f);
        pathInstancePath2.lineTo(9.0f, 20.0f);
        pathInstancePath2.cubicTo(8.447715f, 20.0f, 8.0f, 19.552284f, 8.0f, 19.0f);
        pathInstancePath2.lineTo(8.0f, 13.0f);
        pathInstancePath2.cubicTo(8.0f, 12.447716f, 8.447715f, 12.0f, 9.0f, 12.0f);
        pathInstancePath2.lineTo(10.939f, 11.999213f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 20.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(1.0663646f, 2.9346366f);
        pathInstancePath3.cubicTo(2.1066158f, 3.9751425f, 2.75f, 5.412436f, 2.75f, 7.0f);
        pathInstancePath3.cubicTo(2.75f, 8.587819f, 2.1064093f, 10.025319f, 1.065864f, 11.065864f);
        pathInstancePath3.lineTo(0.00520382f, 10.005204f);
        pathInstancePath3.cubicTo(0.77430254f, 9.236105f, 1.25f, 8.173605f, 1.25f, 7.0f);
        pathInstancePath3.cubicTo(1.25f, 5.826395f, 0.77430254f, 4.763895f, 0.00520382f, 3.9947963f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(3.1881764f, 0.81380785f);
        pathInstancePath4.cubicTo(4.771032f, 2.397168f, 5.75f, 4.584259f, 5.75f, 7.0f);
        pathInstancePath4.cubicTo(5.75f, 9.416245f, 4.7706227f, 11.603745f, 3.1871843f, 13.187184f);
        pathInstancePath4.lineTo(2.1265242f, 12.126524f);
        pathInstancePath4.cubicTo(3.4385161f, 10.814532f, 4.25f, 9.002032f, 4.25f, 7.0f);
        pathInstancePath4.cubicTo(4.25f, 4.9984684f, 3.4389217f, 3.186374f, 2.1275082f, 1.8744599f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
