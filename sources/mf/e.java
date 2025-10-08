package mf;

import com.tencent.mm.plugin.appbrand.widget.input.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.o3;

/* loaded from: classes12.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304648d;

    /* renamed from: e */
    public final /* synthetic */ f f304649e;

    public e(kotlin.jvm.internal.h0 h0Var, f fVar) {
        this.f304648d = h0Var;
        this.f304649e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num = (Integer) this.f304648d.f292782d;
        if (num != null) {
            int iIntValue = num.intValue();
            m2.j("MicroMsg.DelegateEditText", "updateStyle, maxLength: " + iIntValue, null);
            u1 u1VarG = u1.g(this.f304649e);
            u1VarG.f1004f = 0;
            u1VarG.f1003e = iIntValue;
            u1VarG.f999a = false;
            u1VarG.f1005g = o3.MODE_CHINESE_AS_1;
            u1VarG.d(null);
        }
    }
}
