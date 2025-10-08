package hf3;

import kotlin.jvm.internal.o;
import we3.n;
import wk5.n0;

/* loaded from: classes7.dex */
public abstract class i extends a {

    /* renamed from: e */
    public final jf3.a f261272e;

    /* renamed from: f */
    public final long f261273f;

    /* renamed from: g */
    public long f261274g;

    public i(jf3.a msgDbItem) {
        o.g(msgDbItem, "msgDbItem");
        this.f261272e = msgDbItem;
        String strJ0 = msgDbItem.J0();
        o.f(strJ0, "getMsgItemId(...)");
        this.f261273f = Long.parseLong((String) n0.b0(strJ0, new String[]{"_"}, false, 0, 6, null).get(0));
    }

    public static /* synthetic */ void e(i iVar, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preDownloadEnd");
        }
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        iVar.d(i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hf3.i.d(int, int):void");
    }

    public final void f() {
        n nVar = (n) bv4.n0.c(n.class);
        nVar.requireAccountInitialized();
        jf3.b bVar = nVar.A;
        String strJ0 = this.f261272e.J0();
        o.f(strJ0, "getMsgItemId(...)");
        bVar.O3(strJ0, this.f261274g);
    }
}
