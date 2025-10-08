package r54;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import pp2.m8;
import pp2.o8;
import tq4.nf;
import vr.v1;
import wq4.kw5;

/* loaded from: classes4.dex */
public final class b1 implements o8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kw5 f342469a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f342470b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e1 f342471c;

    public b1(kw5 kw5Var, Intent intent, e1 e1Var) {
        this.f342469a = kw5Var;
        this.f342470b = intent;
        this.f342471c = e1Var;
    }

    @Override // pp2.o8
    public void a(m8 type) {
        kotlin.jvm.internal.o.g(type, "type");
        m8 m8Var = m8.f329513d;
        kw5 kw5Var = this.f342469a;
        boolean z16 = type == m8Var ? !x8.K0(kw5Var.getString(5)) : type != m8.f329514e;
        e1 e1Var = this.f342471c;
        Intent intent = this.f342470b;
        if (z16) {
            String MM_NEAR_LIFE_URI = nf.f366638a;
            kotlin.jvm.internal.o.f(MM_NEAR_LIFE_URI, "MM_NEAR_LIFE_URI");
            String str = String.format(MM_NEAR_LIFE_URI, Arrays.copyOf(new Object[]{kw5Var.getString(5)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            intent.putExtra("rawUrl", str);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, e1Var.s());
            return;
        }
        intent.putExtra("map_view_type", 14);
        intent.putExtra("kwebmap_slat", kw5Var.getFloat(1));
        intent.putExtra("kwebmap_lng", kw5Var.getFloat(0));
        intent.putExtra("kPoiName", kw5Var.getString(3));
        intent.putExtra("Kwebmap_locaion", kw5Var.getString(4));
        oq4.l.j(e1Var.s(), oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }
}
