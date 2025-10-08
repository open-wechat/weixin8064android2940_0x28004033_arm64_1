package ki3;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f290102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f290103e;

    public j1(o1 o1Var, TextView textView) {
        this.f290102d = o1Var;
        this.f290103e = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        fn0.b bVar = this.f290102d.f290161i;
        h0Var.f292782d = s63.d.i(bVar != null ? bVar.f231923a : null);
        h0Var.f292782d = ((String) h0Var.f292782d) + "\n\u9488\u5bf9\u62cd\u6444\u89c6\u9891\uff1a\n";
        h0Var.f292782d = ((String) h0Var.f292782d) + "\u662f\u5426\u4f7f\u7528CPU\u9884\u89c8\u88c1\u526a\u65b9\u5f0f\uff1a" + kk3.f.f290925a + '\n';
        h0Var.f292782d = ((String) h0Var.f292782d) + "\u662f\u5426\u4f7f\u7528\u4e24\u8def\u6d41\u5f55\u5236\uff1a" + kk3.f.f290926b + '\n';
        String str = ((String) h0Var.f292782d) + "\u9884\u89c8\u9875\u89c6\u9891\u4e2a\u6570\uff1a" + kk3.f.f290927c + '\n';
        h0Var.f292782d = str;
        if (x8.K0(str)) {
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.a3.q() || rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, 0) == 1) {
            com.tencent.mm.sdk.platformtools.x3.h(new i1(h0Var, this.f290103e));
        }
    }
}
