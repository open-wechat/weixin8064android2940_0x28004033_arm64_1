package ec1;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b implements v9 {

    /* renamed from: d */
    public final /* synthetic */ String f220398d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f220399e;

    public b(String str, MMActivity mMActivity) {
        this.f220398d = str;
        this.f220399e = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        String uuid = this.f220398d;
        o.g(uuid, "uuid");
        new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.c(uuid, 5, "{\"errMsg\":\"standaloneFunctionalDirectApi:ok\"}").j();
        m2.j("MicroMsg.StandaloneFunctionalDirectApiHandler", "openFeedback: uuid(" + uuid + ") feedback finished", null);
        this.f220399e.finish();
    }
}
