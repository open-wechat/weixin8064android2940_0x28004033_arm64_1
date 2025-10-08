package rr2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import vd4.p1;

/* loaded from: classes12.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f348738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f348739e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, p1 p1Var) {
        super(0);
        this.f348738d = mVar;
        this.f348739e = p1Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.FlutterVoipMgr", "gl init done", null);
        boolean z16 = this.f348739e.f381096j;
        m mVar = this.f348738d;
        mVar.f348753w1 = z16;
        mVar.E0();
        return f0.f319900a;
    }
}
