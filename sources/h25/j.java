package h25;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import hs.b0;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f258580d;

    /* renamed from: e */
    public final /* synthetic */ is.h f258581e;

    /* renamed from: f */
    public final /* synthetic */ String f258582f;

    /* renamed from: g */
    public final /* synthetic */ String f258583g;

    /* renamed from: h */
    public final /* synthetic */ k f258584h;

    /* renamed from: i */
    public final /* synthetic */ String f258585i;

    /* renamed from: m */
    public final /* synthetic */ e25.c f258586m;

    /* renamed from: n */
    public final /* synthetic */ q43.f f258587n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(is.h hVar, String str, String str2, k kVar, String str3, e25.c cVar, q43.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f258581e = hVar;
        this.f258582f = str;
        this.f258583g = str2;
        this.f258584h = kVar;
        this.f258585i = str3;
        this.f258586m = cVar;
        this.f258587n = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f258581e, this.f258582f, this.f258583g, this.f258584h, this.f258585i, this.f258586m, this.f258587n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f258580d;
        is.h hVar = this.f258581e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b0 b0Var = (b0) n0.c(b0.class);
            this.f258580d = 1;
            ((gs.m) b0Var).getClass();
            obj = is.f.f272253f.a().I3(hVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        is.i iVar = (is.i) obj;
        is.g gVar = iVar.f272268a;
        is.g gVar2 = is.g.f272254d;
        q43.f fVar = this.f258587n;
        e25.c cVar = this.f258586m;
        k kVar = this.f258584h;
        String str = this.f258582f;
        if (gVar == gVar2) {
            StringBuilder sb6 = new StringBuilder("download image success ");
            sb6.append(gVar);
            sb6.append(" mediaId:");
            sb6.append(str);
            sb6.append(" length: ");
            String str2 = this.f258583g;
            sb6.append(w6.l(str2));
            m2.j("MediaGallery.RecordImageStateManager", sb6.toString(), null);
            ((HashSet) ((oh5.n) kVar.f258588g).getValue()).remove(this.f258585i);
            kVar.L3(cVar, q43.j.f333073e, fVar);
            if (hVar.f272264e != null) {
                m2.j("MediaGallery.RecordImageStateManager", "image download check duplicate file. mediaId: " + str + " checkDupRsp: " + ((at1.a) ((mx.e) n0.c(mx.e.class))).Ca(str2, 19, null, null).f301238a, null);
            }
        } else {
            m2.j("MediaGallery.RecordImageStateManager", "download image failed  " + gVar + " mediaId:" + str + " ret:" + iVar.f272269b, null);
            kVar.L3(cVar, q43.j.f333074f, fVar);
        }
        return f0.f319900a;
    }
}
