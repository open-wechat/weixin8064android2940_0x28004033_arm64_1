package f74;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class r7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226943d;

    /* renamed from: e, reason: collision with root package name */
    public Object f226944e;

    /* renamed from: f, reason: collision with root package name */
    public Object f226945f;

    /* renamed from: g, reason: collision with root package name */
    public Object f226946g;

    /* renamed from: h, reason: collision with root package name */
    public Object f226947h;

    /* renamed from: i, reason: collision with root package name */
    public int f226948i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f226949m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u7 f226950n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f226951o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ bd0.p1 f226952p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f226953q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Map f226954r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ FlutterPageStyle f226955s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(String str, u7 u7Var, Context context, bd0.p1 p1Var, String str2, Map map, FlutterPageStyle flutterPageStyle, Continuation continuation) {
        super(2, continuation);
        this.f226949m = str;
        this.f226950n = u7Var;
        this.f226951o = context;
        this.f226952p = p1Var;
        this.f226953q = str2;
        this.f226954r = map;
        this.f226955s = flutterPageStyle;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r7(this.f226949m, this.f226950n, this.f226951o, this.f226952p, this.f226953q, this.f226954r, this.f226955s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.r7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
