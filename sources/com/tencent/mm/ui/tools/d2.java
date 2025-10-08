package com.tencent.mm.ui.tools;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Message;
import android.view.MotionEvent;

/* loaded from: classes13.dex */
public class d2 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ CropImageView f197076a;

    public d2(CropImageView cropImageView) {
        this.f197076a = cropImageView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        h2 h2Var;
        int i16 = message.what;
        CropImageView cropImageView = this.f197076a;
        if (i16 == 4659) {
            cropImageView.a();
            return;
        }
        if (i16 == 4658) {
            cropImageView.b();
            return;
        }
        if (i16 != 4660 && i16 == 4661) {
            MotionEvent motionEvent = (MotionEvent) message.obj;
            cropImageView.f196807y = System.currentTimeMillis();
            cropImageView.f196800r = false;
            if (motionEvent.getRawX() - cropImageView.f196794i <= 10.0f && motionEvent.getRawY() - cropImageView.f196795m <= 10.0f && motionEvent.getRawX() - cropImageView.f196794i >= -10.0f && motionEvent.getRawY() - cropImageView.f196795m >= -10.0f) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j16 = cropImageView.f196807y;
                if (j16 != 0) {
                    long j17 = jCurrentTimeMillis - j16;
                    if (j17 < 300 && j17 >= 0 && (h2Var = cropImageView.A) != null) {
                        CropImageNewUI cropImageNewUI = ((t1) h2Var).f197413a;
                        if (cropImageNewUI.f196779h.getVisibility() == 0) {
                            cropImageNewUI.f196779h.setVisibility(4);
                        } else if (cropImageNewUI.f196779h.getVisibility() == 4) {
                            cropImageNewUI.f196779h.setVisibility(0);
                        }
                    }
                }
                cropImageView.f196807y = 0L;
            }
            PointF pointF = cropImageView.f196796n;
            Bitmap bitmap = cropImageView.f196790e;
            if (pointF == null || bitmap == null) {
                return;
            }
            pointF.set(bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        }
    }
}
