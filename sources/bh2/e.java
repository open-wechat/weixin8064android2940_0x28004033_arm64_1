package bh2;

import com.tencent.wcdb.FileUtils;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.q;
import ph5.p0;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fc5.e f15894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f15895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f15896f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dc5.h f15897g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f15898h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f15899i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c0 f15900m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(fc5.e eVar, boolean z16, f0 f0Var, dc5.h hVar, float f16, boolean z17, c0 c0Var) {
        super(0);
        this.f15894d = eVar;
        this.f15895e = z16;
        this.f15896f = f0Var;
        this.f15897g = hVar;
        this.f15898h = f16;
        this.f15899i = z17;
        this.f15900m = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        String str2;
        k kVar = k.f15920a;
        fc5.e eVar = this.f15894d;
        k.a(kVar, eVar);
        if (this.f15895e) {
            k.f15931l++;
        }
        int i16 = this.f15896f.f292775d;
        dc5.h hVar = this.f15897g;
        if (hVar == null || (str = hVar.f210109c) == null) {
            str = "";
        }
        p0 p0Var = p0.f327427d;
        int i17 = hVar != null ? hVar.f210108b : 135;
        int iOrdinal = eVar.ordinal();
        int i18 = iOrdinal != 2 ? iOrdinal != 3 ? 0 : 1 : 2;
        float f16 = this.f15898h;
        boolean z16 = eVar == fc5.e.f227798e;
        if (hVar == null || (str2 = hVar.f210107a) == null) {
            str2 = "default";
        }
        return new zg2.b(new zg2.a(i16, 0, null, str, p0Var, i17, 0L, null, null, i18, f16, z16, str2, hVar != null ? hVar.f210110d : null, this.f15899i ? kVar.c() : null, this.f15900m.f292771d, FileUtils.S_IRWXU, null), null, null, 6, null);
    }
}
