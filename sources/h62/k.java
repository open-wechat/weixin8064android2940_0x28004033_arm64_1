package h62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import oh5.f0;
import wq4.ek1;
import wq4.fk1;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ek1 f259278d;

    /* renamed from: e */
    public final /* synthetic */ n f259279e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ek1 ek1Var, n nVar) {
        super(0);
        this.f259278d = ek1Var;
        this.f259279e = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        f0 f0Var2;
        Object next;
        f0 f0Var3;
        ek1 ek1Var = this.f259278d;
        String string = ek1Var.getString(0);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) ek1Var.getCustom(1);
        FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) ek1Var.getCustom(1);
        String ext_info = finderJumpInfo2 != null ? finderJumpInfo2.getExt_info() : null;
        f0 f0Var4 = f0.f319900a;
        n nVar = this.f259279e;
        if (string == null || finderJumpInfo == null || ext_info == null) {
            f0Var = null;
        } else {
            fk1 fk1VarB3 = nVar.B3(ext_info);
            String str = nVar.f259283f;
            if (fk1VarB3 != null) {
                Iterator it = nVar.D3().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((j) next).f259275a, string)) {
                        break;
                    }
                }
                j jVar = (j) next;
                h2 h2Var = nVar.f259288n;
                if (jVar != null) {
                    if (fk1VarB3.getLong(2) > jVar.f259276b.getLong(2)) {
                        m2.j(str, "FinderLiveGameDataBannerData update game data:" + jVar + " to version:" + fk1VarB3.getLong(2) + '!', null);
                        jVar.f259276b = fk1VarB3;
                        jVar.f259277c = finderJumpInfo;
                        if (jVar.a()) {
                            ((p2) h2Var).e(Boolean.TRUE);
                        }
                    } else {
                        m2.j(str, "FinderLiveGameDataBannerData addGameDataBanner fail, old game data:" + jVar + " \n new game version:" + fk1VarB3.getLong(2) + '!', null);
                    }
                    f0Var3 = f0Var4;
                } else {
                    f0Var3 = null;
                }
                if (f0Var3 == null) {
                    j jVar2 = new j(string, fk1VarB3, finderJumpInfo);
                    nVar.D3().add(jVar2);
                    m2.j(str, "FinderLiveGameDataBannerData add game data " + jVar2 + '!', null);
                    if (jVar2.a()) {
                        ((p2) h2Var).e(Boolean.TRUE);
                    }
                }
                f0Var2 = f0Var4;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                m2.e(str, "FinderLiveGameDataBannerData add game data fail,remote ext_info:" + ext_info + " can't convert!", null);
            }
            f0Var = f0Var4;
        }
        if (f0Var == null) {
            m2.e(nVar.f259283f, "FinderLiveGameDataBannerData addGameData fail,id:" + ek1Var.getString(0), null);
        }
        return f0Var4;
    }
}
