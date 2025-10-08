package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_star_new extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(46.962925f, 20.391665f);
            pathInstancePath.lineTo(46.431343f, 28.663982f);
            pathInstancePath.lineTo(58.458202f, 28.663982f);
            pathInstancePath.cubicTo(62.498623f, 28.663982f, 65.536125f, 32.81999f, 64.92497f, 36.953964f);
            pathInstancePath.lineTo(64.845406f, 37.396618f);
            pathInstancePath.lineTo(60.559032f, 57.62854f);
            pathInstancePath.cubicTo(59.92328f, 60.605885f, 57.498554f, 62.76747f, 54.628498f, 62.976185f);
            pathInstancePath.lineTo(54.17183f, 62.992744f);
            pathInstancePath.lineTo(13.05f, 62.97731f);
            pathInstancePath.cubicTo(11.393586f, 62.975563f, 10.0511265f, 61.6326f, 10.05f, 59.976185f);
            pathInstancePath.lineTo(10.05f, 34.23547f);
            pathInstancePath.cubicTo(10.05f, 32.578617f, 11.393146f, 31.23547f, 13.05f, 31.23547f);
            pathInstancePath.lineTo(20.373611f, 31.23547f);
            pathInstancePath.lineTo(24.159416f, 31.146284f);
            pathInstancePath.lineTo(25.41086f, 31.091139f);
            pathInstancePath.lineTo(25.914228f, 31.047783f);
            pathInstancePath.cubicTo(25.949434f, 31.042871f, 25.977732f, 31.037928f, 25.99912f, 31.032951f);
            pathInstancePath.cubicTo(30.064634f, 30.087223f, 33.16942f, 23.813648f, 33.739548f, 18.203745f);
            pathInstancePath.lineTo(33.77049f, 17.723846f);
            pathInstancePath.lineTo(33.835743f, 16.006575f);
            pathInstancePath.lineTo(33.902138f, 15.181364f);
            pathInstancePath.cubicTo(34.121975f, 13.057724f, 34.799442f, 10.561272f, 37.143444f, 9.532442f);
            pathInstancePath.cubicTo(43.304684f, 6.828153f, 47.301086f, 15.0369625f, 46.962925f, 20.391665f);
            pathInstancePath.close();
            pathInstancePath.moveTo(38.59032f, 12.828888f);
            pathInstancePath.cubicTo(38.11093f, 13.039301f, 37.74496f, 13.712654f, 37.55388f, 14.9706745f);
            pathInstancePath.lineTo(37.490543f, 15.470076f);
            pathInstancePath.lineTo(37.433147f, 16.143272f);
            pathInstancePath.lineTo(37.36303f, 17.955486f);
            pathInstancePath.lineTo(37.3211f, 18.567734f);
            pathInstancePath.cubicTo(36.563286f, 26.024414f, 32.47689f, 33.2222f, 26.814781f, 34.53933f);
            pathInstancePath.lineTo(26.522924f, 34.593815f);
            pathInstancePath.lineTo(25.913412f, 34.661156f);
            pathInstancePath.lineTo(25.368773f, 34.69824f);
            pathInstancePath.lineTo(24.599f, 34.729f);
            pathInstancePath.lineTo(24.599f, 59.38f);
            pathInstancePath.lineTo(54.041367f, 59.39511f);
            pathInstancePath.lineTo(54.36739f, 59.385666f);
            pathInstancePath.cubicTo(55.5133f, 59.302334f, 56.532146f, 58.472706f, 56.935238f, 57.258003f);
            pathInstancePath.lineTo(57.037205f, 56.8824f);
            pathInstancePath.lineTo(61.30219f, 36.75975f);
            pathInstancePath.lineTo(61.363678f, 36.42747f);
            pathInstancePath.cubicTo(61.659916f, 34.423664f, 60.301155f, 32.50366f, 58.750786f, 32.284706f);
            pathInstancePath.lineTo(58.458202f, 32.263985f);
            pathInstancePath.lineTo(42.592583f, 32.263985f);
            pathInstancePath.lineTo(43.370083f, 20.16477f);
            pathInstancePath.cubicTo(43.6445f, 15.819415f, 40.781006f, 11.8673525f, 38.59032f, 12.828888f);
            pathInstancePath.close();
            pathInstancePath.moveTo(20.999f, 34.821f);
            pathInstancePath.lineTo(20.373611f, 34.835472f);
            pathInstancePath.lineTo(13.647f, 34.833f);
            pathInstancePath.lineTo(13.647f, 59.376f);
            pathInstancePath.lineTo(20.999f, 59.379f);
            pathInstancePath.lineTo(20.999f, 34.821f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
