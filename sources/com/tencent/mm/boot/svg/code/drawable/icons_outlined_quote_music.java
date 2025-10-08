package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_quote_music extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setStrokeWidth(1.0f);
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                paintInstancePaint4.setColor(-16777216);
                paintInstancePaint5.setColor(-16777216);
                paintInstancePaint5.setStrokeWidth(1.8f);
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(58.79186f, 8.409542f);
                pathInstancePath.cubicTo(58.56803f, 7.437919f, 57.607574f, 6.8242946f, 56.63186f, 7.029542f);
                pathInstancePath.lineTo(21.801859f, 14.679542f);
                pathInstancePath.cubicTo(20.253098f, 15.024884f, 19.169397f, 16.423613f, 19.221859f, 18.009542f);
                pathInstancePath.lineTo(19.221859f, 49.20954f);
                pathInstancePath.cubicTo(19.230822f, 50.51106f, 18.309982f, 51.633724f, 17.031858f, 51.879543f);
                pathInstancePath.lineTo(12.021859f, 52.929543f);
                pathInstancePath.cubicTo(8.994896f, 53.69592f, 6.9650936f, 56.537643f, 7.221859f, 59.649544f);
                pathInstancePath.cubicTo(7.3592567f, 62.90464f, 9.966761f, 65.512146f, 13.221859f, 65.64954f);
                pathInstancePath.cubicTo(13.60065f, 65.6924f, 13.9830675f, 65.6924f, 14.361858f, 65.64954f);
                pathInstancePath.cubicTo(14.571858f, 65.64954f, 17.721859f, 64.92954f, 18.261858f, 64.689545f);
                pathInstancePath.cubicTo(20.995121f, 63.378006f, 22.758251f, 60.640514f, 22.82186f, 57.609543f);
                pathInstancePath.lineTo(22.82186f, 18.609543f);
                pathInstancePath.lineTo(55.19186f, 11.499542f);
                pathInstancePath.lineTo(55.19186f, 41.22954f);
                pathInstancePath.cubicTo(55.188976f, 42.526836f, 54.273525f, 43.642937f, 53.001858f, 43.899544f);
                pathInstancePath.lineTo(47.78186f, 45.00954f);
                pathInstancePath.cubicTo(44.80291f, 45.824276f, 42.832962f, 48.65292f, 43.10186f, 51.72954f);
                pathInstancePath.cubicTo(43.253216f, 54.978493f, 45.85291f, 57.578186f, 49.10186f, 57.72954f);
                pathInstancePath.cubicTo(49.490597f, 57.7739f, 49.88312f, 57.7739f, 50.27186f, 57.72954f);
                pathInstancePath.cubicTo(51.597874f, 57.466736f, 52.909588f, 57.136303f, 54.20186f, 56.73954f);
                pathInstancePath.cubicTo(56.93488f, 55.464977f, 58.72044f, 52.763447f, 58.821857f, 49.749542f);
                pathInstancePath.lineTo(58.821857f, 8.799542f);
                pathInstancePath.cubicTo(58.82681f, 8.668822f, 58.816742f, 8.537967f, 58.79186f, 8.409542f);
                pathInstancePath.close();
                pathInstancePath.moveTo(55.22186f, 46.929543f);
                pathInstancePath.lineTo(55.22186f, 49.629543f);
                pathInstancePath.cubicTo(55.1205f, 51.186485f, 54.209362f, 52.57597f, 52.821857f, 53.289543f);
                pathInstancePath.cubicTo(52.22186f, 53.499542f, 50.03186f, 53.97954f, 49.551857f, 54.069542f);
                pathInstancePath.lineTo(49.10186f, 54.069542f);
                pathInstancePath.cubicTo(47.75794f, 53.90634f, 46.736618f, 52.78289f, 46.70186f, 51.429543f);
                pathInstancePath.cubicTo(46.596306f, 50.14698f, 47.320515f, 48.939964f, 48.501858f, 48.429543f);
                pathInstancePath.lineTo(53.72186f, 47.379543f);
                pathInstancePath.cubicTo(54.237686f, 47.288513f, 54.741104f, 47.13749f, 55.22186f, 46.929543f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.221859f, 54.909542f);
                pathInstancePath.lineTo(19.221859f, 57.609543f);
                pathInstancePath.cubicTo(19.130981f, 59.169193f, 18.232416f, 60.568222f, 16.851858f, 61.29954f);
                pathInstancePath.cubicTo(16.281858f, 61.47954f, 14.091859f, 61.95954f, 13.641859f, 62.07954f);
                pathInstancePath.cubicTo(12.914038f, 62.138298f, 12.194885f, 61.88948f, 11.658997f, 61.393497f);
                pathInstancePath.cubicTo(11.123108f, 60.897514f, 10.819491f, 60.199726f, 10.821858f, 59.469543f);
                pathInstancePath.cubicTo(10.711464f, 58.194347f, 11.422289f, 56.98956f, 12.591859f, 56.469543f);
                pathInstancePath.lineTo(17.75186f, 55.449543f);
                pathInstancePath.cubicTo(18.261635f, 55.328793f, 18.75514f, 55.147507f, 19.221859f, 54.909542f);
                pathInstancePath.lineTo(19.221859f, 54.909542f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint6);
                canvas.drawPath(pathInstancePath, paintInstancePaint7);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
