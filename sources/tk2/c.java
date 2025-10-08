package tk2;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import dz0.w6;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONObject;
import pp2.z8;
import wq4.hu2;
import wq4.jk2;
import wq4.jq2;
import wq4.lk2;
import wq4.mq2;

/* loaded from: classes9.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ g f365178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(1);
        this.f365178d = gVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // di5.l
    public Object invoke(Object obj) {
        lk2 lk2Var;
        Intent intent = (Intent) obj;
        o.g(intent, "intent");
        this.f365178d.getClass();
        String stringExtra = intent.getStringExtra("action");
        z8 z8VarKe = ((w6) n0.c(w6.class)).ke();
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -1768624314:
                    if (stringExtra.equals("notifyCount")) {
                        String stringExtra2 = intent.getStringExtra("redDotInfo");
                        byte[] bArrDecode = Base64.decode(stringExtra2 != null ? stringExtra2 : "", 0);
                        o.d(bArrDecode);
                        try {
                            JSONObject jSONObject = new JSONObject(new String(bArrDecode, wk5.c.f393260a));
                            z8VarKe.F0(jSONObject.optInt("likeCount"), jSONObject.optInt("commentCount"), jSONObject.optInt("followCount"), jSONObject.optInt("systemCount"), k12.b.f285577e.m0());
                            break;
                        } catch (Exception e16) {
                            m2.n("Finder.Shell", e16, "execRedDot push", new Object[0]);
                            break;
                        }
                    }
                    break;
                case -1636480013:
                    if (stringExtra.equals("pushTabTips")) {
                        String stringExtra3 = intent.getStringExtra("redDotInfo");
                        byte[] bArrDecode2 = Base64.decode(stringExtra3 != null ? stringExtra3 : "", 0);
                        o.d(bArrDecode2);
                        String str = new String(bArrDecode2, wk5.c.f393260a);
                        try {
                            if (((bArrDecode2.length == 0) ^ true ? bArrDecode2 : null) != null) {
                                lk2 lk2Var2 = new lk2();
                                lk2Var2.fromJson(str);
                                jq2 jq2Var = new jq2();
                                LinkedList list = jq2Var.getList(0);
                                mq2 mq2Var = new mq2();
                                mq2Var.set(0, lk2Var2);
                                list.add(mq2Var);
                                ((f2) z8VarKe).Z0(jq2Var, "shellTest");
                                break;
                            }
                        } catch (Exception e17) {
                            m2.n("Finder.Shell", e17, "execRedDot push", new Object[0]);
                            break;
                        }
                    }
                    break;
                case -934908847:
                    if (stringExtra.equals("record")) {
                        int intExtra = intent.getIntExtra("ctrlType", 0);
                        String stringExtra4 = intent.getStringExtra(ConstantsKinda.INTENT_LITEAPP_PATH);
                        if (stringExtra4 == null) {
                            stringExtra4 = "";
                        }
                        if (!x8.K0(stringExtra4)) {
                            Context context = a3.f181960a;
                            o.f(context, "getContext(...)");
                            ra raVar = (ra) ph5.n0.X(z8.O0(z8VarKe, stringExtra4, np2.c.e(context), false, false, 12, null));
                            com.tencent.mm.protobuf.g gVar = raVar != null ? raVar.field_ctrInfo.f404136f : null;
                            if (gVar != null) {
                                byte[] bArrDecode3 = Base64.decode(Base64.encodeToString(gVar.f181696a, 0), 0);
                                byte[] bArr = gVar.f181696a;
                                if (bArr != null) {
                                    int length = bArr.length;
                                    for (int i16 = 0; i16 < length; i16++) {
                                        if (bArr[i16] != bArrDecode3[i16]) {
                                            m2.j("Finder.Shell", "diff " + i16, null);
                                        }
                                    }
                                }
                            }
                            StringBuilder sb6 = new StringBuilder("record path:");
                            sb6.append(stringExtra4);
                            sb6.append(" ctrlType:");
                            sb6.append(intExtra);
                            sb6.append(" ctrlInfo:");
                            sb6.append((raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? null : lk2Var.toJSON());
                            m2.j("Finder.Shell", sb6.toString(), null);
                            break;
                        }
                    }
                    break;
                case 3452698:
                    if (stringExtra.equals(FlattProperty.PROC_PUSH)) {
                        String stringExtra5 = intent.getStringExtra("redDotInfo");
                        byte[] bArrDecode4 = Base64.decode(stringExtra5 != null ? stringExtra5 : "", 0);
                        o.d(bArrDecode4);
                        String str2 = new String(bArrDecode4, wk5.c.f393260a);
                        try {
                            if (((bArrDecode4.length == 0) ^ true ? bArrDecode4 : null) != null) {
                                lk2 lk2Var3 = new lk2();
                                lk2Var3.fromJson(str2);
                                z8.u0(z8VarKe, lk2Var3, "FinderShell", null, false, null, 28, null);
                                break;
                            }
                        } catch (Exception e18) {
                            m2.n("Finder.Shell", e18, "execRedDot push", new Object[0]);
                            break;
                        }
                    }
                    break;
                case 1426876321:
                    if (stringExtra.equals("notifyRedDot")) {
                        String stringExtra6 = intent.getStringExtra("redDotInfo");
                        byte[] bArrDecode5 = Base64.decode(stringExtra6 != null ? stringExtra6 : "", 0);
                        o.d(bArrDecode5);
                        String str3 = new String(bArrDecode5, wk5.c.f393260a);
                        try {
                            if (((bArrDecode5.length == 0) ^ true ? bArrDecode5 : null) != null) {
                                lk2 lk2Var4 = new lk2();
                                lk2Var4.fromJson(str3);
                                jk2 jk2Var = new jk2();
                                jk2Var.set(1, lk2Var4);
                                jk2Var.getList(2).add(lk2Var4);
                                z8VarKe.G(jk2Var);
                                break;
                            }
                        } catch (Exception e19) {
                            m2.n("Finder.Shell", e19, "execRedDot push", new Object[0]);
                            break;
                        }
                    }
                    break;
                case 1940808485:
                    if (stringExtra.equals("notifyWxCount")) {
                        String stringExtra7 = intent.getStringExtra("redDotInfo");
                        byte[] bArrDecode6 = Base64.decode(stringExtra7 != null ? stringExtra7 : "", 0);
                        o.d(bArrDecode6);
                        String str4 = new String(bArrDecode6, wk5.c.f393260a);
                        try {
                            if (!x8.K0(str4)) {
                                lk2 lk2Var5 = new lk2();
                                lk2Var5.fromJson(str4);
                                hu2 hu2Var = new hu2();
                                hu2Var.set(5, lk2Var5);
                                hu2Var.set(0, 2);
                                z8VarKe.N0(hu2Var);
                                break;
                            }
                        } catch (Exception e26) {
                            m2.n("Finder.Shell", e26, "execRedDot push", new Object[0]);
                            break;
                        }
                    }
                    break;
            }
        }
        return f0.f319900a;
    }
}
