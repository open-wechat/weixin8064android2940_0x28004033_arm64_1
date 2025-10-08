package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_security_digital_certificate_privacy extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        pathInstancePath.moveTo(16.0f, 5.99359f);
        pathInstancePath.cubicTo(22.108109f, 5.99359f, 26.36755f, 10.72465f, 28.632223f, 14.876172f);
        pathInstancePath.lineTo(28.763138f, 15.119671f);
        pathInstancePath.lineTo(29.011135f, 15.601697f);
        pathInstancePath.lineTo(29.128204f, 15.839744f);
        pathInstancePath.lineTo(29.011135f, 16.077791f);
        pathInstancePath.lineTo(28.763138f, 16.559816f);
        pathInstancePath.lineTo(28.56504f, 16.925581f);
        pathInstancePath.lineTo(28.356598f, 17.294083f);
        pathInstancePath.lineTo(28.062618f, 17.788277f);
        pathInstancePath.cubicTo(25.68803f, 21.667862f, 21.629042f, 25.685898f, 16.0f, 25.685898f);
        pathInstancePath.cubicTo(10.490726f, 25.685898f, 6.485403f, 21.837023f, 4.0912385f, 18.036058f);
        pathInstancePath.lineTo(3.9373825f, 17.788277f);
        pathInstancePath.lineTo(3.6434028f, 17.294083f);
        pathInstancePath.lineTo(3.4349594f, 16.925581f);
        pathInstancePath.lineTo(3.2368622f, 16.559816f);
        pathInstancePath.lineTo(2.988865f, 16.077791f);
        pathInstancePath.lineTo(2.871795f, 15.839744f);
        pathInstancePath.lineTo(2.988865f, 15.601697f);
        pathInstancePath.lineTo(3.2368622f, 15.119671f);
        pathInstancePath.cubicTo(5.4661236f, 10.912001f, 9.772125f, 5.99359f, 16.0f, 5.99359f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.0f, 7.6602564f);
        pathInstancePath.cubicTo(11.442336f, 7.6602564f, 7.5043116f, 10.817129f, 4.894744f, 15.556579f);
        pathInstancePath.lineTo(4.741f, 15.839f);
        pathInstancePath.lineTo(4.954403f, 16.228586f);
        pathInstancePath.lineTo(5.075791f, 16.442001f);
        pathInstancePath.lineTo(5.3589106f, 16.918198f);
        pathInstancePath.cubicTo(8.028928f, 21.280455f, 11.734427f, 24.01923f, 16.0f, 24.01923f);
        pathInstancePath.cubicTo(20.158934f, 24.01923f, 23.785448f, 21.415682f, 26.428839f, 17.258987f);
        pathInstancePath.lineTo(26.63023f, 16.936195f);
        pathInstancePath.lineTo(26.913593f, 16.460106f);
        pathInstancePath.lineTo(27.042109f, 16.23461f);
        pathInstancePath.lineTo(27.258f, 15.84f);
        pathInstancePath.lineTo(27.113935f, 15.573203f);
        pathInstancePath.cubicTo(24.555195f, 10.925222f, 20.735983f, 7.804577f, 16.309782f, 7.66513f);
        pathInstancePath.lineTo(16.0f, 7.6602564f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16268960);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.0f, 10.630342f);
        pathInstancePath2.cubicTo(13.122927f, 10.630342f, 10.790598f, 12.96267f, 10.790598f, 15.839744f);
        pathInstancePath2.cubicTo(10.790598f, 18.716816f, 13.122927f, 21.049145f, 16.0f, 21.049145f);
        pathInstancePath2.cubicTo(18.877073f, 21.049145f, 21.209402f, 18.716816f, 21.209402f, 15.839744f);
        pathInstancePath2.cubicTo(21.209402f, 12.96267f, 18.877073f, 10.630342f, 16.0f, 10.630342f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(16.0f, 12.2970085f);
        pathInstancePath2.cubicTo(17.956598f, 12.2970085f, 19.542734f, 13.883145f, 19.542734f, 15.839744f);
        pathInstancePath2.cubicTo(19.542734f, 17.796343f, 17.956598f, 19.382479f, 16.0f, 19.382479f);
        pathInstancePath2.cubicTo(14.043402f, 19.382479f, 12.457265f, 17.796343f, 12.457265f, 15.839744f);
        pathInstancePath2.cubicTo(12.457265f, 13.883145f, 14.043402f, 12.2970085f, 16.0f, 12.2970085f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
