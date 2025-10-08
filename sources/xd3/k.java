package xd3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import nt0.w1;
import r53.i3;
import rg0.j1;
import tq4.lf;
import vn.w0;
import w80.b2;

/* loaded from: classes10.dex */
public class k implements ud3.f {

    /* renamed from: a */
    public com.tencent.mm.wallet_core.ui.w f422810a;

    public static void b(k kVar, Context context, String str, MallTransactionObject mallTransactionObject) {
        String strF;
        kVar.getClass();
        Intent intent = new Intent();
        Uri uri = Uri.parse(str);
        String str2 = mallTransactionObject.f144003x;
        String strK = w0.k();
        int i16 = lf.f366620a;
        String str3 = vn.q.f384892a;
        String strM = w0.m();
        String strL = w0.l();
        if (w4.y(a3.f181960a)) {
            strF = v0.f182545a.f(false);
            boolean z16 = x8.f182599a;
            if (strF == null) {
                strF = "";
            }
        } else {
            strF = TPDownloadProxyEnum.USER_BSSID;
        }
        String string = uri.buildUpon().appendQueryParameter("trans_id", str2).appendQueryParameter("deviceid", strK).appendQueryParameter(TPDownloadProxyEnum.USER_BSSID, strF).appendQueryParameter("deviceType", str3).appendQueryParameter("deviceName", strM).appendQueryParameter("ostype", strL).build().toString();
        m2.j("MicroMsg.DefaultOrderPrefFactory", "new url %s", string);
        intent.putExtra("rawUrl", string);
        intent.putExtra("geta8key_username", w1.s());
        r1.W(context, intent);
    }

