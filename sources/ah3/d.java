package ah3;

import bv4.n0;
import com.tencent.mm.plugin.qqmail.stub.ReadMailProxy;
import ug3.s;
import xg3.t;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f3552d;

    public d(ReadMailProxy readMailProxy, long j16) {
        this.f3552d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((s) ((t) n0.c(t.class))).aa().b(this.f3552d);
    }
}
