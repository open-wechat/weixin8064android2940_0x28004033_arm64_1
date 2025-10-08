package dk1;

import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import vw4.m;
import vw4.n;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f212082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BrandServiceSortView f212083e;

    public g(BrandServiceSortView brandServiceSortView, int i16) {
        this.f212083e = brandServiceSortView;
        this.f212082d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.BrandServiceSortView", "showRemoveBizAlertDialog run", null);
        BrandServiceSortView brandServiceSortView = this.f212083e;
        List<n> datas = brandServiceSortView.getDatas();
        int i16 = this.f212082d;
        if (i16 < 0 || datas == null || i16 >= datas.size()) {
            m2.j("MicroMsg.BrandServiceSortView", "showRemoveBizAlertDialog run refresh all", null);
            brandServiceSortView.i();
        } else {
            datas.remove(i16);
            m adapter = brandServiceSortView.getAdapter();
            adapter.c(adapter.f387044d);
        }
    }
}
