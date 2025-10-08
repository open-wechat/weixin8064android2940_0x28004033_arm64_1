package com.tencent.mm.plugin.mmsight.segment;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.ui.a2;
import com.tencent.mm.plugin.mmsight.ui.z1;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class m implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMSightEditUI f140254a;

    public m(MMSightEditUI mMSightEditUI) {
        this.f140254a = mMSightEditUI;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.z1
    public void a() {
        MMSightEditUI mMSightEditUI = this.f140254a;
        a2 a2Var = mMSightEditUI.f140059i;
        if (a2Var != null) {
            a2Var.e();
            mMSightEditUI.f140059i = null;
        }
        x3.h(new l(this));
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.z1
    public void b() {
        boolean z16;
        MMSightEditUI mMSightEditUI = this.f140254a;
        m2.j("MicroMsg.MMSightEditUI", "onEditFinish", null);
        try {
            mMSightEditUI.f140066s = true;
            a2 a2Var = mMSightEditUI.f140059i;
            long j16 = a2Var.f140471d;
            long j17 = a2Var.f140472e;
            a2Var.f(false, "");
            mMSightEditUI.f140059i.e();
            mMSightEditUI.f140059i = null;
            if (!mMSightEditUI.f140065r) {
                Intent intent = new Intent();
                intent.putExtra("K_SEGMENTVIDEOPATH", mMSightEditUI.f140058h);
                intent.putExtra("key_seek_look_start_time", j16);
                intent.putExtra("key_seek_end_time", j17);
                mMSightEditUI.setResult(-1, intent);
                mMSightEditUI.finish();
                return;
            }
            Bitmap bitmapP = s63.d.p(mMSightEditUI.f140062o);
            if (bitmapP == null) {
                m2.e("MicroMsg.MMSightEditUI", "getVideoThumb failed!", null);
                return;
            }
            PInt pInt = new PInt();
            PInt pInt2 = new PInt();
            int width = bitmapP.getWidth();
            int height = bitmapP.getHeight();
            int i16 = mMSightEditUI.f140060m.f66766t;
            if (i16 <= 0 || Math.min(width, height) <= i16) {
                z16 = false;
            } else {
                if (width < height) {
                    height = (int) (height / ((width * 1.0f) / i16));
                    width = i16;
                } else {
                    width = (int) (width / ((height * 1.0f) / i16));
                    height = i16;
                }
                z16 = true;
            }
            pInt.value = width;
            pInt2.value = height;
            if (z16) {
                bitmapP = Bitmap.createScaledBitmap(bitmapP, pInt.value, height, true);
            }
            m2.j("MicroMsg.MMSightEditUI", "getBitmap size = [%d, %d]", Integer.valueOf(bitmapP.getWidth()), Integer.valueOf(bitmapP.getHeight()));
            com.tencent.mm.sdk.platformtools.x.z0(bitmapP, 80, Bitmap.CompressFormat.JPEG, mMSightEditUI.f140063p, true);
            Intent intent2 = new Intent();
            intent2.putExtra("K_SEGMENTVIDEOPATH", mMSightEditUI.f140062o);
            intent2.putExtra("KSEGMENTVIDEOTHUMBPATH", mMSightEditUI.f140063p);
            mMSightEditUI.setResult(-1, intent2);
            mMSightEditUI.finish();
        } catch (Exception e16) {
            m2.n("MicroMsg.MMSightEditUI", e16, "save video thumb error", new Object[0]);
            co.a.makeText(mMSightEditUI, R.string.gw9, 1).show();
            mMSightEditUI.finish();
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.z1
    public void c() {
        m2.j("MicroMsg.MMSightEditUI", "onExitEdit", null);
        MMSightEditUI mMSightEditUI = this.f140254a;
        a2 a2Var = mMSightEditUI.f140059i;
        if (a2Var != null) {
            a2Var.f(true, "");
            mMSightEditUI.f140059i.e();
            mMSightEditUI.f140059i = null;
        }
        mMSightEditUI.finish();
    }
}
