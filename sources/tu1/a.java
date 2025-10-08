package tu1;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.appbrand.jsapi.media.a4;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hf0;
import wq4.if0;

/* loaded from: classes4.dex */
public final class a extends i {
    public a(String str) {
        l lVar = new l();
        hf0 hf0Var = new hf0();
        hf0Var.f400758d = str;
        lVar.f66574a = hf0Var;
        lVar.f66575b = new if0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmemojitextantispam";
        lVar.f66577d = a4.CTRL_INDEX;
        k(lVar.a());
        m2.j("MicroMsg.CgiTextAntiSpam", "Check text anti spam " + str, null);
    }
}
