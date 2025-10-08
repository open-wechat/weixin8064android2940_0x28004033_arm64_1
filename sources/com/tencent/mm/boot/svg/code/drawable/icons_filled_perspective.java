package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_perspective extends c {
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
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.7444222f, 13.075094f);
        pathInstancePath.lineTo(2.900169f, 13.7084465f);
        pathInstancePath.lineTo(2.8152144f, 13.817159f);
        pathInstancePath.cubicTo(2.601401f, 14.107789f, 2.5f, 14.388497f, 2.5f, 14.662903f);
        pathInstancePath.cubicTo(2.5f, 15.848881f, 3.7140377f, 16.826565f, 7.0625525f, 17.677277f);
        pathInstancePath.cubicTo(8.15938f, 18.020527f, 9.721863f, 18.192152f, 11.75f, 18.192152f);
        pathInstancePath.cubicTo(13.778137f, 18.192152f, 15.34062f, 18.020527f, 16.437447f, 17.677277f);
        pathInstancePath.cubicTo(19.697308f, 16.950954f, 21.0f, 16.171692f, 21.0f, 14.985714f);
        pathInstancePath.cubicTo(21.0f, 14.763237f, 20.933401f, 14.2140045f, 20.794292f, 13.981349f);
        pathInstancePath.lineTo(20.702078f, 13.840989f);
        pathInstancePath.lineTo(21.921894f, 13.290846f);
        pathInstancePath.cubicTo(22.298481f, 13.817065f, 22.5f, 14.389988f, 22.5f, 14.985714f);
        pathInstancePath.cubicTo(22.5f, 17.940617f, 17.644772f, 20.02143f, 11.75f, 20.02143f);
        pathInstancePath.cubicTo(5.855228f, 20.02143f, 1.0f, 17.940617f, 1.0f, 14.985714f);
        pathInstancePath.cubicTo(1.0f, 14.37469f, 1.2119075f, 13.788066f, 1.6069653f, 13.251075f);
        pathInstancePath.lineTo(1.7444222f, 13.075094f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.605779f, 3.0f);
        pathInstancePath.cubicTo(14.26852f, 3.0f, 14.805779f, 3.5372584f, 14.805779f, 4.2f);
        pathInstancePath.lineTo(14.805779f, 4.2f);
        pathInstancePath.lineTo(14.805779f, 11.2f);
        pathInstancePath.cubicTo(14.805779f, 11.862741f, 14.26852f, 12.4f, 13.605779f, 12.4f);
        pathInstancePath.lineTo(13.605779f, 12.4f);
        pathInstancePath.lineTo(5.45f, 12.4f);
        pathInstancePath.cubicTo(4.787258f, 12.4f, 4.25f, 11.862741f, 4.25f, 11.2f);
        pathInstancePath.lineTo(4.25f, 11.2f);
        pathInstancePath.lineTo(4.25f, 4.2f);
        pathInstancePath.cubicTo(4.25f, 3.5372584f, 4.787258f, 3.0f, 5.45f, 3.0f);
        pathInstancePath.lineTo(5.45f, 3.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.531435f, 4.155346f);
        pathInstancePath.cubicTo(18.897507f, 3.8614635f, 19.432507f, 3.9199853f, 19.726389f, 4.286058f);
        pathInstancePath.cubicTo(19.847528f, 4.436956f, 19.913555f, 4.624671f, 19.913555f, 4.8181787f);
        pathInstancePath.lineTo(19.913555f, 4.8181787f);
        pathInstancePath.lineTo(19.913555f, 10.57694f);
        pathInstancePath.cubicTo(19.913555f, 11.046382f, 19.532997f, 11.42694f, 19.063555f, 11.42694f);
        pathInstancePath.cubicTo(18.87039f, 11.42694f, 18.682983f, 11.361146f, 18.532211f, 11.240396f);
        pathInstancePath.lineTo(18.532211f, 11.240396f);
        pathInstancePath.lineTo(15.75f, 9.012193f);
        pathInstancePath.lineTo(15.75f, 6.388275f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
