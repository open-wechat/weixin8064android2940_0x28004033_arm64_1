package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;
import ls0.wb;

/* loaded from: classes6.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f321900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wb f321901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f321902f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f321903g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321904h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f321905i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(wb wbVar, di5.l lVar, kotlin.jvm.internal.g0 g0Var, MaasSdkUIC maasSdkUIC, String str, Continuation continuation) {
        super(2, continuation);
        this.f321901e = wbVar;
        this.f321902f = lVar;
        this.f321903g = g0Var;
        this.f321904h = maasSdkUIC;
        this.f321905i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f321901e, this.f321902f, this.f321903g, this.f321904h, this.f321905i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
