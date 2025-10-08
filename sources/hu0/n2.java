package hu0;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes14.dex */
public class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.n f265030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f265031e;

    public n2(w2 w2Var, dm.n nVar) {
        this.f265031e = w2Var;
        this.f265030d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        w2 w2Var = this.f265031e;
        Queue queue = w2Var.f265161d;
        dm.n nVar = this.f265030d;
        ((LinkedList) queue).add(nVar.field_mediaId);
        ((HashMap) w2Var.f265162e).put(nVar.field_mediaId, nVar);
        w2Var.q(false);
    }
}
