package am;

import com.tencent.mm.plugin.sns.storage.z1;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.storage.r2;
import com.tencent.wechat.aff.cara.CaraFeatureProto;
import com.tencent.wechat.aff.cara.CaraNativeAccountFeatureCenterBase;
import cw3.f0;
import cw3.q0;
import rg0.j1;
import wq4.fy5;
import xl.h;
import xl.i;
import xl.j;
import xl.k;
import xl.l;
import xl.m;
import xl.n;

/* loaded from: classes9.dex */
public class a implements CaraNativeAccountFeatureCenterBase {
    @Override // com.tencent.wechat.aff.cara.CaraNativeAccountFeatureCenterBase
    public CaraFeatureProto.CaraAccountDiscoverTab discoverTab() {
        CaraFeatureProto.CaraAccountDiscoverTab.Builder builderNewBuilder = CaraFeatureProto.CaraAccountDiscoverTab.newBuilder();
        n nVar = n.f424594e;
        builderNewBuilder.setChannels(((Boolean) nVar.a("getFinder", new xl.e(nVar))).booleanValue()).setGames(((Boolean) nVar.a("getGame", new xl.f(nVar))).booleanValue()).setLive(((Boolean) nVar.a("getLive", new xl.d(nVar))).booleanValue()).setMiniPrograms(((Boolean) nVar.a("getAppbrand", new xl.g(nVar))).booleanValue()).setNearby(((Boolean) nVar.a("getNearby", new i(nVar))).booleanValue()).setScan(((Boolean) nVar.a("getScan", new j(nVar))).booleanValue()).setShake(((Boolean) nVar.a("getShake", new l(nVar))).booleanValue()).setShopping(((Boolean) nVar.a("getShopping", new m(nVar))).booleanValue()).setTopStories(false).setMoments(((Boolean) nVar.a("getSns", new h(nVar))).booleanValue()).setSearch(((Boolean) nVar.a("getSearch", new k(nVar))).booleanValue());
        return (CaraFeatureProto.CaraAccountDiscoverTab) builderNewBuilder.build();
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAccountFeatureCenterBase
    public CaraFeatureProto.CaraGender gender() {
        Object objL;
        CaraFeatureProto.CaraGender caraGender = CaraFeatureProto.CaraGender.CARA_GENDER_UNKNOWN;
        r2 r2VarD = j1.u().d();
        if (r2VarD == null || (objL = r2VarD.l(12290, null)) == null) {
            return caraGender;
        }
        int iIntValue = ((Integer) objL).intValue();
        return iIntValue == 2 ? CaraFeatureProto.CaraGender.CARA_GENDER_FEMALE : iIntValue == 1 ? CaraFeatureProto.CaraGender.CARA_GENDER_MALE : caraGender;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAccountFeatureCenterBase
    public boolean isRegisteredInChina() {
        return !a0.c();
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeAccountFeatureCenterBase
    public CaraFeatureProto.CaraMomentPrivacy momentPrivacy() {
        if (q0.c() != null) {
            f0 f0VarC = q0.c();
            j1.i();
            fy5 fy5VarG1 = ((z1) f0VarC).g1((String) j1.u().d().l(2, null));
            if (fy5VarG1 != null) {
                int i16 = fy5VarG1.f399504h;
                return i16 == 4320 ? CaraFeatureProto.CaraMomentPrivacy.CARA_MOMENT_PRIVACY_LAST_6_MONTHS : i16 == 72 ? CaraFeatureProto.CaraMomentPrivacy.CARA_MOMENT_PRIVACY_LAST_3_DAYS : i16 == 720 ? CaraFeatureProto.CaraMomentPrivacy.CARA_MOMENT_PRIVACY_LAST_MONTH : CaraFeatureProto.CaraMomentPrivacy.CARA_MOMENT_PRIVACY_ALL;
            }
        }
        return CaraFeatureProto.CaraMomentPrivacy.CARA_MOMENT_PRIVACY_UNKNOWN;
    }
}
