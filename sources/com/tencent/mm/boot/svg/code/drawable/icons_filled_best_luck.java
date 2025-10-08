package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_best_luck extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                paintInstancePaint3.setColor(-469939);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.134f, 5.35831f);
                pathInstancePath.cubicTo(11.6284f, 5.11063f, 11.9678f, 4.59927f, 11.9678f, 4.00863f);
                pathInstancePath.cubicTo(11.9678f, 3.17544f, 11.2924f, 2.5f, 10.4592f, 2.5f);
                pathInstancePath.cubicTo(9.626f, 2.5f, 8.95056f, 3.17544f, 8.95056f, 4.00863f);
                pathInstancePath.cubicTo(8.95056f, 4.59929f, 9.29f, 5.11066f, 9.78445f, 5.35833f);
                pathInstancePath.lineTo(7.9809f, 8.96543f);
                pathInstancePath.cubicTo(7.70028f, 9.52668f, 6.97987f, 9.69675f, 6.47788f, 9.32025f);
                pathInstancePath.lineTo(5.74132f, 8.76783f);
                pathInstancePath.cubicTo(5.86357f, 8.54989f, 5.93328f, 8.29851f, 5.93328f, 8.03085f);
                pathInstancePath.cubicTo(5.93328f, 7.19765f, 5.25784f, 6.52222f, 4.42465f, 6.52222f);
                pathInstancePath.cubicTo(3.59145f, 6.52222f, 2.91602f, 7.19765f, 2.91602f, 8.03085f);
                pathInstancePath.cubicTo(2.91602f, 8.86404f, 3.59145f, 9.53948f, 4.42465f, 9.53948f);
                pathInstancePath.lineTo(4.44673f, 9.53932f);
                pathInstancePath.cubicTo(5.16979f, 11.4421f, 5.93333f, 13.7777f, 5.93333f, 15.0721f);
                pathInstancePath.cubicTo(5.93333f, 17.0836f, 14.9851f, 17.0836f, 14.9851f, 15.0721f);
                pathInstancePath.cubicTo(14.9851f, 13.9734f, 15.3452f, 11.5243f, 15.8031f, 9.52792f);
                pathInstancePath.cubicTo(15.8646f, 9.53555f, 15.9273f, 9.53948f, 15.9908f, 9.53948f);
                pathInstancePath.cubicTo(16.824f, 9.53948f, 17.4994f, 8.86404f, 17.4994f, 8.03085f);
                pathInstancePath.cubicTo(17.4994f, 7.19765f, 16.824f, 6.52222f, 15.9908f, 6.52222f);
                pathInstancePath.cubicTo(15.1576f, 6.52222f, 14.4822f, 7.19765f, 14.4822f, 8.03085f);
                pathInstancePath.cubicTo(14.4822f, 8.31884f, 14.5629f, 8.58799f, 14.7029f, 8.81691f);
                pathInstancePath.lineTo(14.4632f, 9.05661f);
                pathInstancePath.cubicTo(13.9778f, 9.54203f, 13.1594f, 9.40923f, 12.8524f, 8.79522f);
                pathInstancePath.lineTo(11.134f, 5.35831f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-807101);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(10.4586f, 13.56347f);
                pathInstancePath2.cubicTo(12.680452f, 13.56347f, 14.48162f, 14.238906f, 14.48162f, 15.0721f);
                pathInstancePath2.cubicTo(14.48162f, 15.905293f, 12.680452f, 16.58073f, 10.4586f, 16.58073f);
                pathInstancePath2.cubicTo(8.236748f, 16.58073f, 6.4355803f, 15.905293f, 6.4355803f, 15.0721f);
                pathInstancePath2.cubicTo(6.4355803f, 14.238906f, 8.236748f, 13.56347f, 10.4586f, 13.56347f);
                pathInstancePath2.close();
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
