package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f334860d;

    /* renamed from: e */
    public final /* synthetic */ String f334861e;

    /* renamed from: f */
    public final /* synthetic */ String f334862f;

    /* renamed from: g */
    public final /* synthetic */ String f334863g;

    /* renamed from: h */
    public final /* synthetic */ String f334864h;

    /* renamed from: i */
    public final /* synthetic */ z52.h f334865i;

    /* renamed from: m */
    public final /* synthetic */ String f334866m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(String str, String str2, String str3, String str4, z52.h hVar, String str5, Continuation continuation) {
        super(2, continuation);
        this.f334861e = str;
        this.f334862f = str2;
        this.f334863g = str3;
        this.f334864h = str4;
        this.f334865i = hVar;
        this.f334866m = str5;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r6(this.f334861e, this.f334862f, this.f334863g, this.f334864h, this.f334865i, this.f334866m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f334860d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f334861e;
            String str2 = this.f334862f;
            String str3 = this.f334863g;
            String str4 = this.f334864h;
            String str5 = "checkAndDownloadMultiAnimation id:" + this.f334861e + " name:" + this.f334865i.field_name + " animationId:" + this.f334866m;
            this.f334860d = 1;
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