    @Override // ud3.f
    public List a(Context context, com.tencent.mm.ui.base.preference.r rVar, MallTransactionObject mallTransactionObject) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        boolean z17 = mallTransactionObject.f143981f == 2;
        if (!x8.K0(mallTransactionObject.E) && !x8.K0(mallTransactionObject.F)) {
            p pVar = new p(context);
            pVar.N = mallTransactionObject.F;
            pVar.M = mallTransactionObject.E;
            pVar.L = new a(this, mallTransactionObject, context);
            arrayList.add(pVar);
            arrayList.add(new PreferenceSmallCategory(context, null));
        }
        w wVar = new w(context);
        wVar.M = r1.n(mallTransactionObject.f143992q, mallTransactionObject.B);
        wVar.S(z17 ? context.getString(R.string.krx) : mallTransactionObject.f143980e == 11 ? context.getString(R.string.ksw) : context.getString(R.string.krw));
        if (!x8.K0(mallTransactionObject.f143994r)) {
            try {
                wVar.L = y1.b(mallTransactionObject.f143994r, true);
            } catch (Exception unused) {
                wVar.L = -1;
            }
        }
        arrayList.add(wVar);
        if (mallTransactionObject.f143992q != mallTransactionObject.f143978J) {
            v vVar = new v(context);
            vVar.L = false;
            vVar.M = true;
            arrayList.add(vVar);
            s sVar = new s(context);
            sVar.T(r1.n(mallTransactionObject.f143978J, mallTransactionObject.B));
            sVar.R(R.string.ksl);
            arrayList.add(sVar);
            z16 = true;
        } else {
            z16 = false;
        }
        if (mallTransactionObject.f143992q != mallTransactionObject.f143978J && !x8.K0(mallTransactionObject.I)) {
            u uVar = new u(context);
            uVar.R(R.string.ks7);
            uVar.L = rVar;
            String[] strArrSplit = mallTransactionObject.I.split("\n");
            if (strArrSplit.length == 1) {
                uVar.M = strArrSplit[0];
            } else {
                uVar.M = context.getString(R.string.ks9, Integer.valueOf(strArrSplit.length), r1.n(mallTransactionObject.f143978J - mallTransactionObject.f143992q, mallTransactionObject.B));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MIDDLE;
                uVar.N = strArrSplit;
                uVar.P = truncateAt;
                uVar.Q = true;
            }
            arrayList.add(uVar);
        }
        v vVar2 = new v(context);
        vVar2.L = z16;
        vVar2.M = true;
        arrayList.add(vVar2);
        if (!z17 && !x8.K0(mallTransactionObject.T)) {
            j1.i();
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(mallTransactionObject.T, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
                String strL2 = d3VarN.l2();
                s sVar2 = new s(context);
                sVar2.R(R.string.ksz);
                sVar2.T(strL2);
                arrayList.add(sVar2);
            }
        }
        if (mallTransactionObject.f143980e == 31 && z17 && !x8.K0(mallTransactionObject.f143990p0)) {
            j1.i();
            d3 d3VarN2 = ((u1) ((i3) j1.s(i3.class))).fa().n(mallTransactionObject.f143990p0, true);
            if (d3VarN2 != null && ((int) d3VarN2.f61774x2) > 0) {
                String strL22 = d3VarN2.l2();
                s sVar3 = new s(context);
                sVar3.R(R.string.ksh);
                sVar3.T(strL22);
                arrayList.add(sVar3);
            }
        }
        if (!x8.K0(mallTransactionObject.f143987n)) {
            if (z17) {
                s sVar4 = new s(context);
                int i16 = mallTransactionObject.f143980e;
                if (i16 == 32 || i16 == 33 || i16 == 31) {
                    sVar4.R(R.string.ks1);
                } else {
                    sVar4.R(R.string.ksh);
                }
                sVar4.T(mallTransactionObject.f143987n);
                arrayList.add(sVar4);
            } else {
                s sVar5 = new s(context);
                if (mallTransactionObject.f143980e == 31) {
                    sVar5.R(R.string.kss);
                } else {
                    sVar5.R(R.string.ks5);
                }
                if (x8.K0(mallTransactionObject.f143988o)) {
                    sVar5.T(mallTransactionObject.f143987n);
                } else {
                    String string = context.getString(R.string.ks0);
                    String str = mallTransactionObject.f143987n + " " + string;
                    int length = mallTransactionObject.f143987n.length() + 1;
                    int length2 = mallTransactionObject.f143987n.length() + 1 + string.length();
                    b bVar = new b(this, mallTransactionObject, sVar5, rVar);
                    sVar5.L = str;
                    sVar5.N = true;
                    sVar5.P = length;
                    sVar5.Q = length2;
                    sVar5.R = bVar;
                }
                arrayList.add(sVar5);
            }
        }
        if (!x8.K0(mallTransactionObject.f143991p1)) {
            s sVar6 = new s(context);
            sVar6.R(R.string.kta);
            sVar6.T(mallTransactionObject.f143991p1);
            arrayList.add(sVar6);
        }
        if (!x8.K0(mallTransactionObject.f143985l1)) {
            s sVar7 = new s(context);
            sVar7.R(R.string.ktb);
            sVar7.T(mallTransactionObject.f143985l1);
            arrayList.add(sVar7);
        }
        if (!TextUtils.isEmpty(mallTransactionObject.V)) {
            s sVar8 = new s(context);
            sVar8.R(R.string.krz);
            sVar8.T(mallTransactionObject.V);
            arrayList.add(sVar8);
        }
        if (!x8.K0(mallTransactionObject.f143986m)) {
            s sVar9 = new s(context);
            sVar9.R(R.string.ksk);
            sVar9.T(mallTransactionObject.f143986m);
            arrayList.add(sVar9);
        }
        if (!x8.K0(mallTransactionObject.f143998t)) {
            s sVar10 = new s(context);
            sVar10.R(R.string.kt0);
            if (mallTransactionObject.f143980e != 31 || w1.s().equals(mallTransactionObject.T) || mallTransactionObject.U <= 0 || x8.K0(mallTransactionObject.T) || x8.K0(mallTransactionObject.f144003x)) {
                sVar10.T(mallTransactionObject.f143998t);
                if (!x8.K0(mallTransactionObject.f144000u)) {
                    try {
                        sVar10.M = y1.b(mallTransactionObject.f144000u, true);
                    } catch (Exception unused2) {
                        sVar10.M = Integer.MAX_VALUE;
                    }
                }
            } else {
                String string2 = context.getString(R.string.i12);
                String str2 = mallTransactionObject.f143998t + " " + string2;
                int length3 = mallTransactionObject.f143998t.length() + 1;
                int length4 = mallTransactionObject.f143998t.length() + string2.length() + 1;
                e eVar = new e(this, context, mallTransactionObject);
                sVar10.L = str2;
                sVar10.N = true;
                sVar10.P = length3;
                sVar10.Q = length4;
                sVar10.R = eVar;
            }
            arrayList.add(sVar10);
        }
        s sVar11 = new s(context);
        sVar11.R(R.string.ks4);
        sVar11.T(r1.p(mallTransactionObject.f144001v));
        arrayList.add(sVar11);
        if (!x8.K0(mallTransactionObject.f144007z)) {
            s sVar12 = new s(context);
            sVar12.R(R.string.ksn);
            String str3 = mallTransactionObject.f144007z;
            if (!x8.K0(mallTransactionObject.A)) {
                str3 = str3 + "(" + mallTransactionObject.A + ")";
            }
            sVar12.T(str3);
            arrayList.add(sVar12);
        }
        if (!x8.K0(mallTransactionObject.f144003x)) {
            s sVar13 = new s(context);
            sVar13.R(R.string.kt7);
            sVar13.T(mallTransactionObject.f144003x);
            arrayList.add(sVar13);
        }
        if (!x8.K0(mallTransactionObject.f144005y)) {
            s sVar14 = new s(context);
            sVar14.R(R.string.ksx);
            if (mallTransactionObject.f143980e == 8) {
                sVar14.T(context.getString(R.string.ksy));
                o oVar = new o(context);
                Bitmap bitmapFa = ((v80.w1) ((b2) n0.c(b2.class))).fa(context, mallTransactionObject.f144005y, 5, 0);
                oVar.P = r1.D0(mallTransactionObject.f144005y);
                oVar.Q = bitmapFa;
                oVar.N = new f(this, bitmapFa, mallTransactionObject);
                arrayList.add(sVar14);
                arrayList.add(oVar);
            } else {
                sVar14.T(mallTransactionObject.f144005y);
                arrayList.add(sVar14);
            }
        }
        boolean z18 = ((LinkedList) mallTransactionObject.f143997s1).size() != 0;
        if (z18 || (x8.K0(mallTransactionObject.N) && x8.K0(mallTransactionObject.C) && x8.K0(mallTransactionObject.D))) {
            v vVar3 = new v(context);
            vVar3.L = true;
            vVar3.N = false;
            arrayList.add(vVar3);
        } else {
            v vVar4 = new v(context);
            vVar4.L = true;
            arrayList.add(vVar4);
            arrayList.add(ud3.g.a(context, mallTransactionObject));
        }
        if (z18) {
            x xVar = new x(context);
            if (mallTransactionObject.f143999t1 == 1) {
                if (!x8.K0(mallTransactionObject.N) || !x8.K0(mallTransactionObject.C) || !x8.K0(mallTransactionObject.D)) {
                    if (x8.K0(mallTransactionObject.P)) {
                        xVar.M = context.getString(R.string.kt5);
                    } else {
                        xVar.M = mallTransactionObject.P;
                    }
                    xVar.N = new h(this, mallTransactionObject, context);
                }
            } else if (!x8.K0(mallTransactionObject.P)) {
                xVar.M = mallTransactionObject.P;
                xVar.N = new i(this, context, mallTransactionObject);
            }
            xVar.P = mallTransactionObject.f143997s1;
            xVar.L = new j(this, context, mallTransactionObject);
            v vVar5 = new v(context);
            vVar5.L = true;
            arrayList.add(vVar5);
            arrayList.add(xVar);
        }
        return arrayList;
    }
}
