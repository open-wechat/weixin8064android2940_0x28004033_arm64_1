package com.tencent.mm.console;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;

/* loaded from: classes6.dex */
class i0 implements com.tencent.mm.ipcinvoker.j {
    private i0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommandProcessor", "ClearGameA8keyCookie before, cookie : %s", com.tencent.xweb.d.g().a("." + w9.a(R.string.fxy)));
        com.tencent.xweb.d.g().b("." + w9.a(R.string.fxy), "cookie_passkey=; max-age=0");
        com.tencent.xweb.d.g().b("." + w9.a(R.string.fxy), "uin=; max-age=0; httponly");
        com.tencent.xweb.d.g().b("." + w9.a(R.string.fxy), "key=; max-age=0; httponly");
        com.tencent.xweb.d.g().b("." + w9.a(R.string.fxy), "pass_ticket=; max-age=0; httponly");
        com.tencent.xweb.d.g().flush();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommandProcessor", "ClearGameA8keyCookie end, cookie : %s", com.tencent.xweb.d.g().a("." + w9.a(R.string.fxy)));
    }
}
