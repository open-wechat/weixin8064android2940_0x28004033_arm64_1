package hd2;

import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f260674e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(h hVar, Continuation continuation) {
        super(2, continuation);
        this.f260674e = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f260674e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260673d;
        boolean z16 = true;
        h hVar = this.f260674e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t tVar = t.f260675a;
            this.f260673d = 1;
            obj = tVar.a(hVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            t tVar2 = t.f260675a;
            m2.j("LiveUdrResourceLoader", hVar.f260647d + " loadPagFile failed, path.isNullOrEmpty", null);
            return null;
        }
        if (!w6.k(str)) {
            t tVar3 = t.f260675a;
            m2.j("LiveUdrResourceLoader", hVar.f260647d + " loadPagFile failed, file not exists, path:" + str, null);
            return null;
        }
        RfxPagFile rfxPagFileLoad = RfxPagFile.Load(str);
        if (rfxPagFileLoad == null) {
            t tVar4 = t.f260675a;
            m2.j("LiveUdrResourceLoader", hVar.f260647d + " loadPagFile failed, file not pag, path:" + str, null);
        }
        return rfxPagFileLoad;
    }
}
