package dv;

import android.content.Context;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f216188d;

    /* renamed from: e, reason: collision with root package name */
    public int f216189e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f216190f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f216191g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f216192h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f216193i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List list, Context context, di5.l lVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f216190f = list;
        this.f216191g = context;
        this.f216192h = lVar;
        this.f216193i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f216190f, this.f216191g, this.f216192h, this.f216193i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x030f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0268  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dv.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
