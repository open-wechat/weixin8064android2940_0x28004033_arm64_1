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
public final class e extends l implements p {

    /* renamed from: d */
    public Object f419099d;

    /* renamed from: e */
    public int f419100e;

    /* renamed from: f */
    public final /* synthetic */ h f419101f;

    /* renamed from: g */
    public final /* synthetic */ Map f419102g;

    /* renamed from: h */
    public final /* synthetic */ Context f419103h;

    /* renamed from: i */
    public final /* synthetic */ byte[] f419104i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, Map map, Context context, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f419101f = hVar;
        this.f419102g = map;
        this.f419103h = context;
        this.f419104i = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f419101f, this.f419102g, this.f419103h, this.f419104i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419100e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Map map = this.f419102g;
            byte[] bArr = this.f419104i;
            if (bArr != null) {
                map.put("insertedBufferFromAudioMixFeedItem", bArr);
            }
            hVar = this.f419101f;
            this.f419099d = hVar;
            this.f419100e = 1;
            obj = h.a(hVar, "main_feed", map, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            hVar = (h) this.f419099d;
            ResultKt.throwOnFailure(obj);
        }
        this.f419099d = null;
        this.f419100e = 2;
        if (h.b(hVar, (p1) obj, this.f419103h, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
