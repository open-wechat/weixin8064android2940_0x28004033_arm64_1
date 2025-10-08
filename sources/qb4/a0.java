package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f335238d;

    /* renamed from: e */
    public Object f335239e;

    /* renamed from: f */
    public int f335240f;

    /* renamed from: g */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335241g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f335241g = multiVideoFullScreenPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f335241g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:429:0x03a6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb4.a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
