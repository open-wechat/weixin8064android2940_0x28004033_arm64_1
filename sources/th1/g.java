package th1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class g implements yg1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f364461a;

    public g(v vVar) {
        this.f364461a = vVar;
    }

    @Override // yg1.p
    public final void a(yg1.o it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.s(d05.o.TAG, "Permission reauthorize result = " + it + '.', null);
        v vVar = this.f364461a;
        ft4.f fVarJ3 = vVar.J3();
        kotlin.jvm.internal.o.d(fVarJ3);
        int iOrdinal = it.ordinal();
        if (iOrdinal == 0) {
            vVar.M3();
            return;
        }
        if (iOrdinal == 1) {
            fVarJ3.v(new d2(vVar.getString(R.string.mym), null, null, null, 14, null));
            return;
        }
        if (iOrdinal == 2) {
            fVarJ3.v(new d2(vVar.getString(R.string.myl), null, null, null, 14, null));
        } else if (iOrdinal == 3) {
            fVarJ3.v(new d2(vVar.getString(R.string.mzv), null, null, null, 14, null));
        } else {
            if (iOrdinal != 4) {
                return;
            }
            vVar.getActivity().finish();
        }
    }
}
