package lu2;

import com.tencent.mm.autogen.events.CancelTickleMsgEvent;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.u7;

/* loaded from: classes9.dex */
public final class c1 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f300623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f300624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f300625f;

    public c1(String str, String str2, long j16) {
        this.f300623d = str;
        this.f300624e = str2;
        this.f300625f = j16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            u7.g(a3.f181960a, str);
            return 0;
        }
        e1.f300639b.remove(new oh5.l(this.f300623d, this.f300624e));
        CancelTickleMsgEvent cancelTickleMsgEvent = new CancelTickleMsgEvent();
        cancelTickleMsgEvent.f51375g.f214139a = this.f300625f;
        cancelTickleMsgEvent.e();
        return 0;
    }
}
