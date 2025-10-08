package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_makesticker extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(45.778526f, 30.214539f);
                pathInstancePath.cubicTo(49.081486f, 30.84791f, 51.450775f, 33.253143f, 52.8864f, 37.430233f);
                pathInstancePath.cubicTo(55.8525f, 45.68331f, 56.51553f, 52.588856f, 54.875492f, 58.146873f);
                pathInstancePath.cubicTo(52.415436f, 66.4839f, 44.39303f, 70.101944f, 38.50005f, 68.708694f);
                pathInstancePath.cubicTo(34.571396f, 67.77986f, 29.517519f, 64.68938f, 23.338419f, 59.437252f);
                pathInstancePath.cubicTo(24.350294f, 59.059837f, 25.613247f, 57.688484f, 27.12728f, 55.323193f);
                pathInstancePath.cubicTo(29.323425f, 51.892273f, 31.253998f, 48.912968f, 32.919f, 46.38527f);
                pathInstancePath.cubicTo(33.888855f, 46.39802f, 34.672478f, 46.35123f, 35.26987f, 46.2449f);
                pathInstancePath.cubicTo(35.867268f, 46.138565f, 36.6064f, 45.914318f, 37.48727f, 45.572155f);
                pathInstancePath.cubicTo(37.40213f, 46.584316f, 37.32685f, 48.072098f, 37.261433f, 50.035503f);
                pathInstancePath.cubicTo(37.241043f, 50.647446f, 37.312336f, 51.659504f, 37.47531f, 53.07168f);
                pathInstancePath.lineTo(41.148655f, 52.354572f);
                pathInstancePath.cubicTo(40.914017f, 50.71583f, 40.85609f, 49.006424f, 40.974865f, 47.226345f);
                pathInstancePath.cubicTo(41.093643f, 45.446266f, 41.48562f, 42.85337f, 42.150784f, 39.44766f);
                pathInstancePath.cubicTo(40.5247f, 40.950073f, 38.015854f, 42.039837f, 34.62424f, 42.716946f);
                pathInstancePath.cubicTo(31.232626f, 43.394054f, 28.46228f, 41.32225f, 26.3132f, 36.50153f);
                pathInstancePath.cubicTo(28.04107f, 35.125057f, 30.099058f, 33.957783f, 32.487164f, 32.999714f);
                pathInstancePath.cubicTo(39.954815f, 30.003813f, 43.4097f, 29.760296f, 45.778526f, 30.214539f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.620173f, 39.109573f);
                pathInstancePath.cubicTo(23.714043f, 41.023975f, 24.638653f, 42.432095f, 25.394f, 43.33393f);
                pathInstancePath.cubicTo(26.086401f, 44.160618f, 27.076878f, 44.968838f, 28.365427f, 45.758595f);
                pathInstancePath.lineTo(28.72424f, 45.973526f);
                pathInstancePath.lineTo(22.198887f, 55.95263f);
                pathInstancePath.cubicTo(21.884142f, 56.72923f, 21.067291f, 56.90888f, 19.748337f, 56.491573f);
                pathInstancePath.cubicTo(18.429382f, 56.07427f, 17.06819f, 55.019695f, 15.664758f, 53.32785f);
                pathInstancePath.cubicTo(14.953229f, 52.681393f, 15.718515f, 50.320522f, 17.960617f, 46.245247f);
                pathInstancePath.cubicTo(20.202719f, 42.16997f, 21.755903f, 39.791412f, 22.620173f, 39.109573f);
                pathInstancePath.close();
                pathInstancePath.moveTo(34.474457f, 4.6062756f);
                pathInstancePath.lineTo(34.574173f, 4.789221f);
                pathInstancePath.lineTo(43.63032f, 26.455156f);
                pathInstancePath.cubicTo(39.38776f, 26.774252f, 35.454304f, 27.664724f, 31.829952f, 29.12657f);
                pathInstancePath.cubicTo(28.432121f, 30.49705f, 25.461699f, 32.108444f, 22.918678f, 33.960754f);
                pathInstancePath.lineTo(22.415773f, 34.33443f);
                pathInstancePath.lineTo(9.578569f, 20.993546f);
                pathInstancePath.cubicTo(8.683188f, 18.704235f, 8.827061f, 17.106443f, 10.010185f, 16.200167f);
                pathInstancePath.cubicTo(11.19331f, 15.293893f, 12.580303f, 15.235321f, 14.1711645f, 16.024452f);
                pathInstancePath.cubicTo(16.817709f, 18.395409f, 20.184057f, 21.316442f, 24.270212f, 24.787556f);
                pathInstancePath.cubicTo(26.427685f, 26.620287f, 27.761436f, 25.698898f, 29.636843f, 24.913223f);
                pathInstancePath.cubicTo(31.51225f, 24.127548f, 32.828293f, 22.56533f, 32.121174f, 20.134615f);
                pathInstancePath.cubicTo(31.058271f, 16.480904f, 29.788193f, 11.989088f, 28.310938f, 6.659167f);
                pathInstancePath.cubicTo(28.101292f, 4.825618f, 28.88989f, 3.664162f, 30.676737f, 3.1747994f);
                pathInstancePath.cubicTo(32.39211f, 2.7050111f, 33.658016f, 3.18217f, 34.474457f, 4.6062756f);
                pathInstancePath.close();
                pathInstancePath.moveTo(53.591957f, 3.6470444f);
                pathInstancePath.cubicTo(53.8487f, 3.7227223f, 54.049496f, 3.9235163f, 54.12517f, 4.1802573f);
                pathInstancePath.lineTo(55.354355f, 8.350333f);
                pathInstancePath.lineTo(59.46684f, 9.677218f);
                pathInstancePath.cubicTo(59.88114f, 9.810892f, 60.108635f, 10.255113f, 59.97496f, 10.669414f);
                pathInstancePath.cubicTo(59.897133f, 10.910631f, 59.708057f, 11.099707f, 59.46684f, 11.177535f);
                pathInstancePath.lineTo(55.354355f, 12.50442f);
                pathInstancePath.lineTo(54.12517f, 16.674496f);
                pathInstancePath.cubicTo(54.002087f, 17.092066f, 53.5638f, 17.330793f, 53.146233f, 17.207708f);
                pathInstancePath.cubicTo(52.889492f, 17.13203f, 52.688698f, 16.931238f, 52.613018f, 16.674496f);
                pathInstancePath.lineTo(51.383835f, 12.50442f);
                pathInstancePath.lineTo(47.27135f, 11.177535f);
                pathInstancePath.cubicTo(46.85705f, 11.043861f, 46.629555f, 10.599641f, 46.76323f, 10.18534f);
                pathInstancePath.cubicTo(46.841057f, 9.944122f, 47.030132f, 9.755047f, 47.27135f, 9.677218f);
                pathInstancePath.lineTo(51.383835f, 8.350333f);
                pathInstancePath.lineTo(52.613018f, 4.1802573f);
                pathInstancePath.cubicTo(52.736103f, 3.762688f, 53.17439f, 3.5239604f, 53.591957f, 3.6470444f);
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
