package tt2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.view.ImagePreviewViewPager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes10.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f366982a;

    /* renamed from: b, reason: collision with root package name */
    public final MMViewPager f366983b;

    /* renamed from: c, reason: collision with root package name */
    public final ImagePreviewViewPager f366984c;

    public i(ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f366982a = oh5.h.a(h.f366981d);
        ViewStub viewStub = (ViewStub) parent.findViewById(R.id.pwn);
        if (viewStub != null) {
            viewStub.setLayoutResource(a() ? R.layout.dck : R.layout.dcl);
        }
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        m2.j("MicroMsg.ImagePreviewViewPagerWrapper", "useMMViewPager: " + a(), null);
        if (a()) {
            this.f366983b = viewInflate != null ? (MMViewPager) viewInflate.findViewById(R.id.ghs) : null;
        } else {
            this.f366984c = viewInflate != null ? (ImagePreviewViewPager) viewInflate.findViewById(R.id.ghs) : null;
        }
    }

    public final boolean a() {
        return ((Boolean) this.f366982a.getValue()).booleanValue();
    }

    public final void b(int i16, boolean z16) {
        if (a()) {
            MMViewPager mMViewPager = this.f366983b;
            if (mMViewPager != null) {
                mMViewPager.setCurrentItem(i16, z16, false);
                return;
            }
            return;
        }
        ImagePreviewViewPager imagePreviewViewPager = this.f366984c;
        if (imagePreviewViewPager != null) {
            imagePreviewViewPager.setCurrentItem(i16, z16);
        }
    }
}
