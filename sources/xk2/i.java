package xk2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.c0;
import qd2.m0;
import sf2.j5;
import vk2.r;
import zk2.a4;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f424430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f424431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f424432f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, long j16, String str) {
        super(0);
        this.f424430d = jVar;
        this.f424431e = j16;
        this.f424432f = str;
    }

    @Override // di5.a
    public Object invoke() {
        a4 a4Var = this.f424430d.f424435c;
        if (a4Var != null) {
            String wording = this.f424432f;
            o.g(wording, "wording");
            r rVar = a4Var.f445398q;
            rVar.getClass();
            ArrayList arrayList = rVar.f383880i;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((vk2.e) next).f383744a instanceof m0) {
                    arrayList2.add(next);
                }
            }
            Iterator it5 = arrayList2.iterator();
            int i16 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                j5 j5Var = ((vk2.e) next2).f383744a;
                o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
                m0 m0Var = (m0) j5Var;
                if (m0Var.f335607w == this.f424431e) {
                    m2.j("FinderLiveShoppingEditAdapter", "updateProductRecommendWording index:" + i16 + ",product:" + m0Var.f335608x + '(' + m0Var.f335607w + ") from:" + m0Var.f335606v.getString(26) + " to " + wording, null);
                    m0Var.f335606v.set(26, wording);
                    rVar.notifyItemChanged(i16);
                    break;
                }
                i16 = i17;
            }
        }
        return f0.f319900a;
    }
}
