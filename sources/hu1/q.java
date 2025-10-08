package hu1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class q implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f265225a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f265226b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f265227c;

    public q(s sVar, p pVar, Context context) {
        this.f265225a = sVar;
        this.f265226b = pVar;
        this.f265227c = context;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.MMEmoticonLiteAppOpenApi", "OpenLiteApp fail", null);
        p pVar = this.f265226b;
        if (pVar.j()) {
            pVar.k(this.f265227c, this.f265225a);
        }
    }

    @Override // i40.f0
    public boolean listenOnCreate() {
        return true;
    }

    @Override // i40.f0
    public void onCreate(long j16) {
        s sVar = this.f265225a;
        Object objC = sVar.b().c(sVar);
        if (objC == null) {
            return;
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Md(j16, sVar.b().d(), objC);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.MMEmoticonLiteAppOpenApi", "OpenLiteApp success", null);
    }
}
