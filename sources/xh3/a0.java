package xh3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f423817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(boolean z16, f0 f0Var) {
        super(1);
        this.f423817d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, IOException {
        String str = (String) obj;
        boolean z16 = str == null || str.length() == 0;
        f0 f0Var = this.f423817d;
        if (z16) {
            m2.e("MicroMsg.Media.VideoMixer", "remux failed, ret path is null", null);
            di5.r rVar = f0Var.f423833b;
            if (rVar != null) {
                rVar.E("", "", Boolean.FALSE, -1);
            }
        } else {
            yh3.a aVar = f0Var.f423832a;
            yh3.a aVar2 = f0Var.f423832a;
            aVar.getClass();
            kotlin.jvm.internal.o.g(str, "<set-?>");
            aVar.f436950e = str;
            gk3.g gVar = f0Var.f423836e;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("frameRetriever");
                throw null;
            }
            gVar.c();
            try {
                kk3.d0 d0VarA = kk3.e0.f290924a.a(aVar2.f436950e);
                if (d0VarA != null) {
                    yi3.i.f437086a.a(f0Var.f423837f.f221628h, d0VarA.f290916e, d0VarA.f290917f);
                }
            } catch (Exception unused) {
            }
            String strB = f0.b(f0Var);
            if (x8.K0(strB)) {
                m2.j("MicroMsg.Media.VideoMixer", "mix create thumb failed", null);
                di5.r rVar2 = f0Var.f423833b;
                if (rVar2 != null) {
                    rVar2.E(aVar2.f436950e, "", Boolean.FALSE, -1);
                }
            } else {
                m2.j("MicroMsg.Media.VideoMixer", "mix create thumb succ", null);
                di5.r rVar3 = f0Var.f423833b;
                if (rVar3 != null) {
                    String str2 = aVar2.f436950e;
                    kotlin.jvm.internal.o.d(strB);
                    rVar3.E(str2, strB, Boolean.TRUE, -1);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
