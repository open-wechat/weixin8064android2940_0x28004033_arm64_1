package b24;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.u0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u0 f11337d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(u0 u0Var) {
        super(0);
        this.f11337d = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = this.f11337d;
        Object obj = u0Var.f264845d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryInfo");
        String str = ((e24.j) obj).field_userName;
        Object obj2 = u0Var.f264845d;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryInfo");
        long j16 = ((e24.j) obj2).field_storyID;
        o oVar = o.f11344d;
        m2.j("MicroMsg.ContactSyncFetcher", "[StoryInfo] onNotifyChange: " + str + ' ' + j16, null);
        s.e.a(o.f11346f.get(str));
        o.b(o.f11344d);
        v.V(h.f11336d);
        return f0.f319900a;
    }
}
