package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class text_status_icons_volume_up extends c {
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
        canvas.saveLayerAlpha(null, 204, 31);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.707107f, 4.7028933f);
        pathInstancePath.cubicTo(12.894643f, 4.8904295f, 13.0f, 5.1447835f, 13.0f, 5.41f);
        pathInstancePath.lineTo(13.0f, 18.581573f);
        pathInstancePath.cubicTo(13.0f, 19.133858f, 12.552284f, 19.581573f, 12.0f, 19.581573f);
        pathInstancePath.cubicTo(11.734783f, 19.581573f, 11.48043f, 19.476215f, 11.292893f, 19.28868f);
        pathInstancePath.lineTo(7.5f, 15.495787f);
        pathInstancePath.lineTo(3.0f, 15.495787f);
        pathInstancePath.cubicTo(2.4477153f, 15.495787f, 2.0f, 15.048071f, 2.0f, 14.495787f);
        pathInstancePath.lineTo(2.0f, 9.495787f);
        pathInstancePath.cubicTo(2.0f, 8.943501f, 2.4477153f, 8.495787f, 3.0f, 8.495787f);
        pathInstancePath.lineTo(7.5f, 8.495787f);
        pathInstancePath.lineTo(11.292893f, 4.7028933f);
        pathInstancePath.cubicTo(11.683417f, 4.312369f, 12.316583f, 4.312369f, 12.707107f, 4.7028933f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 5.41f);
        pathInstancePath.lineTo(7.9142137f, 9.495787f);
        pathInstancePath.lineTo(3.0f, 9.495787f);
        pathInstancePath.lineTo(3.0f, 14.495787f);
        pathInstancePath.lineTo(7.9142137f, 14.495787f);
        pathInstancePath.lineTo(12.0f, 18.581573f);
        pathInstancePath.lineTo(12.0f, 5.41f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.156855f, 6.338932f);
        pathInstancePath.cubicTo(19.60457f, 7.7866473f, 20.5f, 9.786648f, 20.5f, 11.995787f);
        pathInstancePath.cubicTo(20.5f, 14.204926f, 19.60457f, 16.204926f, 18.156855f, 17.652641f);
        pathInstancePath.lineTo(17.308327f, 16.804113f);
        pathInstancePath.cubicTo(18.576122f, 15.536317f, 19.3f, 13.824877f, 19.3f, 11.995787f);
        pathInstancePath.cubicTo(19.3f, 10.166697f, 18.576122f, 8.455256f, 17.308327f, 7.1874604f);
        pathInstancePath.lineTo(18.156855f, 6.338932f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.176956f, 8.318831f);
        pathInstancePath.cubicTo(17.11797f, 9.259846f, 17.7f, 10.559846f, 17.7f, 11.995787f);
        pathInstancePath.cubicTo(17.7f, 13.431726f, 17.11797f, 14.731727f, 16.176956f, 15.672742f);
        pathInstancePath.lineTo(15.328427f, 14.824214f);
        pathInstancePath.cubicTo(16.07451f, 14.078131f, 16.5f, 13.072159f, 16.5f, 11.995787f);
        pathInstancePath.cubicTo(16.5f, 10.919414f, 16.07451f, 9.913442f, 15.328427f, 9.167359f);
        pathInstancePath.lineTo(16.176956f, 8.318831f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
