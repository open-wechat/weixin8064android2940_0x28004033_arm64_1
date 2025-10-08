package bc3;

import com.tencent.wechat.aff.newlife.AffNewLifeSyncManager;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f14162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f14164f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f14165g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f14166h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(boolean z16, int i16, int i17, int i18, String str, Continuation continuation) {
        super(2, continuation);
        this.f14162d = z16;
        this.f14163e = i16;
        this.f14164f = i17;
        this.f14165g = i18;
        this.f14166h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f14162d, this.f14163e, this.f14164f, this.f14165g, this.f14166h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f14162d;
        int i16 = this.f14165g;
        int i17 = this.f14164f;
        int i18 = this.f14163e;
        if (z16) {
            AffNewLifeSyncManager.getInstance().doSyncWithConfig(i18, i17, i16);
        } else {
            AffNewLifeSyncManager affNewLifeSyncManager = AffNewLifeSyncManager.getInstance();
            String str = this.f14166h;
            if (str == null) {
                str = "";
            }
            affNewLifeSyncManager.doSync(i18, i17, str, i16);
        }
        return f0.f319900a;
    }
}
