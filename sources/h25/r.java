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
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f258593d;

    /* renamed from: e */
    public final /* synthetic */ is.h f258594e;

    /* renamed from: f */
    public final /* synthetic */ String f258595f;

    /* renamed from: g */
    public final /* synthetic */ String f258596g;

    /* renamed from: h */
    public final /* synthetic */ t f258597h;

    /* renamed from: i */
    public final /* synthetic */ String f258598i;

    /* renamed from: m */
    public final /* synthetic */ e25.c f258599m;

    /* renamed from: n */
    public final /* synthetic */ d53.c f258600n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(is.h hVar, String str, String str2, t tVar, String str3, e25.c cVar, d53.c cVar2, Continuation continuation) {
        super(2, continuation);
        this.f258594e = hVar;
        this.f258595f = str;
        this.f258596g = str2;
        this.f258597h = tVar;
        this.f258598i = str3;
        this.f258599m = cVar;
        this.f258600n = cVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f258594e, this.f258595f, this.f258596g, this.f258597h, this.f258598i, this.f258599m, this.f258600n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f258593d;
        is.h hVar = this.f258594e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b0 b0Var = (b0) n0.c(b0.class);
            this.f258593d = 1;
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
        String str = this.f258595f;
        if (gVar == gVar2) {
            StringBuilder sb6 = new StringBuilder("download video success, result: ");
            sb6.append(gVar);
            sb6.append(" mediaId: ");
            sb6.append(str);
            sb6.append(" length: ");
            String str2 = this.f258596g;
            sb6.append(w6.l(str2));
            sb6.append(" path: ");
            sb6.append(str2);
            m2.j("MediaGallery.RecordVideoStateManager", sb6.toString(), null);
            if (hVar.f272264e != null) {
                m2.j("MediaGallery.RecordVideoStateManager", "video download check duplicate file. mediaId: " + str + " checkDupRsp: " + ((at1.a) ((mx.e) n0.c(mx.e.class))).Ca(str2, 19, null, null).f301238a, null);
            }
            ((HashSet) ((oh5.n) this.f258597h.f258605g).getValue()).remove(this.f258598i);
            g53.b.M3(this.f258597h, this.f258599m, d53.d.f208204e, this.f258600n, null, 4, null);
        } else {
            m2.e("MediaGallery.RecordVideoStateManager", "download video failed, result: " + gVar + " mediaId:  " + str + " ret:" + iVar.f272269b, null);
            g53.b.M3(this.f258597h, this.f258599m, d53.d.f208205f, this.f258600n, null, 4, null);
        }
        return f0.f319900a;
    }
}
