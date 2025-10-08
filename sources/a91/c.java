package a91;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.language.AppBrandOnLanguageChangeIPCMessage;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kc1.n;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k6 f1761d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandOnLanguageChangeIPCMessage f1762e;

    public c(k6 k6Var, AppBrandOnLanguageChangeIPCMessage appBrandOnLanguageChangeIPCMessage) {
        this.f1761d = k6Var;
        this.f1762e = appBrandOnLanguageChangeIPCMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.ChangeLanguageEventListenerIPCMessage", "run task and dispatch", null);
        n nVar = new n();
        c0 c0Var = (c0) this.f1761d.f70473p;
        o.f(c0Var, "getService(...)");
        String language = this.f1762e.f79368f;
        o.g(language, "language");
        HashMap map = new HashMap(1);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, language);
        nVar.t(map);
        nVar.u(c0Var);
        nVar.m();
    }
}
