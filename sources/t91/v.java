package t91;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f362707e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar, String str) {
        super(0);
        this.f362706d = zVar;
        this.f362707e = str;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f362706d;
        String str = zVar.f362730e;
        StringBuilder sb6 = new StringBuilder("onRemoveFrameSet name:");
        String frameSetName = this.f362707e;
        sb6.append(frameSetName);
        m2.j(str, sb6.toString(), null);
        x0 x0VarA = zVar.a();
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        nk0.x xVar = (nk0.x) x0VarA.C.remove(frameSetName);
        if (xVar != null) {
            xVar.i();
        }
        return oh5.f0.f319900a;
    }
}
