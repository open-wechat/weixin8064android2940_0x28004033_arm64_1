package y62;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class pq implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f431493d;

    public pq(ViewGroup viewGroup) {
        this.f431493d = viewGroup;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        String str = er.V;
        g4Var.f(0, this.f431493d.getContext().getString(R.string.dcf));
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
    }
}
