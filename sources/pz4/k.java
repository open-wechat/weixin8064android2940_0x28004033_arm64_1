package pz4;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f331985d;

    /* renamed from: e */
    public Object f331986e;

    /* renamed from: f */
    public Object f331987f;

    /* renamed from: g */
    public long f331988g;

    /* renamed from: h */
    public int f331989h;

    /* renamed from: i */
    public final /* synthetic */ dn4.m f331990i;

    /* renamed from: m */
    public final /* synthetic */ long f331991m;

    /* renamed from: n */
    public final /* synthetic */ View f331992n;

    /* renamed from: o */
    public final /* synthetic */ long f331993o;

    /* renamed from: p */
    public final /* synthetic */ String f331994p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(dn4.m mVar, long j16, View view, long j17, String str, Continuation continuation) {
        super(2, continuation);
        this.f331990i = mVar;
        this.f331991m = j16;
        this.f331992n = view;
        this.f331993o = j17;
        this.f331994p = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f331990i, this.f331991m, this.f331992n, this.f331993o, this.f331994p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x01f7  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 841
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pz4.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
