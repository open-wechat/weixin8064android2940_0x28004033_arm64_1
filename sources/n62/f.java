package n62;

import di5.p;
import k92.i;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.l00;
import zd2.j0;

/* loaded from: classes3.dex */
public final class f extends l implements p {

    /* renamed from: d */
    public int f309150d;

    /* renamed from: e */
    public final /* synthetic */ i f309151e;

    /* renamed from: f */
    public final /* synthetic */ l00 f309152f;

    /* renamed from: g */
    public final /* synthetic */ String f309153g;

    /* renamed from: h */
    public final /* synthetic */ h f309154h;

    /* renamed from: i */
    public final /* synthetic */ String f309155i;

    /* renamed from: m */
    public final /* synthetic */ j0 f309156m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, l00 l00Var, String str, h hVar, String str2, j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f309151e = iVar;
        this.f309152f = l00Var;
        this.f309153g = str;
        this.f309154h = hVar;
        this.f309155i = str2;
        this.f309156m = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f309151e, this.f309152f, this.f309153g, this.f309154h, this.f309155i, this.f309156m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01c7  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n62.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
