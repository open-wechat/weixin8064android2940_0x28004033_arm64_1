package m53;

import com.tencent.mm.plugin.finder.extension.reddot.k9;
import oh5.f0;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v f302725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(0);
        this.f302725d = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        k9.Z.observeForever(new t(this.f302725d));
        return f0.f319900a;
    }
}
