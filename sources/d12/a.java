package d12;

import android.content.res.Resources;
import com.tencent.mm.plugin.base.stub.j;
import com.tencent.mm.plugin.favorite.ui.FavOpenApiEntry;
import com.tencent.mm.pluginsdk.model.app.d5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f207450a;

    public a(b bVar) {
        this.f207450a = bVar;
    }

    @Override // com.tencent.mm.plugin.base.stub.j
    public void a(boolean z16) throws Resources.NotFoundException {
        b bVar = this.f207450a;
        boolean zIsFinishing = bVar.f207451d.isFinishing();
        m2.j("MicroMsg.FavOpenApiEntry", "onCheckEnd, isPass = " + z16 + ", isFinishing = " + zIsFinishing, null);
        if (z16 && !zIsFinishing) {
            FavOpenApiEntry favOpenApiEntry = bVar.f207451d;
            FavOpenApiEntry.K6(favOpenApiEntry, favOpenApiEntry.f95978i.message);
        } else {
            d5.c(bVar.f207451d, d5.a(bVar.f207451d.getIntent().getExtras(), -3), true, false);
            bVar.f207451d.finish();
        }
    }
}
