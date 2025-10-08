package ha4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.c55;

/* loaded from: classes8.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260326d;

    /* renamed from: e, reason: collision with root package name */
    public int f260327e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f260328f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f260329g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f260330h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c55 f260331i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ byte[] f260332m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u uVar, int i16, c55 c55Var, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f260329g = uVar;
        this.f260330h = i16;
        this.f260331i = c55Var;
        this.f260332m = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f260329g, this.f260330h, this.f260331i, this.f260332m, continuation);
        oVar.f260328f = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        u uVar;
        int i16;
        byte[] bArr = this.f260332m;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f260327e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            u uVar2 = this.f260329g;
            String str = uVar2.f260359e;
            c55 c55Var = this.f260331i;
            int i18 = c55Var.f396178h;
            boolean z16 = c55Var.f396174d;
            r6 r6VarR = new r6(uVar2.e()).r();
            if (r6VarR != null) {
                r6VarR.H();
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                w6.a(uVar2.e(), bArr);
                List list = uVar2.f260361g;
                LinkedList audio_ext_info = c55Var.f396177g;
                kotlin.jvm.internal.o.f(audio_ext_info, "audio_ext_info");
                ((ArrayList) list).addAll(audio_ext_info);
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.size() > 1) {
                    ph5.g0.t(arrayList, new n());
                }
                objM311constructorimpl = Result.m311constructorimpl(f0Var);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.e(uVar2.f260359e, "write tmp file error " + thM314exceptionOrNullimpl, null);
            }
            uVar2.getClass();
            int i19 = uVar2.f260365k;
            j jVar = uVar2.f260363i;
            int length = bArr.length;
            this.f260328f = uVar2;
            this.f260326d = i19;
            this.f260327e = 1;
            Object objC = jVar.c(bArr, i19, length, this);
            if (objC == aVar) {
                return aVar;
            }
            uVar = uVar2;
            obj = objC;
            i16 = i19;
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i16 = this.f260326d;
            uVar = (u) this.f260328f;
            ResultKt.throwOnFailure(obj);
        }
        uVar.f260365k = i16 + ((Number) obj).intValue();
        return f0Var;
    }
}
