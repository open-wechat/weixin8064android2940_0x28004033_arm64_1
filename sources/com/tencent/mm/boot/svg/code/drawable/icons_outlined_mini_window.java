package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mini_window extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(58.5f, 9.0f);
        pathInstancePath.cubicTo(60.15625f, 9.0f, 61.5f, 10.34375f, 61.5f, 12.0f);
        pathInstancePath.lineTo(61.5f, 36.0f);
        pathInstancePath.lineTo(57.898438f, 36.0f);
        pathInstancePath.lineTo(57.898438f, 12.601562f);
        pathInstancePath.lineTo(9.601562f, 12.601562f);
        pathInstancePath.lineTo(9.601562f, 53.398438f);
        pathInstancePath.lineTo(36.0f, 53.398438f);
        pathInstancePath.lineTo(36.0f, 57.0f);
        pathInstancePath.lineTo(9.0f, 57.0f);
        pathInstancePath.cubicTo(7.34375f, 57.0f, 6.0f, 55.65625f, 6.0f, 54.0f);
        pathInstancePath.lineTo(6.0f, 12.0f);
        pathInstancePath.cubicTo(6.0f, 10.34375f, 7.34375f, 9.0f, 9.0f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(58.5f, 9.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(63.0f, 38.398438f);
        pathInstancePath2.cubicTo(65.65234f, 38.398438f, 67.80078f, 40.55078f, 67.80078f, 43.19922f);
        pathInstancePath2.lineTo(67.80078f, 60.0f);
        pathInstancePath2.cubicTo(67.80078f, 62.652344f, 65.65234f, 64.80078f, 63.0f, 64.80078f);
        pathInstancePath2.lineTo(43.19922f, 64.80078f);
        pathInstancePath2.cubicTo(40.55078f, 64.80078f, 38.398438f, 62.652344f, 38.398438f, 60.0f);
        pathInstancePath2.lineTo(38.398438f, 43.19922f);
        pathInstancePath2.cubicTo(38.398438f, 40.55078f, 40.55078f, 38.398438f, 43.19922f, 38.398438f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(63.0f, 42.0f);
        pathInstancePath2.lineTo(43.19922f, 42.0f);
        pathInstancePath2.cubicTo(42.539062f, 42.0f, 42.0f, 42.539062f, 42.0f, 43.19922f);
        pathInstancePath2.lineTo(42.0f, 60.0f);
        pathInstancePath2.cubicTo(42.0f, 60.664062f, 42.539062f, 61.19922f, 43.19922f, 61.19922f);
        pathInstancePath2.lineTo(63.0f, 61.19922f);
        pathInstancePath2.cubicTo(63.664062f, 61.19922f, 64.19922f, 60.664062f, 64.19922f, 60.0f);
        pathInstancePath2.lineTo(64.19922f, 43.19922f);
        pathInstancePath2.cubicTo(64.19922f, 42.539062f, 63.664062f, 42.0f, 63.0f, 42.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(63.0f, 42.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        WeChatSVGRenderC2Java.checkForImageDataURL("data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAEgAAABICAYAAABV7bNHAAAABmJLR0QA/wD/AP+gvaeTAAAA4ElEQVR4nO3SMQ4BQRhA4YdWo5J1D9G4hKNwARrHcQw3IHECLY0oKSzJJnbNym5MzPuSv9uZzL78IEmSJEmSJElqSK/Bu1bABTgGft8H5sA0n22Db4nOGrgBZ2ASeGaUn3nO31pQ/NETMA44l5FIoCGwo/izIZuUzAbBd5GSCgT1IyUXCOpFSjIQhEdKNhA8Iu2pjpR0IPgcKflAUB3JQLmySDMM9JIBB4pBrhio4N0mRR+o08Adg3xCZMCGR6w23hKlJeVbUWei1P31A2JnIEmSJEmSJEmSJEmSJEmS1IY7rPp8GRf5MfoAAAAASUVORK5CYII=");
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(16.503906f, 37.5f);
        pathInstancePath3.lineTo(16.503906f, 33.898438f);
        pathInstancePath3.lineTo(28.453125f, 33.898438f);
        pathInstancePath3.lineTo(16.261719f, 21.703125f);
        pathInstancePath3.lineTo(18.804688f, 19.15625f);
        pathInstancePath3.lineTo(30.898438f, 31.25f);
        pathInstancePath3.lineTo(30.902344f, 19.5f);
        pathInstancePath3.lineTo(34.503906f, 19.5f);
        pathInstancePath3.lineTo(34.5f, 34.847656f);
        pathInstancePath3.lineTo(34.503906f, 34.85547f);
        pathInstancePath3.lineTo(34.5f, 34.85547f);
        pathInstancePath3.lineTo(34.503906f, 36.0f);
        pathInstancePath3.cubicTo(34.503906f, 36.73828f, 33.972656f, 37.347656f, 33.273438f, 37.476562f);
        pathInstancePath3.lineTo(33.003906f, 37.5f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(16.503906f, 37.5f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
