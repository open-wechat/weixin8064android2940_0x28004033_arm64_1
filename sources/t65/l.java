package t65;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l extends UIComponent {

    /* renamed from: d */
    public z65.a f361867d;

    /* renamed from: e */
    public MMViewPager f361868e;

    /* renamed from: f */
    public ArrayList f361869f;

    /* renamed from: g */
    public int f361870g;

    /* renamed from: h */
    public String f361871h;

    /* renamed from: i */
    public long f361872i;

    /* renamed from: m */
    public String f361873m;

    /* renamed from: n */
    public boolean f361874n;

    /* renamed from: o */
    public int f361875o;

    /* renamed from: p */
    public boolean f361876p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f361869f = new ArrayList();
        this.f361870g = -1;
        this.f361871h = "";
        this.f361872i = -1L;
        this.f361873m = "";
        this.f361874n = true;
        this.f361875o = -1;
        this.f361876p = true;
    }

    public final WxImageView B3() {
        z65.a aVar;
        MMViewPager mMViewPager = this.f361868e;
        if (mMViewPager == null || (aVar = this.f361867d) == null) {
            return null;
        }
        return aVar.f(mMViewPager.getCurrentItem(), true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        this.f361870g = getIntent().getIntExtra("KEY_IMAGE_CURRENT_INDEX", -1);
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("KEY_IMAGE_DATA");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        this.f361869f = parcelableArrayListExtra;
        String stringExtra = getIntent().getStringExtra("KEY_IMAGE_KEY_WORDS");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f361871h = stringExtra;
        this.f361872i = ((QueryImageData) this.f361869f.get(this.f361870g)).f50555d;
        this.f361873m = ((QueryImageData) this.f361869f.get(this.f361870g)).f50562n;
        this.f361875o = this.f361870g;
        m2.j("MicroMsg.ImageGalleryPageUIC", "currentIndex: " + this.f361870g + ", imageDataSize: " + this.f361869f.size() + ", matchKeywords: " + this.f361871h, null);
        m2.j("MicroMsg.ImageGalleryPageUIC", " " + nk.b(a3.f181960a).x + ", " + nk.b(a3.f181960a).y, null);
        this.f361867d = new z65.a(getActivity(), this.f361869f);
        MMViewPager mMViewPager = (MMViewPager) findViewById(R.id.h_b);
        this.f361868e = mMViewPager;
        if (mMViewPager != null) {
            mMViewPager.setVerticalFadingEdgeEnabled(false);
        }
        MMViewPager mMViewPager2 = this.f361868e;
        if (mMViewPager2 != null) {
            mMViewPager2.setHorizontalFadingEdgeEnabled(false);
        }
        MMViewPager mMViewPager3 = this.f361868e;
        if (mMViewPager3 != null) {
            mMViewPager3.setOnPageChangeListener(new h(this));
        }
        MMViewPager mMViewPager4 = this.f361868e;
        if (mMViewPager4 != null) {
            mMViewPager4.setOffscreenPageLimit(1);
        }
        MMViewPager mMViewPager5 = this.f361868e;
        if (mMViewPager5 != null) {
            mMViewPager5.setAdapter(this.f361867d);
        }
        MMViewPager mMViewPager6 = this.f361868e;
        if (mMViewPager6 != null) {
            mMViewPager6.setCurrentItem(this.f361870g);
        }
        MMViewPager mMViewPager7 = this.f361868e;
        if (mMViewPager7 != null) {
            mMViewPager7.setDoubleClickListener(i.f361859a);
        }
        MMViewPager mMViewPager8 = this.f361868e;
        if (mMViewPager8 != null) {
            mMViewPager8.setLongClickOverListener(new j(this));
        }
        MMViewPager mMViewPager9 = this.f361868e;
        if (mMViewPager9 != null) {
            mMViewPager9.setSingleClickOverListener(new k(this));
        }
    }
}
