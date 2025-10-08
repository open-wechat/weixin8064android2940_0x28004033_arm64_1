package ct2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a implements f {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f205875a;

    /* renamed from: b, reason: collision with root package name */
    public final WeImageView f205876b;

    public a(ViewGroup parent) {
        o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.e89, parent, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f205875a = (ViewGroup) viewGroup.findViewById(R.id.f39615sc3);
        this.f205876b = (WeImageView) viewGroup.findViewById(R.id.f39553sc0);
    }

    @Override // ct2.f
    public void a(int i16) {
        WeImageView weImageView = this.f205876b;
        o.d(weImageView);
        if (i16 == 2) {
            weImageView.s(R.raw.livephoto_off_filled, R.color.f35393an);
        } else {
            if (i16 == 0 || i16 == 1) {
                weImageView.s(R.raw.icons_filled_live_photo, R.color.f35393an);
            } else if (i16 == 3) {
                weImageView.s(R.raw.livephoto_off_filled, R.color.abx);
            }
        }
        ViewGroup viewGroup = this.f205875a;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
        if (i16 == 0) {
            if (viewGroup == null) {
                return;
            }
            viewGroup.setEnabled(false);
        } else if (i16 == 1) {
            if (viewGroup == null) {
                return;
            }
            viewGroup.setEnabled(true);
        } else if (i16 == 2) {
            if (viewGroup == null) {
                return;
            }
            viewGroup.setEnabled(true);
        } else {
            if (i16 != 3 || viewGroup == null) {
                return;
            }
            viewGroup.setEnabled(false);
        }
    }

    @Override // ct2.f
    public void reset() {
        ViewGroup viewGroup = this.f205875a;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
