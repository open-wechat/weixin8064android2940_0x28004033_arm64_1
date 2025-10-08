package ed3;

import java.util.List;
import nt0.f8;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f8 f220523d;

    /* renamed from: e */
    public final /* synthetic */ List f220524e;

    public k(m mVar, f8 f8Var, List list) {
        this.f220523d = f8Var;
        this.f220524e = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f220523d.c(this.f220524e);
    }
}
