package hu0;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes14.dex */
public class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.n f265053d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f265054e;

    public p2(w2 w2Var, dm.n nVar) {
        this.f265054e = w2Var;
        this.f265053d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        w2 w2Var = this.f265054e;
        q3 q3Var = w2Var.f265167m;
        dm.n nVar = this.f265053d;
        q3Var.removeCallbacksAndMessages(nVar.field_mediaId);
        ((LinkedList) w2Var.f265161d).add(nVar.field_mediaId);
        ((HashMap) w2Var.f265162e).put(nVar.field_mediaId, nVar);
        w2Var.q(false);
    }
}
