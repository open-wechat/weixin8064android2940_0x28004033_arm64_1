package b45;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ek;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class h3 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f12118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12119e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12120f;

    public h3(SelectConversationUI selectConversationUI, ImageView imageView, String str) {
        this.f12120f = selectConversationUI;
        this.f12118d = imageView;
        this.f12119e = str;
    }

    @Override // wt0.u
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Weishi", "dealRetransmitFromWeishiVideoMiniProgram, image load fail:%", this.f12119e);
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "SelectConversationUI#WEISHITHUMB";
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) throws Resources.NotFoundException {
        ImageView imageView;
        int i16;
        int i17;
        Bitmap bitmapCreateScaledBitmap;
        SelectConversationUI selectConversationUI = this.f12120f;
        if (selectConversationUI.isFinishing() || bitmap == null || bitmap.isRecycled() || (imageView = this.f12118d) == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i18 = SelectConversationUI.f197614v2;
        float f16 = height / width;
        int iE = lk.e(selectConversationUI, R.dimen.f36446b6);
        int iE2 = lk.e(selectConversationUI, R.dimen.f36445b5);
        if (f16 <= 0.0f || f16 >= 0.5d) {
            if (f16 >= 0.5d && f16 < 1.0f) {
                iE = (int) (iE2 * f16);
                i17 = iE;
            } else if (f16 >= 1.0f && f16 < 2.0f) {
                i16 = (int) (iE2 / f16);
                i17 = iE2;
                iE = i17;
                iE2 = i16;
            } else if (f16 >= 2.0f) {
                i17 = iE2;
                iE2 = iE;
                iE = (int) (iE * f16);
            } else {
                iE = 0;
                i16 = 0;
                iE2 = 0;
                i17 = 0;
            }
            i16 = iE2;
        } else {
            i16 = (int) (iE / f16);
            i17 = iE;
        }
        if (iE <= 0 || i16 <= 0) {
            bitmapCreateScaledBitmap = null;
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i16, iE, true);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(iE2, i17));
        }
        imageView.setImageBitmap(ek.a(bitmapCreateScaledBitmap, true, lk.a(selectConversationUI, 3), false));
    }
}
