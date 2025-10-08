package hu0;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes7.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.l f265068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f265069e;

    public r1(w1 w1Var, dm.l lVar) {
        this.f265069e = w1Var;
        this.f265068d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var = this.f265069e;
        Queue queue = w1Var.f265156q;
        dm.l lVar = this.f265068d;
        ((LinkedList) queue).add(lVar.field_mediaId);
        ((HashMap) w1Var.f265157r).put(lVar.field_mediaId, lVar);
        w1Var.j(false);
    }

    public String toString() {
        return super.toString() + "|addSendTask";
    }
}
