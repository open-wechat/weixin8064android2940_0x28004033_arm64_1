package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_store extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        pathInstancePath.moveTo(57.633965f, 9.0f);
        pathInstancePath.cubicTo(59.022125f, 9.0f, 60.22899f, 9.952359f, 60.55175f, 11.302474f);
        pathInstancePath.lineTo(63.165745f, 21.857216f);
        pathInstancePath.lineTo(64.22144f, 26.365154f);
        pathInstancePath.lineTo(64.43785f, 27.441593f);
        pathInstancePath.lineTo(64.485016f, 27.876934f);
        pathInstancePath.lineTo(64.5f, 28.5f);
        pathInstancePath.cubicTo(64.5f, 32.067497f, 62.720844f, 35.219448f, 60.00142f, 37.116974f);
        pathInstancePath.lineTo(60.0f, 57.0f);
        pathInstancePath.cubicTo(60.0f, 60.31371f, 57.31371f, 63.0f, 54.0f, 63.0f);
        pathInstancePath.lineTo(18.0f, 63.0f);
        pathInstancePath.cubicTo(14.686292f, 63.0f, 12.0f, 60.31371f, 12.0f, 57.0f);
        pathInstancePath.lineTo(11.997218f, 37.116024f);
        pathInstancePath.cubicTo(9.425892f, 35.321236f, 7.6955304f, 32.404793f, 7.515537f, 29.076105f);
        pathInstancePath.lineTo(7.5005007f, 28.331959f);
        pathInstancePath.lineTo(7.5320573f, 27.673414f);
        pathInstancePath.lineTo(7.6225233f, 27.12065f);
        pathInstancePath.lineTo(8.009304f, 25.350775f);
        pathInstancePath.lineTo(8.561779f, 23.013548f);
        pathInstancePath.lineTo(11.474615f, 11.298241f);
        pathInstancePath.cubicTo(11.798952f, 9.950176f, 13.00485f, 9.0f, 14.391382f, 9.0f);
        pathInstancePath.lineTo(57.633965f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(44.998524f, 33.908928f);
        pathInstancePath.cubicTo(43.164444f, 36.959534f, 39.82051f, 39.0f, 36.0f, 39.0f);
        pathInstancePath.cubicTo(32.17949f, 39.0f, 28.835554f, 36.959534f, 26.998524f, 33.908928f);
        pathInstancePath.cubicTo(25.164446f, 36.959534f, 21.82051f, 39.0f, 18.0f, 39.0f);
        pathInstancePath.cubicTo(17.172033f, 39.0f, 16.36645f, 38.904167f, 15.593735f, 38.72299f);
        pathInstancePath.lineTo(15.6f, 57.0f);
        pathInstancePath.cubicTo(15.6f, 58.223522f, 16.515564f, 59.233204f, 17.69895f, 59.3813f);
        pathInstancePath.lineTo(18.0f, 59.4f);
        pathInstancePath.lineTo(28.1975f, 59.4f);
        pathInstancePath.lineTo(28.2f, 51.0f);
        pathInstancePath.cubicTo(28.2f, 48.496307f, 30.116884f, 46.44033f, 32.563103f, 46.219616f);
        pathInstancePath.lineTo(33.0f, 46.2f);
        pathInstancePath.lineTo(39.0f, 46.2f);
        pathInstancePath.cubicTo(41.503693f, 46.2f, 43.55967f, 48.116886f, 43.780384f, 50.563103f);
        pathInstancePath.lineTo(43.8f, 51.0f);
        pathInstancePath.lineTo(43.7975f, 59.4f);
        pathInstancePath.lineTo(54.0f, 59.4f);
        pathInstancePath.cubicTo(55.223522f, 59.4f, 56.233204f, 58.484436f, 56.3813f, 57.301052f);
        pathInstancePath.lineTo(56.40025f, 57.0f);
        pathInstancePath.lineTo(56.40025f, 38.7244f);
        pathInstancePath.cubicTo(55.62937f, 38.904663f, 54.82582f, 39.0f, 54.0f, 39.0f);
        pathInstancePath.cubicTo(50.17949f, 39.0f, 46.835556f, 36.959534f, 44.998524f, 33.908928f);
        pathInstancePath.close();
        pathInstancePath.moveTo(39.0f, 49.8f);
        pathInstancePath.lineTo(33.0f, 49.8f);
        pathInstancePath.cubicTo(32.4201f, 49.8f, 31.936275f, 50.211338f, 31.824379f, 50.75816f);
        pathInstancePath.lineTo(31.8f, 51.0f);
        pathInstancePath.lineTo(31.7975f, 59.4f);
        pathInstancePath.lineTo(40.197502f, 59.4f);
        pathInstancePath.lineTo(40.2f, 51.0f);
        pathInstancePath.cubicTo(40.2f, 50.4201f, 39.788662f, 49.936275f, 39.24184f, 49.82438f);
        pathInstancePath.lineTo(39.0f, 49.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(57.165f, 12.6f);
        pathInstancePath.lineTo(14.859f, 12.6f);
        pathInstancePath.lineTo(12.154565f, 23.470837f);
        pathInstancePath.lineTo(11.302928f, 27.062828f);
        pathInstancePath.lineTo(11.129005f, 27.893248f);
        pathInstancePath.lineTo(11.102083f, 28.272745f);
        pathInstancePath.lineTo(11.1f, 28.5f);
        pathInstancePath.cubicTo(11.1f, 32.310764f, 14.189235f, 35.4f, 18.0f, 35.4f);
        pathInstancePath.cubicTo(20.27556f, 35.4f, 22.355082f, 34.29236f, 23.632847f, 32.48364f);
        pathInstancePath.lineTo(23.913208f, 32.05398f);
        pathInstancePath.lineTo(24.427013f, 31.199373f);
        pathInstancePath.cubicTo(25.28073f, 29.779396f, 27.123922f, 29.32035f, 28.5439f, 30.174067f);
        pathInstancePath.cubicTo(28.963745f, 30.426485f, 29.31539f, 30.77788f, 29.568108f, 31.197548f);
        pathInstancePath.lineTo(30.08252f, 32.05179f);
        pathInstancePath.lineTo(30.08252f, 32.05179f);
        pathInstancePath.cubicTo(31.32504f, 34.115143f, 33.54926f, 35.4f, 36.0f, 35.4f);
        pathInstancePath.cubicTo(38.27556f, 35.4f, 40.355083f, 34.29236f, 41.632847f, 32.48364f);
        pathInstancePath.lineTo(41.913208f, 32.05398f);
        pathInstancePath.lineTo(42.427013f, 31.199373f);
        pathInstancePath.cubicTo(43.28073f, 29.779396f, 45.12392f, 29.32035f, 46.5439f, 30.174067f);
        pathInstancePath.cubicTo(46.963745f, 30.426485f, 47.31539f, 30.77788f, 47.568108f, 31.197548f);
        pathInstancePath.lineTo(48.08252f, 32.05179f);
        pathInstancePath.lineTo(48.08252f, 32.05179f);
        pathInstancePath.cubicTo(49.325043f, 34.115143f, 51.54926f, 35.4f, 54.0f, 35.4f);
        pathInstancePath.cubicTo(57.810764f, 35.4f, 60.9f, 32.310764f, 60.9f, 28.5f);
        pathInstancePath.lineTo(60.890583f, 28.100388f);
        pathInstancePath.lineTo(60.852985f, 27.784323f);
        pathInstancePath.lineTo(60.63604f, 26.783978f);
        pathInstancePath.lineTo(58.746635f, 18.949688f);
        pathInstancePath.lineTo(57.165f, 12.6f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
