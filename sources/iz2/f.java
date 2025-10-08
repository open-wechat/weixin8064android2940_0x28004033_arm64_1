package iz2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public final class f implements v3 {

    /* renamed from: a */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275210a;

    public f(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI) {
        this.f275210a = kidsWatchRegGetInfoUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        boolean zK0 = x8.K0(null);
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275210a;
        if (!zK0) {
            StringBuilder sb6 = new StringBuilder("");
            int i16 = KidsWatchRegGetInfoUI.f134664u;
            sb6.append((Object) kidsWatchRegGetInfoUI.K6().f234347n.getText());
            String string = sb6.toString();
            int length = string.length() - 1;
            int i17 = 0;
            boolean z16 = false;
            while (i17 <= length) {
                boolean z17 = kotlin.jvm.internal.o.i(string.charAt(!z16 ? i17 : length), 32) <= 0;
                if (z16) {
                    if (!z17) {
                        break;
                    }
                    length--;
                } else if (z17) {
                    i17++;
                } else {
                    z16 = true;
                }
            }
            if (x8.K0(string.subSequence(i17, length + 1).toString())) {
                kidsWatchRegGetInfoUI.K6().f234347n.setText((CharSequence) null);
            }
        }
        if (!eo.i.b()) {
            m2.e("MicroMsg.KidsWatchRegGetInfoUI", "SDcard is not available", null);
            return false;
        }
        Bitmap bitmap = kidsWatchRegGetInfoUI.f134673p;
        if (bitmap != null) {
            kotlin.jvm.internal.o.d(bitmap);
            if (!bitmap.isRecycled() && !kidsWatchRegGetInfoUI.f134672o) {
                kidsWatchRegGetInfoUI.K6().f234336c.setImageBitmap(kidsWatchRegGetInfoUI.f134673p);
                kidsWatchRegGetInfoUI.K6().f234336c.setVisibility(0);
                kidsWatchRegGetInfoUI.K6().f234335b.setVisibility(8);
                kidsWatchRegGetInfoUI.f134672o = true;
            }
        }
        return true;
    }

    public String toString() {
        return super.toString() + "|initView2";
    }
}
