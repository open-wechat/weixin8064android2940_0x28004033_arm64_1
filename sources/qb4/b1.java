package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f335248d;

    /* renamed from: e */
    public Object f335249e;

    /* renamed from: f */
    public int f335250f;

    /* renamed from: g */
    public final /* synthetic */ MultiVideoPluginLayout f335251g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(MultiVideoPluginLayout multiVideoPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f335251g = multiVideoPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f335251g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:287:0x02fa  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 826
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb4.b1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
