package st2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f358947d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar) {
        super(0);
        this.f358947d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f358947d;
        m2.j(zVar.f358956m, "focus to normal last anim end", null);
        zVar.f358957n = false;
        di5.a aVar = zVar.f358954h;
        if (aVar != null) {
            aVar.invoke();
        }
        return f0.f319900a;
    }
}
