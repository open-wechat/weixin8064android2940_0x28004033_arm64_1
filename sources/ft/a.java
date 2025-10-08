package ft;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import wq4.ln2;

/* loaded from: classes7.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ln2 f233305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ln2 f233306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f233307f;

    public a(ln2 ln2Var, ln2 ln2Var2, l lVar) {
        this.f233305d = ln2Var;
        this.f233306e = ln2Var2;
        this.f233307f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ln2 ln2Var = this.f233306e;
        l lVar = this.f233307f;
        ln2 ln2Var2 = this.f233305d;
        if (ln2Var2 != null) {
            ln2Var2.set(7, ln2Var.getString(7));
            lVar.invoke(ln2Var2);
        } else {
            m2.e("MicroMsg.RecordOtherItemHelper", "onItemClick, new shareObject is null", null);
            lVar.invoke(ln2Var);
        }
    }
}
