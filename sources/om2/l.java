package om2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.e30;
import g32.k4;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public final class l extends km2.e {

    /* renamed from: h */
    public final e30 f320971h;

    /* renamed from: i */
    public final byte[] f320972i;

    /* renamed from: m */
    public final String f320973m;

    /* renamed from: n */
    public final FinderItem f320974n;

    /* renamed from: o */
    public lm2.g f320975o;

    /* renamed from: p */
    public final CountDownLatch f320976p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(e30 draftItem, byte[] bArr) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320971h = draftItem;
        this.f320972i = bArr;
        this.f320973m = "LogPost.FinderDraftPostCgiStage";
        this.f320974n = draftItem.y0();
        this.f320975o = new c(draftItem, 2);
        this.f320976p = new CountDownLatch(1);
    }

    @Override // lm2.g
    public int a() {
        return 4;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0143  */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: om2.l.j():lm2.g");
    }

    public final boolean k() {
        int iIntValue = ((Number) a20.f118939a.i0().p()).intValue();
        e30 e30Var = this.f320971h;
        if (iIntValue == 3) {
            this.f320975o = new c(e30Var, 2);
            this.f320976p.countDown();
            return false;
        }
        km2.e.i(this, "andr_Cgi_Draft_Begin", this.f320974n, 0, null, 12, null);
        new k4(e30Var.y0(), null, this.f320972i, 2, null).j().i(new k(this));
        return true;
    }
}
