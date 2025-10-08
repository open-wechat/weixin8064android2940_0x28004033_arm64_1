package ct2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class h implements f {

    /* renamed from: a, reason: collision with root package name */
    public final WeImageView f205882a;

    public h(ViewGroup parent) {
        o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.e8_, parent, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f205882a = (WeImageView) ((ViewGroup) viewInflate).findViewById(R.id.t7p);
    }

    @Override // ct2.f
    public void a(int i16) {
        WeImageView weImageView = this.f205882a;
        o.d(weImageView);
        if (i16 == 2) {
            weImageView.s(R.raw.livephoto_off_filled, R.color.f35393an);
        } else if (i16 == 1) {
            weImageView.s(R.raw.icons_filled_live_photo, R.color.f35393an);
        } else if (i16 == 3) {
            weImageView.s(R.raw.livephoto_off_filled, R.color.UN_BW_0_Alpha_0_3);
        }
    }

    @Override // ct2.f
    public void reset() {
    }
}
