package g72;

import com.tencent.mm.R;
import od2.f9;
import org.json.JSONException;
import tw4.g4;
import tw4.o4;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class q implements o4 {

    /* renamed from: d */
    public final /* synthetic */ w f236567d;

    /* renamed from: e */
    public final /* synthetic */ sq1 f236568e;

    public q(w wVar, sq1 sq1Var) {
        this.f236567d = wVar;
        this.f236568e = sq1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) throws JSONException {
        w wVar = this.f236567d;
        g4Var.d(1, wVar.f111497e.getColor(R.color.Red_100), wVar.f111497e.getString(R.string.mo5));
        w.Q(wVar, 1, f9.f318162n, 2, this.f236568e.f410100o.f412736d);
    }
}
