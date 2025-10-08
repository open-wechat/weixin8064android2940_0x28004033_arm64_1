package az1;

import android.database.Cursor;
import com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.platformtools.f8;
import rg0.j1;
import ym5.l;

/* loaded from: classes4.dex */
public class b extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f10454h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderOpenApi f10455i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ExtControlProviderOpenApi extControlProviderOpenApi, long j16, Cursor cursor, boolean z16, String[] strArr) {
        super(j16, cursor, z16);
        this.f10455i = extControlProviderOpenApi;
        this.f10454h = strArr;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        ExtControlProviderOpenApi extControlProviderOpenApi = this.f10455i;
        String strD = k1.d(extControlProviderOpenApi.f94331s, extControlProviderOpenApi.d());
        if (l.e(strD)) {
            strD = "";
        }
        j1.n().f345592b.g(new zy1.a(extControlProviderOpenApi.f94337g, extControlProviderOpenApi.d(), strD, new a(this, strD)));
        return null;
    }
}
