package uk2;

import android.widget.TextView;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f373725d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f373726e;

    /* renamed from: f, reason: collision with root package name */
    public int f373727f;

    /* renamed from: g, reason: collision with root package name */
    public int f373728g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f373729h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f373730i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f373731m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f373732n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f373733o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f373734p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f373735q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ di5.a f373736r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Float f373737s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ TextView f373738t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f373739u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f373740v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ String f373741w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f373742x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(List list, String str, kotlinx.coroutines.x0 x0Var, boolean z16, int i16, boolean z17, di5.a aVar, Float f16, TextView textView, int i17, boolean z18, String str2, boolean z19, Continuation continuation) {
        super(2, continuation);
        this.f373730i = list;
        this.f373731m = str;
        this.f373732n = x0Var;
        this.f373733o = z16;
        this.f373734p = i16;
        this.f373735q = z17;
        this.f373736r = aVar;
        this.f373737s = f16;
        this.f373738t = textView;
        this.f373739u = i17;
        this.f373740v = z18;
        this.f373741w = str2;
        this.f373742x = z19;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h3 h3Var = new h3(this.f373730i, this.f373731m, this.f373732n, this.f373733o, this.f373734p, this.f373735q, this.f373736r, this.f373737s, this.f373738t, this.f373739u, this.f373740v, this.f373741w, this.f373742x, continuation);
        h3Var.f373729h = obj;
        return h3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:12:0x004c, B:13:0x004e], limit reached: 74 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0146 -> B:42:0x0149). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.h3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
