package hu0;

import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f265057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dm.l f265058e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w1 f265059f;

    public q1(w1 w1Var, int i16, dm.l lVar) {
        this.f265059f = w1Var;
        this.f265057d = i16;
        this.f265058e = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var = this.f265059f;
        dm.l lVar = this.f265058e;
        int i16 = this.f265057d;
        if (i16 != -1) {
            ((HashMap) w1Var.f265159t).put(lVar.field_mediaId, Integer.valueOf(i16));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "CdnTransportService cdn thread run %s", lVar.field_mediaId);
        ((LinkedList) w1Var.f265156q).add(lVar.field_mediaId);
        ((HashMap) w1Var.f265157r).put(lVar.field_mediaId, lVar);
        w1Var.j(false);
    }

    public String toString() {
        return super.toString() + "|addRecvTask";
    }
}
