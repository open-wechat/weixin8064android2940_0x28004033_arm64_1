package com.tencent.mm.plugin.finder.viewmodel.component;

import android.net.Uri;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class mz implements p35.j {

    /* renamed from: a */
    public final /* synthetic */ nz f127136a;

    public mz(nz nzVar) {
        this.f127136a = nzVar;
    }

    @Override // p35.j
    public un4.k a() {
        nz nzVar = this.f127136a;
        if ((nzVar.getActivity() instanceof FinderProfileUI) || nzVar.f127233e) {
            return nz.B3(nzVar, 1);
        }
        if (nzVar.f127234f) {
            return nz.B3(nzVar, 2);
        }
        BaseFinderFeed baseFinderFeed = nzVar.f127235g;
        if (baseFinderFeed != null) {
            if (!j42.i0.c(baseFinderFeed.getFeedObject().getFeedObject()) || baseFinderFeed.getFeedObject().getFeedObject().getPrivateFlag() == 1 || baseFinderFeed.getFeedObject().isOnlySelfSee() || baseFinderFeed.getFeedObject().isNotShare()) {
                return new un4.k();
            }
            long id6 = baseFinderFeed.getFeedObject().getId();
            if (id6 != 0) {
                Uri.Builder builderBuildUpon = Uri.parse("https://weixin.qq.com/finderFeed").buildUpon();
                kotlin.jvm.internal.o.f(builderBuildUpon, "buildUpon(...)");
                String str = String.format("0x%08X", Arrays.copyOf(new Object[]{Integer.valueOf(tq4.lf.f366626g)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(ProviderConstants.API_COLNAME_FEATURE_VERSION, str).appendQueryParameter("feedid", ah0.v.t(id6)).appendQueryParameter("nonceid", baseFinderFeed.getFeedObject().getObjectNonceId());
                b32.s1 contact = baseFinderFeed.getContact();
                builderAppendQueryParameter.appendQueryParameter("nickname", contact != null ? contact.G0() : null);
                un4.k kVar = new un4.k();
                un4.j jVar = new un4.j();
                jVar.p(builderBuildUpon.toString());
                jVar.o(12);
                kVar.p(jVar);
                return kVar;
            }
        }
        return new un4.k();
    }
}
