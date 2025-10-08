package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_rtoswatch extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.683946f, 0.5003838f);
        pathInstancePath.cubicTo(15.356182f, 0.5164721f, 15.969986f, 1.0364932f, 16.10819f, 1.7014544f);
        pathInstancePath.lineTo(16.112272f, 1.7230663f);
        pathInstancePath.lineTo(16.817043f, 5.8671956f);
        pathInstancePath.cubicTo(18.633425f, 7.295892f, 19.8f, 9.514156f, 19.8f, 12.005002f);
        pathInstancePath.cubicTo(19.8f, 14.496301f, 18.633f, 16.714918f, 16.816051f, 18.143587f);
        pathInstancePath.lineTo(16.112272f, 22.28018f);
        pathInstancePath.lineTo(16.10819f, 22.301792f);
        pathInstancePath.cubicTo(15.969986f, 22.966753f, 15.356182f, 23.486774f, 14.683946f, 23.502863f);
        pathInstancePath.lineTo(14.651892f, 23.503246f);
        pathInstancePath.lineTo(9.345087f, 23.503246f);
        pathInstancePath.cubicTo(8.67163f, 23.503246f, 8.049007f, 22.99393f, 7.8957305f, 22.33336f);
        pathInstancePath.lineTo(7.8887877f, 22.301792f);
        pathInstancePath.lineTo(7.8847075f, 22.28018f);
        pathInstancePath.lineTo(7.1809754f, 18.141249f);
        pathInstancePath.cubicTo(5.3657274f, 16.7125f, 4.2f, 14.494943f, 4.2f, 12.005002f);
        pathInstancePath.cubicTo(4.2f, 9.515514f, 5.3653035f, 7.2983117f, 7.179985f, 5.8695345f);
        pathInstancePath.lineTo(7.8847075f, 1.7230663f);
        pathInstancePath.lineTo(7.8887877f, 1.7014544f);
        pathInstancePath.lineTo(7.8957305f, 1.6698858f);
        pathInstancePath.cubicTo(8.049007f, 1.009315f, 8.67163f, 0.5f, 9.345087f, 0.5f);
        pathInstancePath.lineTo(14.683946f, 0.5003838f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.4010315f, 18.929773f);
        pathInstancePath.lineTo(9.065f, 22.063046f);
        pathInstancePath.cubicTo(9.100064f, 22.186333f, 9.227836f, 22.293056f, 9.331161f, 22.302124f);
        pathInstancePath.lineTo(14.651892f, 22.302746f);
        pathInstancePath.cubicTo(14.757515f, 22.302746f, 14.895452f, 22.191483f, 14.9294815f, 22.072903f);
        pathInstancePath.lineTo(14.932f, 22.062645f);
        pathInstancePath.lineTo(15.595965f, 18.931337f);
        pathInstancePath.cubicTo(14.519932f, 19.491592f, 13.296931f, 19.808254f, 12.0f, 19.808254f);
        pathInstancePath.cubicTo(10.701862f, 19.808254f, 9.477793f, 19.491003f, 8.4010315f, 18.929773f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 5.402251f);
        pathInstancePath.cubicTo(8.35492f, 5.402251f, 5.4f, 8.358403f, 5.4f, 12.005002f);
        pathInstancePath.cubicTo(5.4f, 15.651601f, 8.35492f, 18.607754f, 12.0f, 18.607754f);
        pathInstancePath.cubicTo(15.64508f, 18.607754f, 18.6f, 15.651601f, 18.6f, 12.005002f);
        pathInstancePath.cubicTo(18.6f, 8.358403f, 15.64508f, 5.402251f, 12.0f, 5.402251f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.651892f, 1.7005002f);
        pathInstancePath.lineTo(9.345087f, 1.7005002f);
        pathInstancePath.lineTo(9.331161f, 1.7011226f);
        pathInstancePath.cubicTo(9.227836f, 1.7101886f, 9.100064f, 1.8169131f, 9.067499f, 1.9303421f);
        pathInstancePath.lineTo(9.065f, 1.9402001f);
        pathInstancePath.lineTo(8.399031f, 5.0812755f);
        pathInstancePath.cubicTo(9.476275f, 4.5193954f, 10.701058f, 4.2017508f, 12.0f, 4.2017508f);
        pathInstancePath.cubicTo(13.297735f, 4.2017508f, 14.521449f, 4.5188055f, 15.597967f, 5.0797105f);
        pathInstancePath.lineTo(14.932f, 1.9406003f);
        pathInstancePath.lineTo(14.9294815f, 1.9303428f);
        pathInstancePath.cubicTo(14.895452f, 1.8117635f, 14.757515f, 1.7005002f, 14.651892f, 1.7005002f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(16777215);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
