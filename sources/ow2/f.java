package ow2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import cw2.m0;
import di5.p;
import dw2.d0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f322746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322747e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f322748f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, String str2, d0 d0Var) {
        super(2);
        this.f322746d = str;
        this.f322747e = str2;
        this.f322748f = d0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String sessionId = (String) obj;
        ew2.c cVar = (ew2.c) obj2;
        o.g(sessionId, "sessionId");
        StringBuilder sb6 = new StringBuilder("[getSessionId] ");
        String str = this.f322746d;
        sb6.append(str);
        sb6.append(" to ");
        String str2 = this.f322747e;
        sb6.append(str2);
        sb6.append(" => ");
        sb6.append(sessionId);
        sb6.append(", from server.");
        m2.j("GameLife.GameLifeSessionInfoService", sb6.toString(), null);
        if (sessionId.length() > 0) {
            ((m0) n0.c(m0.class)).Ca().G0(sessionId, str, str2, cVar);
        }
        this.f322748f.a(sessionId);
        return f0.f319900a;
    }
}
