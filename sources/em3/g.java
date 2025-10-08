package em3;

import ch0.i;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import yq4.b1;
import yq4.c1;
import yq4.e0;
import yq4.l0;

/* loaded from: classes9.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f222107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f222108e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f222109f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f222110g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f222111h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f222112i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f222113m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f222114n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f222115o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f222116p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f222117q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i16, int i17, long j16, String str, int i18, int i19, String str2, int i26, int i27, String str3, Continuation continuation) {
        super(2, continuation);
        this.f222108e = i16;
        this.f222109f = i17;
        this.f222110g = j16;
        this.f222111h = str;
        this.f222112i = i18;
        this.f222113m = i19;
        this.f222114n = str2;
        this.f222115o = i26;
        this.f222116p = i27;
        this.f222117q = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f222108e, this.f222109f, this.f222110g, this.f222111h, this.f222112i, this.f222113m, this.f222114n, this.f222115o, this.f222116p, this.f222117q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f222107d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb6 = new StringBuilder("saveExclusiveRingtone: opType=");
                int i17 = this.f222108e;
                sb6.append(i17);
                sb6.append(" ,useRingtone=");
                int i18 = this.f222109f;
                sb6.append(i18);
                sb6.append(", objectId=");
                long j16 = this.f222110g;
                sb6.append(j16);
                sb6.append(", nonceId=");
                String str = this.f222111h;
                sb6.append(str);
                sb6.append(", start=");
                int i19 = this.f222112i;
                sb6.append(i19);
                sb6.append(", end=");
                int i26 = this.f222113m;
                sb6.append(i26);
                sb6.append(", username=");
                String str2 = this.f222114n;
                sb6.append(str2);
                sb6.append(",musicUrl = ");
                int i27 = this.f222115o;
                sb6.append(i27);
                sb6.append(", extBusinessScene:");
                int i28 = this.f222116p;
                sb6.append(i28);
                m2.j("MicroMsg.RingtoneSettingHelper", sb6.toString(), null);
                b1 b1Var = new b1();
                b1Var.f438699g = i17;
                b1Var.f438696d = i18;
                l0 l0Var = new l0();
                l0Var.f438772f = i26;
                l0Var.f438771e = i19;
                if (i27 == 0) {
                    l0Var.f438770d = 2;
                } else {
                    l0Var.f438770d = 1;
                }
                yq4.f fVar = new yq4.f();
                fVar.f438719e = str;
                fVar.f438718d = j16;
                l0Var.f438774h = fVar;
                e0 e0Var = new e0();
                e0Var.f438716d = i27;
                l0Var.f438773g = e0Var;
                b1Var.f438697e = l0Var;
                b1Var.f438698f = str2;
                b1Var.f438701i = i28;
                b1Var.f438702m = this.f222117q;
                bm3.l lVar = new bm3.l(b1Var);
                this.f222107d = 1;
                objA = ch0.h.a(lVar, 0L, null, this, 3, null);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = obj;
            }
            return new i(true, (c1) objA);
        } catch (Exception unused) {
            m2.e("MicroMsg.RingtoneSettingHelper", "error happened in save ringtone ", null);
            return new i(false, null, 2, null);
        }
    }
}
