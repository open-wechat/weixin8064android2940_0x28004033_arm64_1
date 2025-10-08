package y62;

import com.tencent.mm.autogen.events.FinderLiveShopMsgEvent;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class cu extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430402d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430403e;

    /* renamed from: f, reason: collision with root package name */
    public int f430404f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ju f430405g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopMsgEvent f430406h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu(ju juVar, FinderLiveShopMsgEvent finderLiveShopMsgEvent, Continuation continuation) {
        super(2, continuation);
        this.f430405g = juVar;
        this.f430406h = finderLiveShopMsgEvent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cu(this.f430405g, this.f430406h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((cu) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.cu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
