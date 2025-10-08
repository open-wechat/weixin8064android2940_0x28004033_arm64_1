package u75;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f370840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f370841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FlutterPageStyle f370842g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f370843h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(boolean z16, Context context, FlutterPageStyle flutterPageStyle, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f370840e = z16;
        this.f370841f = context;
        this.f370842g = flutterPageStyle;
        this.f370843h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f370840e, this.f370841f, this.f370842g, this.f370843h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.a2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
