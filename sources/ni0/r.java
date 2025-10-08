package ni0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f311571d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(di5.l lVar) {
        super(1);
        this.f311571d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.LiveCoreVisitor", "switchToCdnMode success:" + zBooleanValue, null);
        di5.l lVar = this.f311571d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        return f0.f319900a;
    }
}
