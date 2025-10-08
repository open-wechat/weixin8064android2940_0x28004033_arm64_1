package g10;

import aw0.t2;
import com.tencent.mm.storage.i8;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f234933d;

    /* renamed from: e, reason: collision with root package name */
    public Object f234934e;

    /* renamed from: f, reason: collision with root package name */
    public int f234935f;

    /* renamed from: g, reason: collision with root package name */
    public int f234936g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f234937h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i8 f234938i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t2 f234939m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(List list, i8 i8Var, t2 t2Var, Continuation continuation) {
        super(2, continuation);
        this.f234937h = list;
        this.f234938i = i8Var;
        this.f234939m = t2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f234937h, this.f234938i, this.f234939m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:66:0x0271, B:27:0x0146], limit reached: 75 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02b2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x02a8 -> B:72:0x02ad). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g10.f0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
