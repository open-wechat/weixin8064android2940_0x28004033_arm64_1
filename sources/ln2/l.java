package ln2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.sticker.StickerEffectView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class l extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f298856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StickerEffectView f298857e;

    public l(StickerEffectView stickerEffectView) {
        this.f298857e = stickerEffectView;
        ArrayList arrayList = new ArrayList(2);
        this.f298856d = arrayList;
        arrayList.add(null);
        arrayList.add(null);
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object obj) {
        o.g(container, "container");
        o.g(obj, "obj");
        container.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return 2;
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        StickerEffectView stickerEffectView = this.f298857e;
        return i16 == 0 ? stickerEffectView.getContext().getString(R.string.hu_) : stickerEffectView.getContext().getString(R.string.hua);
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        o.g(container, "container");
        boolean z16 = i16 == 1;
        View viewInflate = LayoutInflater.from(container.getContext()).inflate(R.layout.agd, container, false);
        o.d(viewInflate);
        StickerEffectView stickerEffectView = this.f298857e;
        k kVar = new k(stickerEffectView, viewInflate, z16);
        if (z16) {
            stickerEffectView.getMoreDiffCallback();
        } else {
            stickerEffectView.getHistoryDiffCallback();
        }
        this.f298856d.set(i16, kVar);
        RecyclerView recyclerView = kVar.f298854b;
        container.addView(recyclerView);
        return recyclerView;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        o.g(view, "view");
        o.g(obj, "obj");
        return o.b(view, obj);
    }
}
