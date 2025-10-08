package g12;

import com.tencent.mm.sdk.platformtools.r4;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f235097d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i16) {
        super(2);
        this.f235097d = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        g.f235099b = false;
        g gVar = g.f235098a;
        gVar.a().putInt("finder_live_square_entrance_verify_refresh_interval", iIntValue);
        gVar.a().putLong("finder_live_square_entrance_verify_request_time", System.currentTimeMillis());
        r4 r4VarA = gVar.a();
        int i16 = this.f235097d;
        r4VarA.putInt("finder_live_square_entrance_dynamic_config", i16);
        if (zBooleanValue) {
            gVar.a().putInt("live_status_flag", i16);
        }
        return f0.f319900a;
    }
}
