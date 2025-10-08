package fe2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.bu;
import com.tencent.mm.plugin.finder.live.plugin.yw;
import org.json.JSONException;
import wq4.m21;

/* loaded from: classes3.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f228257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f228258e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f228259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m21 f228260g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(com.tencent.mm.plugin.finder.live.plugin.i iVar, int i16, int i17, m21 m21Var) {
        super(0);
        this.f228257d = iVar;
        this.f228258e = i16;
        this.f228259f = i17;
        this.f228260g = m21Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f228257d;
        if ((iVar != null && iVar.u0() == 0) && this.f228258e == 0 && this.f228259f == 0) {
            boolean z16 = iVar instanceof yw;
            m21 m21Var = this.f228260g;
            if (z16) {
                ((yw) iVar).u1(m21Var, true);
            } else if (iVar instanceof bu) {
                ((bu) iVar).z1(m21Var, true);
            }
        }
        return oh5.f0.f319900a;
    }
}
