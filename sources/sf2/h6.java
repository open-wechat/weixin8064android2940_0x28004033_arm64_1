package sf2;

import android.content.Context;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f355393d;

    /* renamed from: e */
    public Object f355394e;

    /* renamed from: f */
    public Object f355395f;

    /* renamed from: g */
    public int f355396g;

    /* renamed from: h */
    public /* synthetic */ Object f355397h;

    /* renamed from: i */
    public final /* synthetic */ List f355398i;

    /* renamed from: m */
    public final /* synthetic */ m6 f355399m;

    /* renamed from: n */
    public final /* synthetic */ Context f355400n;

    /* renamed from: o */
    public final /* synthetic */ z5 f355401o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(List list, m6 m6Var, Context context, z5 z5Var, Continuation continuation) {
        super(2, continuation);
        this.f355398i = list;
        this.f355399m = m6Var;
        this.f355400n = context;
        this.f355401o = z5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h6 h6Var = new h6(this.f355398i, this.f355399m, this.f355400n, this.f355401o, continuation);
        h6Var.f355397h = obj;
        return h6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x007c -> B:49:0x0080). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.h6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
