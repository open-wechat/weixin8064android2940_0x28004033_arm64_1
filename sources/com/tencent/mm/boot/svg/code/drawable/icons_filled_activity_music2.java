package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_activity_music2 extends c {
    private final int width = 28;
    private final int height = 28;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 28;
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
        pathInstancePath.lineTo(28.0f, 0.0f);
        pathInstancePath.lineTo(28.0f, 28.0f);
        pathInstancePath.lineTo(0.0f, 28.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.381605f, 0.0f, 1.0f, 3.821266f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(18.0209f, 2.5954418f);
        pathInstancePath2.cubicTo(18.030598f, 2.6427667f, 18.033382f, 2.691247f, 18.029173f, 2.739371f);
        pathInstancePath2.lineTo(17.019957f, 14.274774f);
        pathInstancePath2.cubicTo(16.90764f, 15.558535f, 15.775899f, 16.508179f, 14.492138f, 16.395864f);
        pathInstancePath2.cubicTo(13.208377f, 16.28355f, 12.258733f, 15.151808f, 12.371047f, 13.868047f);
        pathInstancePath2.cubicTo(12.478682f, 12.637776f, 13.522562f, 11.714359f, 14.739249f, 11.738396f);
        pathInstancePath2.lineTo(14.898865f, 11.746956f);
        pathInstancePath2.cubicTo(15.286044f, 11.783475f, 15.4913f, 11.668397f, 15.51463f, 11.401722f);
        pathInstancePath2.lineTo(16.12098f, 4.4711175f);
        pathInstancePath2.lineTo(8.369749f, 6.059096f);
        pathInstancePath2.lineTo(7.518775f, 15.785774f);
        pathInstancePath2.cubicTo(7.406461f, 17.069536f, 6.2747183f, 18.01918f, 4.9909573f, 17.906866f);
        pathInstancePath2.cubicTo(3.7071967f, 17.794552f, 2.757552f, 16.66281f, 2.8698666f, 15.379048f);
        pathInstancePath2.cubicTo(2.9775012f, 14.148777f, 4.0213814f, 13.22536f, 5.2380686f, 13.249396f);
        pathInstancePath2.lineTo(5.397684f, 13.257957f);
        pathInstancePath2.cubicTo(5.7848635f, 13.294476f, 5.990119f, 13.179398f, 6.0134497f, 12.912723f);
        pathInstancePath2.lineTo(6.726393f, 4.763745f);
        pathInstancePath2.cubicTo(6.7456713f, 4.543391f, 6.9074445f, 4.3618913f, 7.124139f, 4.317497f);
        pathInstancePath2.lineTo(17.430723f, 2.2059672f);
        pathInstancePath2.cubicTo(17.701246f, 2.1505446f, 17.965479f, 2.3249183f, 18.0209f, 2.5954418f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(3.7977285f, 0.0f);
        pathInstancePath2.lineTo(3.9234502f, 1.2771603f);
        pathInstancePath2.lineTo(2.6037674f, 1.4066441f);
        pathInstancePath2.lineTo(3.2467964f, 5.459111f);
        pathInstancePath2.cubicTo(3.3879106f, 6.3500705f, 2.780041f, 7.1867313f, 1.8890818f, 7.3278456f);
        pathInstancePath2.cubicTo(0.99812263f, 7.4689593f, 0.16146195f, 6.8610897f, 0.020347882f, 5.970131f);
        pathInstancePath2.cubicTo(-0.120766185f, 5.0791717f, 0.48710337f, 4.242511f, 1.3780626f, 4.1013966f);
        pathInstancePath2.cubicTo(1.4970437f, 4.082552f, 1.6150566f, 4.0770645f, 1.7305739f, 4.083824f);
        pathInstancePath2.lineTo(1.1659915f, 0.52507484f);
        pathInstancePath2.cubicTo(1.1474781f, 0.40818515f, 1.2131902f, 0.2974015f, 1.318221f, 0.25453275f);
        pathInstancePath2.lineTo(1.3884224f, 0.23716874f);
        pathInstancePath2.lineTo(3.7977285f, 0.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
