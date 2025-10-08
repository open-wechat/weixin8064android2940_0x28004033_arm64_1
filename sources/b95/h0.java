package b95;

import android.util.Base64;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeBitrate;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeFps;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeIPeriod;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeInterval;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeParam;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeRsLevel;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse1080P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse264;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse320P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse480P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse640P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse720P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUseVcodec;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUseVcodec2;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUseVcodecMix;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import rg0.j1;
import v55.c1;

/* loaded from: classes10.dex */
public final class h0 {

    /* renamed from: a */
    public static final h0 f13595a = new h0();

    public static final a b(byte[] bArr) {
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            i16 |= (bArr[i17 + 8] & 255) << (i17 * 8);
        }
        return new a(bArr[2], bArr[3], bArr[4], bArr[5], bArr[6], bArr[7], i16);
    }

    public final List a() {
        int i16;
        c1 c1Var = c1.f378898a;
        int iG = c1Var.g(new RepairerConfigVoIPTestEncodeParam());
        if (iG == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iG2 = c1Var.g(new RepairerConfigVoIPUse264());
        int iG3 = c1Var.g(new RepairerConfigVoIPUseVcodec2());
        int iG4 = c1Var.g(new RepairerConfigVoIPUseVcodec());
        int iG5 = c1Var.g(new RepairerConfigVoIPUseVcodecMix());
        ArrayList arrayList2 = new ArrayList();
        if (iG2 == 1) {
            arrayList2.add(8);
        }
        if (iG3 == 1) {
            arrayList2.add(16);
        }
        if (iG4 == 1) {
            arrayList2.add(2);
        }
        if (iG5 == 1) {
            arrayList2.add(32);
        }
        int iG6 = c1Var.g(new RepairerConfigVoIPUse1080P());
        int iG7 = c1Var.g(new RepairerConfigVoIPUse720P());
        int iG8 = c1Var.g(new RepairerConfigVoIPUse640P());
        int iG9 = c1Var.g(new RepairerConfigVoIPUse480P());
        int iG10 = c1Var.g(new RepairerConfigVoIPUse320P());
        ArrayList arrayList3 = new ArrayList();
        if (iG6 == 1) {
            arrayList3.add(12);
        }
        if (iG7 == 1) {
            arrayList3.add(10);
        }
        if (iG8 == 1) {
            arrayList3.add(8);
        }
        if (iG9 == 1) {
            arrayList3.add(6);
        }
        if (iG10 == 1) {
            arrayList3.add(4);
        }
        int iG11 = c1Var.g(new RepairerConfigVoIPTestEncodeFps());
        int iG12 = c1Var.g(new RepairerConfigVoIPTestEncodeIPeriod());
        int iG13 = c1Var.g(new RepairerConfigVoIPTestEncodeInterval());
        int iG14 = c1Var.g(new RepairerConfigVoIPTestEncodeRsLevel());
        int iG15 = c1Var.g(new RepairerConfigVoIPTestEncodeBitrate());
        if (iG != 3) {
            byte[] bArr = new byte[12];
            bArr[4] = (byte) iG11;
            bArr[5] = (byte) iG12;
            bArr[6] = (byte) iG13;
            bArr[7] = (byte) iG14;
            bArr[8] = (byte) (iG15 & 65535);
            bArr[9] = (byte) ((iG15 >>> 8) & 65535);
            bArr[10] = (byte) ((iG15 >>> 16) & 65535);
            bArr[11] = (byte) ((iG15 >>> 24) & 65535);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                bArr[2] = (byte) ((Integer) it.next()).intValue();
                Iterator it5 = arrayList3.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = 1;
                        break;
                    }
                    bArr[3] = (byte) ((Integer) it5.next()).intValue();
                    arrayList.add(b(bArr));
                    i16 = 1;
                    if (iG == 1) {
                        break;
                    }
                }
                if (iG == i16) {
                    break;
                }
            }
        } else {
            try {
                JSONArray jSONArray = new JSONArray(j1.u().d().v(y2.USERINFO_VOIP_QOS_CUSTOM_STRING, ""));
                int length = jSONArray.length();
                for (int i17 = 0; i17 < length; i17++) {
                    byte[] bArrDecode = Base64.decode(jSONArray.getString(i17), 0);
                    kotlin.jvm.internal.o.d(bArrDecode);
                    arrayList.add(b(bArrDecode));
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.ILinkVoIPHelper", "use custom qos config fail:" + e16.getLocalizedMessage(), null);
            }
        }
        return arrayList;
    }
}
