package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class vip_outlined_new extends c {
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
        pathInstancePath.moveTo(12.863f, 2.20425f);
        pathInstancePath.cubicTo(12.3867f, 1.93202f, 11.6136f, 1.93182f, 11.137f, 2.20425f);
        pathInstancePath.lineTo(3.86296f, 6.36221f);
        pathInstancePath.cubicTo(3.38672f, 6.63443f, 3.0f, 7.29301f, 3.0f, 7.83273f);
        pathInstancePath.lineTo(3.0f, 16.1673f);
        pathInstancePath.cubicTo(3.0f, 16.7024f, 3.38636f, 17.3654f, 3.86296f, 17.6378f);
        pathInstancePath.lineTo(11.137f, 21.7958f);
        pathInstancePath.cubicTo(11.6133f, 22.068f, 12.3864f, 22.0682f, 12.863f, 21.7958f);
        pathInstancePath.lineTo(20.137f, 17.6378f);
        pathInstancePath.cubicTo(20.6133f, 17.3656f, 21.0f, 16.707f, 21.0f, 16.1673f);
        pathInstancePath.lineTo(21.0f, 7.83273f);
        pathInstancePath.cubicTo(21.0f, 7.29759f, 20.6136f, 6.63464f, 20.137f, 6.36221f);
        pathInstancePath.lineTo(12.863f, 2.20425f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.2f, 7.83273f);
        pathInstancePath.cubicTo(4.2f, 7.71164f, 4.35967f, 7.43961f, 4.4676f, 7.37791f);
        pathInstancePath.lineTo(11.7417f, 3.21995f);
        pathInstancePath.cubicTo(11.8445f, 3.16119f, 12.1556f, 3.16121f, 12.2583f, 3.21995f);
        pathInstancePath.lineTo(19.5324f, 7.37791f);
        pathInstancePath.cubicTo(19.6388f, 7.43872f, 19.8f, 7.71405f, 19.8f, 7.83273f);
        pathInstancePath.lineTo(19.8f, 16.1673f);
        pathInstancePath.cubicTo(19.8f, 16.2884f, 19.6403f, 16.5604f, 19.5324f, 16.6221f);
        pathInstancePath.lineTo(12.2583f, 20.78f);
        pathInstancePath.cubicTo(12.1555f, 20.8388f, 11.8444f, 20.8388f, 11.7417f, 20.78f);
        pathInstancePath.lineTo(4.4676f, 16.6221f);
        pathInstancePath.cubicTo(4.36122f, 16.5613f, 4.2f, 16.286f, 4.2f, 16.1673f);
        pathInstancePath.lineTo(4.2f, 7.83273f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(13.0241f, 8.86849f);
        pathInstancePath2.cubicTo(13.0241f, 9.68987f, 12.451f, 10.1371f, 12.0f, 10.1371f);
        pathInstancePath2.cubicTo(11.549f, 10.1371f, 10.9758f, 9.68987f, 10.9758f, 8.86849f);
        pathInstancePath2.cubicTo(10.9758f, 8.04711f, 11.549f, 7.5999f, 12.0f, 7.5999f);
        pathInstancePath2.cubicTo(12.451f, 7.5999f, 13.0241f, 8.04711f, 13.0241f, 8.86849f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.0f, 11.3371f);
        pathInstancePath2.cubicTo(13.2284f, 11.3371f, 14.2241f, 10.2318f, 14.2241f, 8.86849f);
        pathInstancePath2.cubicTo(14.2241f, 7.50513f, 13.2284f, 6.3999f, 12.0f, 6.3999f);
        pathInstancePath2.cubicTo(10.7716f, 6.3999f, 9.77583f, 7.50513f, 9.77583f, 8.86849f);
        pathInstancePath2.cubicTo(9.77583f, 10.2318f, 10.7716f, 11.3371f, 12.0f, 11.3371f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(11.9999f, 12.0228f);
        pathInstancePath2.cubicTo(10.5801f, 12.0228f, 9.44802f, 12.4223f, 8.65602f, 12.9888f);
        pathInstancePath2.cubicTo(7.89158f, 13.5355f, 7.37048f, 14.3007f, 7.37048f, 15.0485f);
        pathInstancePath2.cubicTo(7.37048f, 15.2952f, 7.38458f, 15.6322f, 7.56667f, 15.9317f);
        pathInstancePath2.cubicTo(7.76665f, 16.2607f, 8.09034f, 16.4281f, 8.43838f, 16.5232f);
        pathInstancePath2.cubicTo(8.77807f, 16.6162f, 9.22166f, 16.6625f, 9.78002f, 16.6888f);
        pathInstancePath2.cubicTo(10.3468f, 16.7155f, 11.074f, 16.7228f, 11.9999f, 16.7228f);
        pathInstancePath2.cubicTo(12.9262f, 16.7228f, 13.6536f, 16.7147f, 14.2208f, 16.687f);
        pathInstancePath2.cubicTo(14.7797f, 16.6597f, 15.2233f, 16.612f, 15.563f, 16.5181f);
        pathInstancePath2.cubicTo(15.9107f, 16.422f, 16.233f, 16.2544f, 16.4326f, 15.9274f);
        pathInstancePath2.cubicTo(16.615f, 15.6285f, 16.6293f, 15.2932f, 16.6293f, 15.0485f);
        pathInstancePath2.cubicTo(16.6293f, 14.3061f, 16.1071f, 13.5411f, 15.3445f, 12.994f);
        pathInstancePath2.cubicTo(14.5531f, 12.4261f, 13.4209f, 12.0228f, 11.9999f, 12.0228f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(8.57048f, 15.0485f);
        pathInstancePath2.cubicTo(8.57048f, 14.8393f, 8.75725f, 14.3917f, 9.35411f, 13.9648f);
        pathInstancePath2.cubicTo(9.9234f, 13.5576f, 10.806f, 13.2228f, 11.9999f, 13.2228f);
        pathInstancePath2.cubicTo(13.1926f, 13.2228f, 14.0751f, 13.5601f, 14.645f, 13.9689f);
        pathInstancePath2.cubicTo(15.2436f, 14.3985f, 15.4293f, 14.8465f, 15.4293f, 15.0485f);
        pathInstancePath2.cubicTo(15.4293f, 15.2131f, 15.4154f, 15.2771f, 15.4098f, 15.2964f);
        pathInstancePath2.cubicTo(15.3915f, 15.3087f, 15.3448f, 15.3334f, 15.2433f, 15.3615f);
        pathInstancePath2.cubicTo(15.0385f, 15.4181f, 14.7061f, 15.4619f, 14.1623f, 15.4884f);
        pathInstancePath2.cubicTo(13.6269f, 15.5146f, 12.925f, 15.5228f, 11.9999f, 15.5228f);
        pathInstancePath2.cubicTo(11.0744f, 15.5228f, 10.3723f, 15.5154f, 9.83643f, 15.4902f);
        pathInstancePath2.cubicTo(9.29215f, 15.4645f, 8.9598f, 15.4218f, 8.75498f, 15.3658f);
        pathInstancePath2.cubicTo(8.65519f, 15.3385f, 8.60881f, 15.3144f, 8.59035f, 15.3022f);
        pathInstancePath2.cubicTo(8.58459f, 15.2823f, 8.57048f, 15.2169f, 8.57048f, 15.0485f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(15.4198f, 15.2882f);
        pathInstancePath2.cubicTo(15.4201f, 15.2883f, 15.4188f, 15.2899f, 15.4151f, 15.2927f);
        pathInstancePath2.cubicTo(15.4178f, 15.2895f, 15.4196f, 15.2881f, 15.4198f, 15.2882f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(8.57999f, 15.2938f);
        pathInstancePath2.cubicTo(8.58024f, 15.2937f, 8.58212f, 15.2951f, 8.58487f, 15.2983f);
        pathInstancePath2.cubicTo(8.58111f, 15.2955f, 8.57974f, 15.2939f, 8.57999f, 15.2938f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
