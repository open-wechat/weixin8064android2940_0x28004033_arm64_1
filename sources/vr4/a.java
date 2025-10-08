package vr4;

import com.tencent.mm.repairer.group.RepairerGroupEcs;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z;
import java.util.List;
import ph5.c0;
import ur4.h;
import vs4.c;

/* loaded from: classes.dex */
public final class a extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_OldInitEcImmediately";
    }

    @Override // ur4.g
    public String c() {
        return "(\u65e7\u7535\u5546) \u5207\u6362\u524d\u540e\u53f0\u5fc5\u5b9a\u8bf7\u6c42\u540e\u53f0\u5f00\u5173";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupEcs.class;
    }

    @Override // ur4.d
    public Object h() {
        String str = z.f182616a;
        return Integer.valueOf((c.a() || v9.f182561c) ? 1 : 0);
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u6253\u5f00");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1");
    }
}
