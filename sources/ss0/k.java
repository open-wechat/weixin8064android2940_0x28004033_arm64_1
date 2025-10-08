package ss0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f358573d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q2 q2Var) {
        super(1);
        this.f358573d = q2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m mVar = m.f358584a;
        m2.j("MicroMsg.TemplateBackgroundWorkManager", "dealBackgroundWork: invokeOnCancellation", null);
        o2.a(this.f358573d, null, 1, null);
        return f0.f319900a;
    }
}
