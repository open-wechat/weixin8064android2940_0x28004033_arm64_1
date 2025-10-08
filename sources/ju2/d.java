package ju2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes9.dex */
public class d implements du2.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f284303a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f284304b;

    public d(g gVar, String str) {
        this.f284304b = gVar;
        this.f284303a = str;
    }

    @Override // du2.f
    public void a(Map map) {
        du2.h hVar = (du2.h) map.get(this.f284303a);
        if (hVar == null) {
            m2.s("GameChatRoom.ChatRoomAvatarInterceptor", "get contact failed", null);
            return;
        }
        gj0.c cVarA = h.f284310a.a(new a(((hu2.e) hVar).field_avatarURL));
        g gVar = this.f284304b;
        gVar.getClass();
        e eVar = new e(gVar);
        cVarA.getClass();
        cVarA.f247285d = eVar;
        cVarA.a();
    }
}
