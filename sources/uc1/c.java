package uc1;

import androidx.lifecycle.z;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.appbrand.ui.privacy.use_record.AppBrandPrivacyUseRecordPage;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes4.dex */
public final class c implements me1.j {

    /* renamed from: a */
    public final /* synthetic */ rc1.a f372028a;

    /* renamed from: b */
    public final /* synthetic */ AppBrandPrivacyUseRecordPage f372029b;

    /* renamed from: c */
    public final /* synthetic */ h0 f372030c;

    /* renamed from: d */
    public final /* synthetic */ k f372031d;

    public c(rc1.a aVar, AppBrandPrivacyUseRecordPage appBrandPrivacyUseRecordPage, h0 h0Var, k kVar) {
        this.f372028a = aVar;
        this.f372029b = appBrandPrivacyUseRecordPage;
        this.f372030c = h0Var;
        this.f372031d = kVar;
    }

    @Override // me1.j
    public final void a(LoadMoreRecyclerView loadMoreRecyclerView, c2 c2Var) {
        if (this.f372028a.f344142e) {
            kotlinx.coroutines.l.d(z.a(this.f372029b), null, null, new b(this.f372030c, this.f372029b, this.f372028a, this.f372031d, null), 3, null);
        } else {
            m2.j("MicroMsg.AppBrandPrivacyUseRecordPage", "onLoadMore, loading is not shown", null);
        }
    }
}
