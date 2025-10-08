package x00;

import android.content.Context;
import bd0.p1;
import di5.p;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes2.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public Object f419092d;

    /* renamed from: e */
    public int f419093e;

    /* renamed from: f */
    public final /* synthetic */ h f419094f;

    /* renamed from: g */
    public final /* synthetic */ Map f419095g;

    /* renamed from: h */
    public final /* synthetic */ Context f419096h;

    /* renamed from: i */
    public final /* synthetic */ boolean f419097i;

    /* renamed from: m */
    public final /* synthetic */ byte[] f419098m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Map map, Context context, boolean z16, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f419094f = hVar;
        this.f419095g = map;
        this.f419096h = context;
        this.f419097i = z16;
        this.f419098m = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f419094f, this.f419095g, this.f419096h, this.f419097i, this.f419098m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419093e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Boolean boolValueOf = Boolean.valueOf(this.f419097i);
            Map map = this.f419095g;
            map.put("usePlayingOne", boolValueOf);
            byte[] bArr = this.f419098m;
            if (bArr != null) {
                map.put("playListInfo", bArr);
            }
            h hVar2 = this.f419094f;
            this.f419092d = hVar2;
            this.f419093e = 1;
            Object objA = h.a(hVar2, "list_repo_feed", map, this);
            if (objA == aVar) {
                return aVar;
            }
            hVar = hVar2;
            obj = objA;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            hVar = (h) this.f419092d;
            ResultKt.throwOnFailure(obj);
        }
        this.f419092d = null;
        this.f419093e = 2;
        if (h.b(hVar, (p1) obj, this.f419096h, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
