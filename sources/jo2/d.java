package jo2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r2;
import com.tencent.mm.plugin.finder.view.manager.ad.AdStackLayoutManager;

/* loaded from: classes14.dex */
public final class d extends r2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdStackLayoutManager f281623a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f281624b;

    public d(AdStackLayoutManager adStackLayoutManager, RecyclerView recyclerView) {
        this.f281623a = adStackLayoutManager;
        this.f281624b = recyclerView;
    }

    @Override // androidx.recyclerview.widget.r2
    public boolean a(int i16, int i17) {
        a aVar;
        a aVar2;
        AdStackLayoutManager adStackLayoutManager = this.f281623a;
        if (adStackLayoutManager.f124625o) {
            int iOrdinal = adStackLayoutManager.f124618e.ordinal();
            boolean z16 = false;
            if (iOrdinal == 0 || iOrdinal == 1) {
                adStackLayoutManager.getClass();
                if (i16 > 0) {
                    aVar = a.f281617f;
                } else {
                    adStackLayoutManager.getClass();
                    aVar = i16 < 0 ? a.f281616e : a.f281615d;
                }
                adStackLayoutManager.f124628r = aVar;
                int width = adStackLayoutManager.getWidth() * (adStackLayoutManager.getItemCount() - 1);
                int i18 = adStackLayoutManager.f124620g;
                if (1 <= i18 && i18 < width) {
                    z16 = true;
                }
                if (z16) {
                    adStackLayoutManager.f124626p = true;
                }
            } else {
                adStackLayoutManager.getClass();
                if (i17 > 0) {
                    aVar2 = a.f281619h;
                } else {
                    adStackLayoutManager.getClass();
                    aVar2 = i17 < 0 ? a.f281618g : a.f281615d;
                }
                adStackLayoutManager.f124628r = aVar2;
                int width2 = adStackLayoutManager.getWidth() * (adStackLayoutManager.getItemCount() - 1);
                int i19 = adStackLayoutManager.f124620g;
                if (1 <= i19 && i19 < width2) {
                    z16 = true;
                }
                if (z16) {
                    adStackLayoutManager.f124626p = true;
                }
            }
            AdStackLayoutManager.m(adStackLayoutManager, this.f281624b);
        }
        return adStackLayoutManager.f124625o;
    }
}
