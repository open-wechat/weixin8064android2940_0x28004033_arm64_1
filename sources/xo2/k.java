package xo2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f425729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f425730e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(boolean z16, m mVar) {
        super(0);
        this.f425729d = z16;
        this.f425730e = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (!this.f425729d) {
            m mVar = this.f425730e;
            mVar.getActivity().finish();
            mVar.getActivity().overridePendingTransition(0, R.anim.f34736ed);
            m2.j("MicroMsg.FinderTeenModeTempAuthMgr", "jumpToAuthorization finish " + mVar.getActivity().isFinishing() + " activity:" + mVar.getActivity(), null);
            mVar.f425733e = true;
        }
        return f0.f319900a;
    }
}
