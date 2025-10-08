package kw2;

import com.tencent.mm.sdk.platformtools.m2;
import dw2.u;
import dw2.x;
import java.util.Map;

/* loaded from: classes9.dex */
public class i implements x {

    /* renamed from: a */
    public final /* synthetic */ String f294374a;

    /* renamed from: b */
    public final /* synthetic */ k f294375b;

    public i(k kVar, String str) {
        this.f294375b = kVar;
        this.f294374a = str;
    }

    @Override // dw2.x
    public void a(Map map) {
        u uVar = (u) map.get(this.f294374a);
        if (uVar == null) {
            m2.s("GameLife.AvatarDrawableLoader", "get contact failed", null);
            return;
        }
        String str = ((hw2.m) uVar).field_avatarURL;
        fj0.d dVar = o.f294386a;
        gj0.c cVarA = o.f294386a.a(new e(str));
        h hVar = new h(this);
        cVarA.getClass();
        cVarA.f247285d = hVar;
        cVarA.a();
    }
}
