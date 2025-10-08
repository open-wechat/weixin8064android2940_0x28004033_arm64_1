package qb2;

/* loaded from: classes3.dex */
public final class zd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final zd f335197d = new zd();

    public zd() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("MakeupSuitDataManager");
        ae aeVar = ae.f334170a;
        kotlin.jvm.internal.o.d(r4VarH);
        if (!r4VarH.getBoolean(rg0.j1.b().h() + "_upgrade_done", false)) {
            r4VarH.putBoolean(rg0.j1.b().h() + "_upgrade_done", true);
            StringBuilder sb6 = new StringBuilder("MMKV_KEY_SUIT_ID_");
            sb6.append(rg0.j1.b().h());
            int i16 = r4VarH.getInt(sb6.toString(), 0);
            com.tencent.mm.sdk.platformtools.m2.j("MakeupSuitDataManager", "#upgradeFromOldKey oldSelect=" + i16, null);
            switch (i16) {
                case 1:
                    str = "baitao";
                    break;
                case 2:
                    str = "chulian";
                    break;
                case 3:
                    str = "hanxi";
                    break;
                case 4:
                    str = "nvtuan";
                    break;
                case 5:
                    str = "roubai";
                    break;
                case 6:
                    str = "zhongxing";
                    break;
                case 7:
                    str = "dianzhi";
                    break;
                case 8:
                    str = "qinglengzhuang";
                    break;
                case 9:
                    str = "taizhuang";
                    break;
                default:
                    str = "original";
                    break;
            }
            aeVar.j(str);
        }
        return r4VarH;
    }
}
