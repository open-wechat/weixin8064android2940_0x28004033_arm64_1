package sh1;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f356190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f356191e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(long j16, Map map) {
        super(1);
        this.f356190d = j16;
        this.f356191e = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String message;
        RoamBackupRecoverReport28098Struct it = (RoamBackupRecoverReport28098Struct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.f57149k = this.f356190d;
        Map dict = this.f356191e;
        kotlin.jvm.internal.o.g(dict, "dict");
        try {
            String string = new JSONObject(dict).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            message = wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RoamReport28098", e16, "json error", new Object[0]);
            message = e16.getMessage();
        }
        it.p(message);
        return oh5.f0.f319900a;
    }
}
