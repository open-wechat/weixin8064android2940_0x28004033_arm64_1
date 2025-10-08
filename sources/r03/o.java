package r03;

import i40.f0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class o implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f341310a;

    public o(r rVar) {
        this.f341310a = rVar;
    }

    @Override // i40.f0
    public void fail() throws JSONException {
        n.f341303a.c(this.f341310a.f341287a, false, "start fail");
    }

    @Override // i40.f0
    public void success() throws JSONException {
        n.f341303a.c(this.f341310a.f341287a, true, "");
    }
}
