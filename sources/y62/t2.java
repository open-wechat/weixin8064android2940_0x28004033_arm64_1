package y62;

import com.tencent.mm.udr.api.WxUdrResource;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431751d;

    /* renamed from: e */
    public final /* synthetic */ y2 f431752e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(y2 y2Var, Continuation continuation) {
        super(2, continuation);
        this.f431752e = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(this.f431752e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431751d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hd2.t tVar = hd2.t.f260675a;
            hd2.h hVar = hd2.h.f260633m;
            this.f431751d = 1;
            obj = tVar.b(hVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        WxUdrResource wxUdrResource = (WxUdrResource) obj;
        if (wxUdrResource != null) {
            String str = wxUdrResource.postPath;
            if (str == null) {
                str = "";
            }
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
            StringBuilder sb6 = new StringBuilder("load file, dir size: ");
            String[] strArrB = r6Var.B();
            sb6.append(strArrB != null ? new Integer(strArrB.length) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRenderController", sb6.toString(), null);
            if (r6Var.w()) {
                String[] strArrB2 = r6Var.B();
                if (strArrB2 != null && strArrB2.length == 0) {
                    String path = wxUdrResource.getPath();
                    String str2 = wxUdrResource.postPath;
                    if (str2 == null) {
                        str2 = "";
                    }
                    id2.e.a(path, str2);
                    StringBuilder sb7 = new StringBuilder("unZip file size: ");
                    String[] strArrB3 = r6Var.B();
                    sb7.append(strArrB3 != null ? new Integer(strArrB3.length) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRenderController", sb7.toString(), null);
                }
            }
            String str3 = wxUdrResource.postPath;
            this.f431752e.f432207n = str3 != null ? str3 : "";
        }
        return oh5.f0.f319900a;
    }
}
