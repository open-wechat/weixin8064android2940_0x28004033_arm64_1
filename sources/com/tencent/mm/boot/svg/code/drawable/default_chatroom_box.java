package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_chatroom_box extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 192;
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
        paintInstancePaint3.setColor(-526345);
        paintInstancePaint3.setColor(-526345);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(19.4855f, 0.0f);
        pathInstancePath.lineTo(172.514f, 0.0f);
        pathInstancePath.cubicTo(179.29f, 0.0f, 181.747f, 0.705475f, 184.224f, 2.03021f);
        pathInstancePath.cubicTo(186.701f, 3.35494f, 188.645f, 5.29894f, 189.97f, 7.77597f);
        pathInstancePath.cubicTo(191.295f, 10.253f, 192.0f, 12.71f, 192.0f, 19.4855f);
        pathInstancePath.lineTo(192.0f, 172.514f);
        pathInstancePath.cubicTo(192.0f, 179.29f, 191.295f, 181.747f, 189.97f, 184.224f);
        pathInstancePath.cubicTo(188.645f, 186.701f, 186.701f, 188.645f, 184.224f, 189.97f);
        pathInstancePath.cubicTo(181.747f, 191.295f, 179.29f, 192.0f, 172.514f, 192.0f);
        pathInstancePath.lineTo(19.4855f, 192.0f);
        pathInstancePath.cubicTo(12.71f, 192.0f, 10.253f, 191.295f, 7.77597f, 189.97f);
        pathInstancePath.cubicTo(5.29894f, 188.645f, 3.35494f, 186.701f, 2.03021f, 184.224f);
        pathInstancePath.cubicTo(0.705475f, 181.747f, 0.0f, 179.29f, 0.0f, 172.514f);
        pathInstancePath.lineTo(0.0f, 19.4855f);
        pathInstancePath.cubicTo(0.0f, 12.71f, 0.705475f, 10.253f, 2.03021f, 7.77597f);
        pathInstancePath.cubicTo(3.35494f, 5.29894f, 5.29894f, 3.35494f, 7.77597f, 2.03021f);
        pathInstancePath.cubicTo(10.253f, 0.705475f, 12.71f, 0.0f, 19.4855f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-352965);
        paintInstancePaint4.setColor(-352965);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(96.0f, 138.667f);
        pathInstancePath2.cubicTo(98.7863f, 138.667f, 101.523f, 138.485f, 104.194f, 138.135f);
        pathInstancePath2.cubicTo(104.066f, 136.997f, 104.0f, 135.839f, 104.0f, 134.667f);
        pathInstancePath2.cubicTo(104.0f, 117.73f, 117.73f, 104.0f, 134.667f, 104.0f);
        pathInstancePath2.cubicTo(139.061f, 104.0f, 143.239f, 104.924f, 147.017f, 106.589f);
        pathInstancePath2.cubicTo(148.523f, 102.396f, 149.333f, 97.945f, 149.333f, 93.3333f);
        pathInstancePath2.cubicTo(149.333f, 68.2964f, 125.455f, 48.0f, 96.0f, 48.0f);
        pathInstancePath2.cubicTo(66.5448f, 48.0f, 42.6666f, 68.2964f, 42.6666f, 93.3333f);
        pathInstancePath2.cubicTo(42.6666f, 106.861f, 49.6373f, 119.004f, 60.692f, 127.311f);
        pathInstancePath2.lineTo(59.0808f, 141.171f);
        pathInstancePath2.cubicTo(58.9108f, 142.634f, 59.9588f, 143.958f, 61.4217f, 144.128f);
        pathInstancePath2.cubicTo(61.922f, 144.186f, 62.4285f, 144.101f, 62.8826f, 143.884f);
        pathInstancePath2.lineTo(78.7917f, 136.255f);
        pathInstancePath2.cubicTo(84.1905f, 137.819f, 89.9787f, 138.667f, 96.0f, 138.667f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(134.667f, 157.333f);
        pathInstancePath2.cubicTo(147.185f, 157.333f, 157.333f, 147.185f, 157.333f, 134.667f);
        pathInstancePath2.cubicTo(157.333f, 122.148f, 147.185f, 112.0f, 134.667f, 112.0f);
        pathInstancePath2.cubicTo(122.148f, 112.0f, 112.0f, 122.148f, 112.0f, 134.667f);
        pathInstancePath2.cubicTo(112.0f, 147.185f, 122.148f, 157.333f, 134.667f, 157.333f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(148.0f, 137.867f);
        pathInstancePath2.lineTo(148.0f, 131.467f);
        pathInstancePath2.lineTo(121.333f, 131.467f);
        pathInstancePath2.lineTo(121.333f, 137.867f);
        pathInstancePath2.lineTo(148.0f, 137.867f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
