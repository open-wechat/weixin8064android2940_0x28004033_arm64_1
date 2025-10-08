package b25;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e30.d f11386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e30.d f11387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l43.k f11388f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f11389g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f11390h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(e30.d dVar, e30.d dVar2, l43.k kVar, h0 h0Var, w wVar, Continuation continuation) {
        super(2, continuation);
        this.f11386d = dVar;
        this.f11387e = dVar2;
        this.f11388f = kVar;
        this.f11389g = h0Var;
        this.f11390h = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f11386d, this.f11387e, this.f11388f, this.f11389g, this.f11390h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        e30.d dVar = this.f11386d;
        z7 z7VarA = z7.a(dVar.f218111f);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        boolean zB = !z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0 h0Var = this.f11389g;
        if (zB) {
            e30.d dVar2 = this.f11387e;
            z7 z7VarA2 = z7.a(dVar2.f218111f);
            String str2 = z7VarA2.f199965f;
            if (str2 != null) {
                String strK2 = e8.k(str2, false, false);
                if (!str2.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
            if (z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false) {
                StringBuilder sb6 = new StringBuilder("live res already exists. mediaId: ");
                l43.k kVar = this.f11388f;
                sb6.append(kVar.getId());
                sb6.append(" videoPath: ");
                sb6.append(dVar.f218111f);
                sb6.append(" imagePath: ");
                sb6.append(dVar2.f218111f);
                m2.j("MediaGallery.ChatLiveStateManager", sb6.toString(), null);
                h0.O3(h0Var, kVar, dVar.f218111f);
                t43.i.N3(this.f11389g, this.f11388f, t43.e.f361420e, null, null, null, 14, null);
                return f0Var;
            }
        }
        t43.i.N3(this.f11389g, this.f11388f, t43.e.f361422g, null, null, null, 14, null);
        e30.d dVar3 = this.f11386d;
        e30.d dVar4 = this.f11387e;
        h0Var.getClass();
        w wVar = this.f11390h;
        us4.i.d(h0Var.f361443f, null, new g0(h0Var, wVar, dVar4, dVar3, wVar.getId(), null), 1, null);
        return f0Var;
    }
}
