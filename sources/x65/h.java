package x65;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x;
import vj.k6;

/* loaded from: classes13.dex */
public class h extends c {
    public Bitmap E;
    public Bitmap F;

    @Override // x65.c
    public Bitmap b(k6 k6Var, boolean z16) {
        if (k6Var == k6.CROP_VIDEO) {
            return z16 ? this.F : this.E;
        }
        return null;
    }

    @Override // x65.c
    public void g() {
        super.g();
        this.E = x.G0(getResources().getDrawable(R.raw.crop_video_unselected));
        this.F = x.G0(getResources().getDrawable(R.raw.crop_video_selected));
    }

    @Override // x65.c
    public boolean j(int i16) {
        boolean zJ = super.j(i16);
        if (f(i16).ordinal() != 6) {
            return zJ;
        }
        return false;
    }
}
