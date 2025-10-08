package vi0;

import android.database.Cursor;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import wq4.ay3;

/* loaded from: classes4.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s0 f382082d = new s0();

    public s0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        r4 r4VarH = r4.H("LiveFilterUtil_v2_kv");
        t0 t0Var = t0.f382084a;
        kotlin.jvm.internal.o.d(r4VarH);
        if (!r4VarH.getBoolean(rg0.j1.b().h() + "_upgrade_done", false)) {
            r4VarH.putBoolean(rg0.j1.b().h() + "_upgrade_done", true);
            dd2.d dVar = (dd2.d) ((oh5.n) ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).f63104v).getValue();
            dVar.getClass();
            z52.l lVar = new z52.l();
            ay3 ay3Var = new ay3();
            Cursor cursorA = dVar.f210246e.a(dVar.f210247f + " where FinderLiveConfig.key=\"KEY_FILTER_CONFIG\"", null, 2);
            if (cursorA.moveToFirst()) {
                lVar.convertFrom(cursorA);
                byte[] bArr = lVar.field_value;
                if (bArr != null) {
                    try {
                        ay3Var.parseFrom(bArr);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                cursorA.close();
            } else {
                cursorA.close();
                ay3Var = null;
            }
            StringBuilder sb6 = new StringBuilder("#upgradeFromDB key=");
            sb6.append(ay3Var != null ? Integer.valueOf(ay3Var.getInteger(0)) : null);
            sb6.append(" value={");
            sb6.append(ay3Var != null ? Integer.valueOf(ay3Var.getInteger(1)) : null);
            m2.j("LiveCore.LiveFilterUtil", sb6.toString(), null);
            if (ay3Var != null) {
                int integer = ay3Var.getInteger(0);
                ay3 ay3Var2 = integer >= 0 && integer < 10 ? ay3Var : null;
                if (ay3Var2 != null) {
                    switch (ay3Var2.getInteger(0)) {
                        case 1:
                            str = "white_skin";
                            break;
                        case 2:
                            str = "vitality";
                            break;
                        case 3:
                            str = "matte";
                            break;
                        case 4:
                            str = "clear";
                            break;
                        case 5:
                            str = "sunset";
                            break;
                        case 6:
                            str = "profound";
                            break;
                        case 7:
                            str = "autumn";
                            break;
                        case 8:
                            str = "delicious_food";
                            break;
                        case 9:
                            str = "blues";
                            break;
                        default:
                            str = oa.b.ORIGIN;
                            break;
                    }
                    t0 t0Var2 = t0.f382084a;
                    t0Var2.e(str);
                    t0Var2.f(str, ay3Var2.getInteger(1));
                }
            }
        }
        return r4VarH;
    }
}
