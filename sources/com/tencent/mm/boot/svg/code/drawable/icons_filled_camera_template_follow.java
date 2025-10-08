package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_camera_template_follow extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                paintInstancePaint3.setColor(-352965);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.686f, 10.6664f);
                pathInstancePath.lineTo(13.1909f, 12.1422f);
                pathInstancePath.lineTo(14.6667f, 12.647f);
                pathInstancePath.lineTo(13.1909f, 13.1519f);
                pathInstancePath.lineTo(12.686f, 14.6664f);
                pathInstancePath.lineTo(12.1812f, 13.1519f);
                pathInstancePath.lineTo(10.6667f, 12.647f);
                pathInstancePath.lineTo(12.1812f, 12.1422f);
                pathInstancePath.lineTo(12.686f, 10.6664f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.59526f, 8.46167f);
                pathInstancePath.lineTo(7.53815f, 9.4044f);
                pathInstancePath.lineTo(2.47238f, 14.4711f);
                pathInstancePath.lineTo(1.52949f, 13.5283f);
                pathInstancePath.lineTo(6.59526f, 8.46167f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.09579f, 0.663838f);
                pathInstancePath.lineTo(8.15055f, 0.698702f);
                pathInstancePath.lineTo(10.775f, 2.66737f);
                pathInstancePath.lineTo(13.8412f, 1.65356f);
                pathInstancePath.cubicTo(14.1534f, 1.55032f, 14.4499f, 1.84681f, 14.3466f, 2.15894f);
                pathInstancePath.lineTo(13.3323f, 5.22474f);
                pathInstancePath.lineTo(15.3015f, 7.84963f);
                pathInstancePath.cubicTo(15.4884f, 8.09879f, 15.3307f, 8.4468f, 15.0375f, 8.48607f);
                pathInstancePath.lineTo(14.9727f, 8.48961f);
                pathInstancePath.lineTo(11.7277f, 8.41709f);
                pathInstancePath.lineTo(9.87958f, 11.048f);
                pathInstancePath.cubicTo(9.70137f, 11.3017f, 9.32313f, 11.2614f, 9.19366f, 10.9958f);
                pathInstancePath.lineTo(9.17122f, 10.9397f);
                pathInstancePath.lineTo(8.17612f, 7.82312f);
                pathInstancePath.lineTo(5.06043f, 6.82896f);
                pathInstancePath.cubicTo(4.7651f, 6.73465f, 4.69054f, 6.36166f, 4.90534f, 6.15877f);
                pathInstancePath.lineTo(4.95218f, 6.1206f);
                pathInstancePath.lineTo(7.58262f, 4.27203f);
                pathInstancePath.lineTo(7.51057f, 1.02751f);
                pathInstancePath.cubicTo(7.50366f, 0.716075f, 7.83459f, 0.525051f, 8.09579f, 0.663838f);
                pathInstancePath.close();
                pathInstancePath.moveTo(2.69279f, 1.33303f);
                pathInstancePath.lineTo(3.00579f, 2.32728f);
                pathInstancePath.lineTo(4.00004f, 2.69245f);
                pathInstancePath.lineTo(3.00579f, 3.00545f);
                pathInstancePath.lineTo(2.69279f, 3.9997f);
                pathInstancePath.lineTo(2.32762f, 3.00545f);
                pathInstancePath.lineTo(1.33337f, 2.69245f);
                pathInstancePath.lineTo(2.32762f, 2.32728f);
                pathInstancePath.lineTo(2.69279f, 1.33303f);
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
