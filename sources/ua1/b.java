package ua1;

import com.tencent.mm.plugin.appbrand.t8;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ta1.f;
import vh5.l;

/* loaded from: classes8.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public int f371635d;

    /* renamed from: e */
    public final /* synthetic */ boolean f371636e;

    /* renamed from: f */
    public final /* synthetic */ boolean f371637f;

    /* renamed from: g */
    public final /* synthetic */ String f371638g;

    /* renamed from: h */
    public final /* synthetic */ f f371639h;

    /* renamed from: i */
    public final /* synthetic */ t8 f371640i;

    /* renamed from: m */
    public final /* synthetic */ int f371641m;

    /* renamed from: n */
    public final /* synthetic */ c f371642n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z16, boolean z17, String str, f fVar, t8 t8Var, int i16, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f371636e = z16;
        this.f371637f = z17;
        this.f371638g = str;
        this.f371639h = fVar;
        this.f371640i = t8Var;
        this.f371641m = i16;
        this.f371642n = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f371636e, this.f371637f, this.f371638g, this.f371639h, this.f371640i, this.f371641m, this.f371642n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x027d  */
    /* JADX WARN: Type inference failed for: r4v10, types: [com.tencent.mm.ipcinvoker.wx_extension.c, v41.a] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws org.json.JSONException, v41.c {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ua1.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
