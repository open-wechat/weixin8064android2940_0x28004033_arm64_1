package pu2;

import java.util.Map;
import kotlin.Result;

/* loaded from: classes9.dex */
public final class c implements du2.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f330730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f330731b;

    public c(String str, kotlinx.coroutines.q qVar) {
        this.f330730a = str;
        this.f330731b = qVar;
    }

    @Override // du2.f
    public final void a(Map map) {
        du2.h hVar = (du2.h) map.get(this.f330730a);
        kotlinx.coroutines.q qVar = this.f330731b;
        if (hVar == null) {
            qVar.resumeWith(Result.m311constructorimpl(null));
            return;
        }
        hu2.e eVar = (hu2.e) hVar;
        String str = eVar.field_userName;
        kotlin.jvm.internal.o.f(str, "getUserName(...)");
        String str2 = eVar.field_nickName;
        kotlin.jvm.internal.o.f(str2, "getNickName(...)");
        String str3 = eVar.field_avatarURL;
        kotlin.jvm.internal.o.f(str3, "getAvatarUrl(...)");
        qVar.resumeWith(Result.m311constructorimpl(new fu2.e(str, str2, str3)));
    }
}
