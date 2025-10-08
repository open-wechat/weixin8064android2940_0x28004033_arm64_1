package y62;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import java.util.LinkedHashMap;
import java.util.Set;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class hp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f430840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.h f430841e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.r4 f430842f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ er f430843g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderObject f430844h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp(Set set, qb2.h hVar, com.tencent.mm.sdk.platformtools.r4 r4Var, er erVar, FinderObject finderObject) {
        super(0);
        this.f430840d = set;
        this.f430841e = hVar;
        this.f430842f = r4Var;
        this.f430843g = erVar;
        this.f430844h = finderObject;
    }

    @Override // di5.a
    public Object invoke() {
        wf1 wf1Var;
        qb2.h hVar = this.f430841e;
        Set set = this.f430840d;
        if (set != null) {
            set.add((hVar == null || (wf1Var = hVar.f334419h) == null) ? null : wf1Var.getString(0));
        }
        String str = er.V;
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f430842f;
        r4Var.putStringSet(str, set);
        er erVar = this.f430843g;
        erVar.getClass();
        if (hVar != null) {
            FinderJumpInfo finderJumpInfo = hVar.f334415d;
            if (finderJumpInfo.getJumpinfo_type() == 3) {
                NativeInfo native_info = finderJumpInfo.getNative_info();
                Integer numValueOf = native_info != null ? Integer.valueOf(native_info.getNative_type()) : null;
                if (numValueOf != null && numValueOf.intValue() == 28) {
                    ConstraintLayout constraintLayout = erVar.E;
                    ld2.u.p(erVar, null, null, new xq(erVar, constraintLayout != null ? (ViewGroup) constraintLayout.findViewById(R.id.r2k) : null, null), 3, null);
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pp2.qa qaVar = (pp2.qa) mVarC;
                    yc2.r1 r1Var = yc2.r1.f434468w1;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                    String strC = fx1.b.c();
                    if (strC == null) {
                        strC = "";
                    }
                    pp2.qa.w4(qaVar, r1Var, linkedHashMap, strC, null, null, null, false, 120, null);
                } else if (numValueOf != null) {
                    numValueOf.intValue();
                }
            }
        }
        FinderItem finderItemA = FinderItem.Companion.a(this.f430844h, 16384);
        finderItemA.setEcSource(((zd2.v0) erVar.business(zd2.v0.class)).S2);
        r4Var.D(er.W, finderItemA.getFinderLive().toByteArray());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "mmkv liveinfo : " + finderItemA.getFinderLive().getString(0) + ", " + finderItemA.getFinderLive().getString(12) + ", " + finderItemA.getFinderLive().getString(3) + " , " + finderItemA.getFinderLive().getString(4), null);
        return oh5.f0.f319900a;
    }
}
