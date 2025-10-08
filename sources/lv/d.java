package lv;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.mm.biz.c0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public final class d extends b0 {
    @Override // l23.c0
    public String f() {
        return "manualResort";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        m2.j("MBJsApiManulResort", "invoke", null);
        c0.f203086b.A(new c(this));
    }
}
