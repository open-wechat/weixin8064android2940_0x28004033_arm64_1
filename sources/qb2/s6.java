package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f334902d;

    /* renamed from: e */
    public final /* synthetic */ String f334903e;

    /* renamed from: f */
    public final /* synthetic */ String f334904f;

    /* renamed from: g */
    public final /* synthetic */ String f334905g;

    /* renamed from: h */
    public final /* synthetic */ String f334906h;

    /* renamed from: i */
    public final /* synthetic */ z52.h f334907i;

    /* renamed from: m */
    public final /* synthetic */ String f334908m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(String str, String str2, String str3, String str4, z52.h hVar, String str5, Continuation continuation) {
        super(2, continuation);
        this.f334903e = str;
        this.f334904f = str2;
        this.f334905g = str3;
        this.f334906h = str4;
        this.f334907i = hVar;
        this.f334908m = str5;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s6(this.f334903e, this.f334904f, this.f334905g, this.f334906h, this.f334907i, this.f334908m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f334902d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f334903e;
            String str2 = this.f334904f;
            String str3 = this.f334905g;
            String str4 = this.f334906h;
            String str5 = "checkAndDownloadMultiAnimation id:" + this.f334903e + " name:" + this.f334907i.field_name + " animationId:" + this.f334908m + " land ";
            this.f334902d = 1;
            obj = u6.a(str, str2, str3, str4, str5, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
