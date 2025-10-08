package p42;

import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.lq2;

/* loaded from: classes9.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f324304d;

    /* renamed from: e */
    public Object f324305e;

    /* renamed from: f */
    public Object f324306f;

    /* renamed from: g */
    public Object f324307g;

    /* renamed from: h */
    public Object f324308h;

    /* renamed from: i */
    public long f324309i;

    /* renamed from: m */
    public int f324310m;

    /* renamed from: n */
    public boolean f324311n;

    /* renamed from: o */
    public int f324312o;

    /* renamed from: p */
    public /* synthetic */ Object f324313p;

    /* renamed from: q */
    public final /* synthetic */ lq2 f324314q;

    /* renamed from: r */
    public final /* synthetic */ RenderView f324315r;

    /* renamed from: s */
    public final /* synthetic */ boolean f324316s;

    /* renamed from: t */
    public final /* synthetic */ b f324317t;

    /* renamed from: u */
    public final /* synthetic */ e f324318u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(lq2 lq2Var, RenderView renderView, boolean z16, b bVar, e eVar, Continuation continuation) {
        super(2, continuation);
        this.f324314q = lq2Var;
        this.f324315r = renderView;
        this.f324316s = z16;
        this.f324317t = bVar;
        this.f324318u = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n0 n0Var = new n0(this.f324314q, this.f324315r, this.f324316s, this.f324317t, this.f324318u, continuation);
        n0Var.f324313p = obj;
        return n0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03b1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x00dc -> B:151:0x0196). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:146:0x014a -> B:147:0x015e). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 967
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.n0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
