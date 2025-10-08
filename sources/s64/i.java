package s64;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import oh5.f0;

/* loaded from: classes14.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f352293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f352295f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar, String str, String str2) {
        super(0);
        this.f352293d = rVar;
        this.f352294e = str;
        this.f352295f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        dm.m mVar;
        r rVar = this.f352293d;
        HashMap map = rVar.f352323a;
        String str = this.f352294e;
        dm.n nVar = (dm.n) map.get(str);
        if (nVar != null && (mVar = nVar.T1) != null) {
            r.a(rVar);
            StringBuilder sb6 = new StringBuilder("callback by CdnTaskController onM3U8Ready mediaId:");
            sb6.append(str);
            sb6.append(" m3u8:");
            String str2 = this.f352295f;
            sb6.append(str2);
            m2.j("MicroMsg.TP.CdnTaskController", sb6.toString(), null);
            mVar.onM3U8Ready(str, str2);
        }
        return f0.f319900a;
    }
}
