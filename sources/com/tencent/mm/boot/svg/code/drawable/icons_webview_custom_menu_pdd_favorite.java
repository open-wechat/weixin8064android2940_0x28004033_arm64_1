package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_webview_custom_menu_pdd_favorite extends c {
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
        pathInstancePath.moveTo(8.58033f, 5.64996f);
        pathInstancePath.cubicTo(9.01804f, 4.17546f, 10.3834f, 3.09996f, 12.0f, 3.09996f);
        pathInstancePath.cubicTo(13.6166f, 3.09996f, 14.982f, 4.17546f, 15.4197f, 5.64996f);
        pathInstancePath.lineTo(8.58033f, 5.64996f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.34199f, 5.64996f);
        pathInstancePath.cubicTo(7.8078f, 3.50586f, 9.71636f, 1.89996f, 12.0f, 1.89996f);
        pathInstancePath.cubicTo(14.2836f, 1.89996f, 16.1922f, 3.50586f, 16.658f, 5.64996f);
        pathInstancePath.lineTo(18.6667f, 5.64996f);
        pathInstancePath.cubicTo(19.3845f, 5.64996f, 20.0353f, 5.94164f, 20.5051f, 6.41149f);
        pathInstancePath.cubicTo(20.975f, 6.88134f, 21.2667f, 7.53216f, 21.2667f, 8.24996f);
        pathInstancePath.lineTo(21.2667f, 19.5f);
        pathInstancePath.cubicTo(21.2667f, 20.2178f, 20.975f, 20.8686f, 20.5051f, 21.3384f);
        pathInstancePath.cubicTo(20.0353f, 21.8083f, 19.3845f, 22.1f, 18.6667f, 22.1f);
        pathInstancePath.lineTo(5.33334f, 22.1f);
        pathInstancePath.cubicTo(4.61553f, 22.1f, 3.96471f, 21.8083f, 3.49486f, 21.3384f);
        pathInstancePath.cubicTo(3.02501f, 20.8686f, 2.73334f, 20.2178f, 2.73334f, 19.5f);
        pathInstancePath.lineTo(2.73334f, 8.24996f);
        pathInstancePath.cubicTo(2.73334f, 7.53216f, 3.02501f, 6.88134f, 3.49486f, 6.41149f);
        pathInstancePath.cubicTo(3.96471f, 5.94164f, 4.61553f, 5.64996f, 5.33334f, 5.64996f);
        pathInstancePath.lineTo(7.34199f, 5.64996f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.34339f, 7.26001f);
        pathInstancePath.cubicTo(4.5974f, 7.00601f, 4.94657f, 6.84996f, 5.33334f, 6.84996f);
        pathInstancePath.lineTo(18.6667f, 6.84996f);
        pathInstancePath.cubicTo(19.0534f, 6.84996f, 19.4026f, 7.00601f, 19.6566f, 7.26001f);
        pathInstancePath.cubicTo(19.9106f, 7.51402f, 20.0667f, 7.8632f, 20.0667f, 8.24996f);
        pathInstancePath.lineTo(20.0667f, 19.5f);
        pathInstancePath.cubicTo(20.0667f, 19.8867f, 19.9106f, 20.2359f, 19.6566f, 20.4899f);
        pathInstancePath.cubicTo(19.4026f, 20.7439f, 19.0534f, 20.9f, 18.6667f, 20.9f);
        pathInstancePath.lineTo(5.33334f, 20.9f);
        pathInstancePath.cubicTo(4.94657f, 20.9f, 4.5974f, 20.7439f, 4.34339f, 20.4899f);
        pathInstancePath.cubicTo(4.08938f, 20.2359f, 3.93334f, 19.8867f, 3.93334f, 19.5f);
        pathInstancePath.lineTo(3.93334f, 8.24996f);
        pathInstancePath.cubicTo(3.93334f, 7.8632f, 4.08938f, 7.51402f, 4.34339f, 7.26001f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.3592f, 12.0296f);
        pathInstancePath2.cubicTo(15.0101f, 12.6804f, 15.0101f, 13.7357f, 14.3592f, 14.3866f);
        pathInstancePath2.lineTo(12.5915f, 16.1544f);
        pathInstancePath2.cubicTo(12.266f, 16.4798f, 11.7384f, 16.4798f, 11.4129f, 16.1544f);
        pathInstancePath2.lineTo(9.64517f, 14.3866f);
        pathInstancePath2.lineTo(9.56045f, 14.2954f);
        pathInstancePath2.cubicTo(8.99565f, 13.6406f, 9.02389f, 12.6509f, 9.64517f, 12.0296f);
        pathInstancePath2.cubicTo(10.296f, 11.3787f, 11.3513f, 11.3787f, 12.0022f, 12.0296f);
        pathInstancePath2.lineTo(12.0934f, 11.9448f);
        pathInstancePath2.cubicTo(12.7482f, 11.38f, 13.7379f, 11.4083f, 14.3592f, 12.0296f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
