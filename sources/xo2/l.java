package xo2;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import l44.z;

/* loaded from: classes.dex */
public final class l implements z {

    /* renamed from: a */
    public final /* synthetic */ m f425731a;

    public l(m mVar) {
        this.f425731a = mVar;
    }

    @Override // l44.z
    public final void onResult(int i16, String str, boolean z16) {
        m mVar = this.f425731a;
        v.V(new k(z16, mVar));
        mVar.f425732d = false;
        m2.j("MicroMsg.FinderTeenModeTempAuthMgr", "jumpToAuthorization isChecking " + mVar.f425732d + " finish " + mVar.getActivity().isFinishing() + " activity:" + mVar.getActivity(), null);
    }
}
