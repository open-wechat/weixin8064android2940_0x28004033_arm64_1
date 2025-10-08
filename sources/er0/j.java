package er0;

import bv4.n0;
import com.tencent.mm.modelgeo.Addr;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;

/* loaded from: classes.dex */
public final class j implements o20.e {

    /* renamed from: a */
    public final /* synthetic */ Object f223266a;

    /* renamed from: b */
    public final /* synthetic */ c0 f223267b;

    /* renamed from: c */
    public final /* synthetic */ q f223268c;

    public j(Object obj, c0 c0Var, q qVar) {
        this.f223266a = obj;
        this.f223267b = c0Var;
        this.f223268c = qVar;
    }

    @Override // o20.e
    public void onLocationAddr(Addr addr) {
        Object obj = this.f223266a;
        c0 c0Var = this.f223267b;
        q qVar = this.f223268c;
        synchronized (obj) {
            if (c0Var.f292771d) {
                return;
            }
            c0Var.f292771d = true;
            ((ru0.g) ((n20.e) ((o20.g) n0.c(o20.g.class))).aa()).c(this);
            Result.Companion companion = Result.INSTANCE;
            Object objCreateFailure = addr;
            if (addr == null) {
                objCreateFailure = ResultKt.createFailure(new IllegalStateException("No Address"));
            }
            ((r) qVar).resumeWith(Result.m311constructorimpl(Result.m310boximpl(Result.m311constructorimpl(objCreateFailure))));
        }
    }
}
