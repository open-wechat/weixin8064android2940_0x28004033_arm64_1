package d12;

import com.tencent.mm.plugin.base.stub.k;
import com.tencent.mm.plugin.favorite.ui.FavOpenApiEntry;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class b implements d4 {

    /* renamed from: d */
    public final /* synthetic */ FavOpenApiEntry f207451d;

    public b(FavOpenApiEntry favOpenApiEntry) {
        this.f207451d = favOpenApiEntry;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        FavOpenApiEntry favOpenApiEntry = this.f207451d;
        if (favOpenApiEntry.getWindow() != null && favOpenApiEntry.getWindow().getDecorView() != null && favOpenApiEntry.getWindow().getDecorView().getWindowToken() != null) {
            new k(favOpenApiEntry, favOpenApiEntry.f95976g, favOpenApiEntry.f95978i.openId, new a(this)).a();
            return false;
        }
        int i16 = favOpenApiEntry.f95980n;
        if (i16 >= 10) {
            return false;
        }
        favOpenApiEntry.f95980n = i16 + 1;
        return true;
    }
}
