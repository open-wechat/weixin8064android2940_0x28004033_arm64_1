package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_webview_custom_menu_pdd_index extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 3.18712f);
        pathInstancePath.cubicTo(11.6834f, 3.18712f, 11.3679f, 3.29372f, 11.1092f, 3.50709f);
        pathInstancePath.lineTo(3.36286f, 9.89618f);
        pathInstancePath.cubicTo(3.23235f, 10.0038f, 3.15676f, 10.1642f, 3.15676f, 10.3333f);
        pathInstancePath.cubicTo(3.15676f, 10.49f, 3.21953f, 10.6308f, 3.32273f, 10.734f);
        pathInstancePath.cubicTo(3.42593f, 10.8372f, 3.56678f, 10.9f, 3.72342f, 10.9f);
        pathInstancePath.lineTo(5.6f, 10.9f);
        pathInstancePath.lineTo(5.6f, 19.5f);
        pathInstancePath.cubicTo(5.6f, 19.8868f, 5.75605f, 20.236f, 6.01005f, 20.49f);
        pathInstancePath.cubicTo(6.26406f, 20.744f, 6.61324f, 20.9f, 7.0f, 20.9f);
        pathInstancePath.lineTo(17.0f, 20.9f);
        pathInstancePath.cubicTo(17.3868f, 20.9f, 17.7359f, 20.744f, 17.99f, 20.49f);
        pathInstancePath.cubicTo(18.244f, 20.236f, 18.4f, 19.8868f, 18.4f, 19.5f);
        pathInstancePath.lineTo(18.4f, 10.9f);
        pathInstancePath.lineTo(20.2766f, 10.9f);
        pathInstancePath.cubicTo(20.4458f, 10.9f, 20.6061f, 10.8244f, 20.7137f, 10.6939f);
        pathInstancePath.cubicTo(20.8134f, 10.5731f, 20.8546f, 10.4245f, 20.8407f, 10.2792f);
        pathInstancePath.cubicTo(20.8267f, 10.1339f, 20.758f, 9.99585f, 20.6371f, 9.89618f);
        pathInstancePath.lineTo(12.8908f, 3.50709f);
        pathInstancePath.cubicTo(12.6321f, 3.29372f, 12.3166f, 3.18712f, 12.0f, 3.18712f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.3457f, 2.58134f);
        pathInstancePath.cubicTo(10.8259f, 2.18525f, 11.4135f, 1.98712f, 12.0f, 1.98712f);
        pathInstancePath.cubicTo(12.5865f, 1.98712f, 13.1741f, 2.18525f, 13.6543f, 2.58134f);
        pathInstancePath.lineTo(21.4007f, 8.97044f);
        pathInstancePath.cubicTo(21.7769f, 9.28075f, 21.992f, 9.71535f, 22.0352f, 10.1645f);
        pathInstancePath.cubicTo(22.0783f, 10.6136f, 21.9498f, 11.0812f, 21.6395f, 11.4574f);
        pathInstancePath.cubicTo(21.3039f, 11.8643f, 20.804f, 12.1f, 20.2766f, 12.1f);
        pathInstancePath.lineTo(19.6f, 12.1f);
        pathInstancePath.lineTo(19.6f, 19.5f);
        pathInstancePath.cubicTo(19.6f, 20.2178f, 19.3083f, 20.8686f, 18.8385f, 21.3385f);
        pathInstancePath.cubicTo(18.3686f, 21.8083f, 17.7178f, 22.1f, 17.0f, 22.1f);
        pathInstancePath.lineTo(7.0f, 22.1f);
        pathInstancePath.cubicTo(6.2822f, 22.1f, 5.63138f, 21.8083f, 5.16153f, 21.3385f);
        pathInstancePath.cubicTo(4.69168f, 20.8686f, 4.4f, 20.2178f, 4.4f, 19.5f);
        pathInstancePath.lineTo(4.4f, 12.1f);
        pathInstancePath.lineTo(3.72342f, 12.1f);
        pathInstancePath.cubicTo(3.23574f, 12.1f, 2.79325f, 11.9016f, 2.4742f, 11.5826f);
        pathInstancePath.cubicTo(2.15515f, 11.2635f, 1.95676f, 10.821f, 1.95676f, 10.3333f);
        pathInstancePath.cubicTo(1.95676f, 9.8059f, 2.19242f, 9.30604f, 2.59932f, 8.97044f);
        pathInstancePath.lineTo(10.3457f, 2.58134f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(13.25f, 13.25f);
        pathInstancePath2.cubicTo(13.25f, 12.5596f, 12.6904f, 12.0f, 12.0f, 12.0f);
        pathInstancePath2.cubicTo(11.3096f, 12.0f, 10.75f, 12.5596f, 10.75f, 13.25f);
        pathInstancePath2.lineTo(10.75f, 16.5833f);
        pathInstancePath2.cubicTo(10.75f, 17.2737f, 11.3096f, 17.8333f, 12.0f, 17.8333f);
        pathInstancePath2.cubicTo(12.6904f, 17.8333f, 13.25f, 17.2737f, 13.25f, 16.5833f);
        pathInstancePath2.lineTo(13.25f, 13.25f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
