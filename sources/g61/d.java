package g61;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements r {

    /* renamed from: d */
    public final /* synthetic */ l f236183d;

    /* renamed from: e */
    public final /* synthetic */ int f236184e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.offlinevoice.b f236185f;

    public d(com.tencent.mm.plugin.appbrand.jsapi.offlinevoice.b bVar, l lVar, int i16) {
        this.f236185f = bVar;
        this.f236183d = lVar;
        this.f236184e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            String string = bundle.getString("IPCResultInfo");
            m2.j("MicroMsg.OfflineVoice.JsApiSetCurrentPaySpeech", "onCallback() IPCResultInfo\uff1a%s", string);
            this.f236183d.a(this.f236184e, this.f236185f.o(string));
        }
    }
}
