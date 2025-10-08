package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_slippery_filled extends c {
    private final int width = 25;
    private final int height = 25;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 25;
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(8.09202f, 3.29369f);
                pathInstancePath.cubicTo(8.11348f, 3.18384f, 8.27063f, 3.18384f, 8.29209f, 3.29369f);
                pathInstancePath.lineTo(8.54698f, 4.59851f);
                pathInstancePath.cubicTo(8.78556f, 5.8198f, 9.74045f, 6.77469f, 10.9617f, 7.01327f);
                pathInstancePath.lineTo(12.2666f, 7.26816f);
                pathInstancePath.cubicTo(12.3764f, 7.28962f, 12.3764f, 7.44677f, 12.2666f, 7.46823f);
                pathInstancePath.lineTo(10.9617f, 7.72312f);
                pathInstancePath.cubicTo(9.74045f, 7.9617f, 8.78556f, 8.91659f, 8.54698f, 10.1379f);
                pathInstancePath.lineTo(8.29209f, 11.4427f);
                pathInstancePath.cubicTo(8.27063f, 11.5525f, 8.11348f, 11.5525f, 8.09202f, 11.4427f);
                pathInstancePath.lineTo(7.83712f, 10.1379f);
                pathInstancePath.cubicTo(7.59855f, 8.91659f, 6.64366f, 7.9617f, 5.42237f, 7.72312f);
                pathInstancePath.lineTo(4.11754f, 7.46823f);
                pathInstancePath.cubicTo(4.0077f, 7.44677f, 4.0077f, 7.28962f, 4.11754f, 7.26816f);
                pathInstancePath.lineTo(5.42237f, 7.01327f);
                pathInstancePath.cubicTo(6.64366f, 6.77469f, 7.59855f, 5.8198f, 7.83712f, 4.59851f);
                pathInstancePath.lineTo(8.09202f, 3.29369f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.605f, 5.51896f);
                pathInstancePath.cubicTo(17.6132f, 4.36896f, 15.0662f, 5.05142f, 13.9162f, 7.04328f);
                pathInstancePath.cubicTo(13.2748f, 8.1542f, 13.2028f, 9.43735f, 13.6118f, 10.5569f);
                pathInstancePath.cubicTo(15.205f, 11.787f, 16.502f, 12.5353f, 18.2348f, 13.2289f);
                pathInstancePath.cubicTo(19.4104f, 13.0242f, 20.4873f, 12.3199f, 21.1294f, 11.2078f);
                pathInstancePath.cubicTo(22.2794f, 9.21594f, 21.5969f, 6.66896f, 19.605f, 5.51896f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.2392f, 11.9346f);
                pathInstancePath.cubicTo(14.569f, 12.9204f, 15.7617f, 13.6145f, 17.197f, 14.2338f);
                pathInstancePath.lineTo(12.2272f, 21.0769f);
                pathInstancePath.cubicTo(11.7531f, 21.727f, 10.865f, 21.9149f, 10.1682f, 21.5126f);
                pathInstancePath.cubicTo(9.45234f, 21.0993f, 9.17809f, 20.2027f, 9.54022f, 19.4597f);
                pathInstancePath.lineTo(13.2392f, 11.9346f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.18719f, 11.0268f);
                pathInstancePath.cubicTo(6.1609f, 10.9001f, 5.97996f, 10.9001f, 5.95367f, 11.0268f);
                pathInstancePath.lineTo(5.78069f, 11.8602f);
                pathInstancePath.cubicTo(5.66696f, 12.4081f, 5.23267f, 12.8326f, 4.68225f, 12.9338f);
                pathInstancePath.lineTo(3.7844f, 13.0989f);
                pathInstancePath.cubicTo(3.65415f, 13.1228f, 3.65415f, 13.3095f, 3.7844f, 13.3335f);
                pathInstancePath.lineTo(4.68225f, 13.4985f);
                pathInstancePath.cubicTo(5.23267f, 13.5997f, 5.66696f, 14.0242f, 5.78069f, 14.5722f);
                pathInstancePath.lineTo(5.95367f, 15.4056f);
                pathInstancePath.cubicTo(5.97996f, 15.5323f, 6.1609f, 15.5323f, 6.18719f, 15.4056f);
                pathInstancePath.lineTo(6.36017f, 14.5722f);
                pathInstancePath.cubicTo(6.4739f, 14.0242f, 6.9082f, 13.5997f, 7.45862f, 13.4985f);
                pathInstancePath.lineTo(8.35647f, 13.3335f);
                pathInstancePath.cubicTo(8.48671f, 13.3095f, 8.48672f, 13.1228f, 8.35647f, 13.0989f);
                pathInstancePath.lineTo(7.45862f, 12.9338f);
                pathInstancePath.cubicTo(6.9082f, 12.8326f, 6.4739f, 12.4081f, 6.36017f, 11.8602f);
                pathInstancePath.lineTo(6.18719f, 11.0268f);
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
