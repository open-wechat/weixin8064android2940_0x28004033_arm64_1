package dq4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FMsgGetNameEvent;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.m9;
import com.tencent.mm.storage.t6;
import dl.n9;
import gl.z6;
import java.util.LinkedList;
import kotlinx.coroutines.p1;
import rg0.j1;
import wq4.dp3;
import wq4.q30;

/* loaded from: classes7.dex */
public class r {

    /* renamed from: a */
    public String f215593a;

    /* renamed from: b */
    public String f215594b;

    /* renamed from: c */
    public int f215595c;

    /* renamed from: d */
    public String f215596d;

    /* renamed from: e */
    public long f215597e;

    /* renamed from: f */
    public boolean f215598f;

    /* renamed from: g */
    public String f215599g;

    /* renamed from: h */
    public String f215600h;

    /* renamed from: i */
    public String f215601i;

    /* renamed from: j */
    public dp3 f215602j;

    public static r a(Context context, long j16, boolean z16, String str, String str2, int i16, String str3, String str4, String str5, String str6, String str7, int i17) {
        r rVar = new r();
        rVar.f215597e = j16;
        rVar.f215598f = !z16;
        if (i16 == 0) {
            if (str2 == null) {
                m2.e("MicroMsg.FMessageProvider", "build fail, fmsgInfo msgContent is null, fmsgInfo.talker = " + str, null);
                return null;
            }
            rVar.f215593a = str3;
            rVar.f215596d = str4;
            if (i17 == 4) {
                rVar.f215594b = context.getString(R.string.b1s);
            } else if (i17 == 10 || i17 == 11) {
                FMsgGetNameEvent fMsgGetNameEvent = new FMsgGetNameEvent();
                n9 n9Var = fMsgGetNameEvent.f51577g;
                n9Var.f213653a = str5;
                n9Var.f213654b = str6;
                fMsgGetNameEvent.e();
                Object[] objArr = new Object[1];
                String str8 = fMsgGetNameEvent.f51578h.f213752a;
                boolean z17 = x8.f182599a;
                objArr[0] = str8 != null ? str8 : "";
                rVar.f215594b = context.getString(R.string.b1v, objArr);
            } else if (i17 == 31) {
                rVar.f215594b = context.getString(R.string.b24);
            } else if (i17 != 32) {
                switch (i17) {
                    case 58:
                    case a9.CTRL_INDEX /* 59 */:
                    case 60:
                        b8.i(str2);
                        rVar.f215594b = context.getString(R.string.b1t);
                        break;
                    default:
                        rVar.f215594b = context.getString(R.string.b1x);
                        break;
                }
            } else {
                rVar.f215594b = context.getString(R.string.b1y);
            }
        } else if (z16) {
            h8 h8VarF = h8.f(str2);
            rVar.f215600h = h8VarF.H;
            rVar.f215601i = h8VarF.I;
            rVar.f215593a = str3;
            rVar.f215596d = str4;
            if (str7 == null || str7.trim().equals("")) {
                rVar.f215594b = context.getString(R.string.hbd);
            } else {
                rVar.f215594b = str7;
            }
        } else if (i16 == 1 || i16 == 2 || i16 == 3) {
            u2 u2Var = da.f182036a;
            boolean z18 = (str2 == null ? -1 : str2.indexOf("<msg")) >= 0;
            if (z18) {
                h8 h8VarF2 = h8.f(str2);
                m2.j("MicroMsg.FMessageProvider", "fmsgTalker = %s, verifygetusernmae = %s, fmsgType = %s, fmsgContent = %s", str, h8VarF2.f183435a, Integer.valueOf(i16), str2);
                rVar.f215596d = h8VarF2.f183437c;
                String str9 = h8VarF2.f183440f;
                if (str9 == null || x8.K0(str9.trim())) {
                    rVar.f215594b = "";
                    m2.e("MicroMsg.FMessageProvider", "fmsgContent = %s", str2);
                } else {
                    rVar.f215594b = h8VarF2.f183440f;
                }
                rVar.f215600h = h8VarF2.H;
                rVar.f215601i = h8VarF2.I;
                rVar.f215593a = str;
            } else {
                rVar.f215593a = str;
                rVar.f215594b = str2;
                m2.j("MicroMsg.FMessageProvider", "fmsgTalker = %s, fmsgType = %s, fmsgContent = %s, isStartMsgXml = %s.", str, Integer.valueOf(i16), str2, Boolean.valueOf(z18));
            }
        } else {
            rVar.f215593a = str;
            rVar.f215594b = str2;
        }
        return rVar;
    }

    public static r b(Context context, t6 t6Var) {
        String str;
        String str2;
        String str3;
        String str4;
        dp3 dp3Var;
        int i16;
        String str5;
        long j16 = t6Var.systemRowid;
        boolean zD0 = t6Var.D0();
        String str6 = t6Var.field_talker;
        String str7 = t6Var.field_msgContent;
        int i17 = t6Var.field_type;
        String str8 = null;
        if (i17 == 0) {
            b8 b8VarI = b8.i(str7);
            str5 = b8VarI.f183259a;
            str = b8VarI.f183260b;
            str2 = b8VarI.f183266h;
            str3 = b8VarI.f183267i;
            str4 = null;
            dp3Var = null;
            i16 = b8VarI.f183265g;
        } else {
            dp3 dp3VarG = str7 != null ? h8.g(da.c(str7, "msg", null)) : null;
            if (zD0) {
                h8 h8VarF = h8.f(str7);
                String str9 = h8VarF.f183435a;
                String str10 = h8VarF.f183437c;
                str4 = h8VarF.f183440f;
                dp3Var = dp3VarG;
                i16 = 0;
                str5 = str9;
                str2 = null;
                str8 = h8VarF.C == 1 ? h8VarF.E : null;
                str = str10;
                str3 = null;
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                dp3Var = dp3VarG;
                i16 = 0;
                str5 = null;
            }
        }
        r rVarA = a(context, j16, zD0, str6, str7, i17, str5, str, str2, str3, str4, i16);
        rVarA.f215599g = str8;
        rVarA.f215602j = dp3Var;
        return rVarA;
    }

    public static r c(Context context, m9 m9Var) {
        String str = m9Var.field_talker;
        int i16 = m9Var.field_scene;
        r rVar = new r();
        rVar.f215597e = m9Var.systemRowid;
        int i17 = m9Var.field_isSend;
        rVar.f215598f = i17 == 1;
        rVar.f215593a = m9Var.field_sayhiuser;
        rVar.f215595c = i16;
        if (i17 == 1) {
            rVar.f215594b = m9Var.field_content;
        } else {
            h8 h8VarF = h8.f(m9Var.field_content);
            String str2 = h8VarF.f183440f;
            if (str2 == null || str2.trim().equals("")) {
                rVar.f215594b = context.getString(R.string.b26);
            } else {
                rVar.f215594b = h8VarF.f183440f;
            }
            rVar.f215596d = h8VarF.f183437c;
        }
        return rVar;
    }

    public static r d(Context context, z6 z6Var) {
        String str = z6Var.field_sayhiuser;
        int i16 = z6Var.field_scene;
        r rVar = new r();
        rVar.f215597e = z6Var.systemRowid;
        int i17 = z6Var.field_isSend;
        rVar.f215598f = i17 == 1;
        rVar.f215593a = str;
        rVar.f215595c = i16;
        if (i17 == 1) {
            rVar.f215594b = z6Var.field_content;
        } else {
            h8 h8VarF = h8.f(z6Var.field_content);
            String str2 = h8VarF.f183440f;
            if (str2 == null || str2.trim().equals("")) {
                rVar.f215594b = context.getString(R.string.b26);
            } else {
                rVar.f215594b = h8VarF.f183440f;
            }
            rVar.f215596d = h8VarF.f183437c;
        }
        return rVar;
    }

    public static d3 e(t6 t6Var) {
        d3 d3Var = new d3();
        if (t6Var == null) {
            return d3Var;
        }
        if (t6Var.field_type != 0) {
            h8 h8VarF = h8.f(t6Var.field_msgContent);
            d3 d3Var2 = new d3();
            d3Var2.c2(h8VarF.f183435a);
            d3Var2.u1(h8VarF.f183436b);
            d3Var2.U1(h8VarF.f183437c);
            d3Var2.W1(h8VarF.f183439e);
            d3Var2.X1(h8VarF.f183438d);
            d3Var2.g3(h8VarF.f183449o);
            d3Var2.h3(h8VarF.f183450p);
            d3Var2.c3(h8VarF.d());
            d3Var2.O2(h8VarF.a());
            return d3Var2;
        }
        b8 b8VarI = b8.i(t6Var.field_msgContent);
        d3 d3Var3 = new d3();
        d3Var3.c2(b8VarI.f183259a);
        d3Var3.u1(b8VarI.f183261c);
        d3Var3.U1(b8VarI.c());
        d3Var3.W1(b8VarI.f183263e);
        d3Var3.X1(b8VarI.f183262d);
        d3Var3.g3(b8VarI.f183273o);
        d3Var3.c3(b8VarI.f());
        d3Var3.O2(b8VarI.b());
        d3Var3.h3(b8VarI.f183274p);
        d3Var3.e2(b8VarI.f183275q);
        d3Var3.o3(b8VarI.f183276r);
        d3Var3.F2(b8VarI.f183283y);
        return d3Var3;
    }

    public static r[] f(Context context, t6[] t6VarArr) {
        t6 t6Var;
        if (t6VarArr != null && t6VarArr.length != 0 && (t6Var = t6VarArr[0]) != null) {
            String str = t6Var.field_talker;
        }
        if (t6VarArr == null || t6VarArr.length == 0) {
            m2.e("MicroMsg.FMessageProvider", "convert fmsg fail, fmsgList is null", null);
            return null;
        }
        int length = t6VarArr.length;
        r[] rVarArr = new r[length];
        for (int i16 = 0; i16 < length; i16++) {
            rVarArr[(length - i16) - 1] = b(context, t6VarArr[i16]);
        }
        return rVarArr;
    }

    public static r[] g(Context context, m9[] m9VarArr) {
        m9 m9Var;
        if (m9VarArr != null && m9VarArr.length != 0 && (m9Var = m9VarArr[0]) != null) {
            String str = m9Var.field_sayhiuser;
        }
        if (m9VarArr == null || m9VarArr.length == 0) {
            m2.e("MicroMsg.FMessageProvider", "convert shake fail, shakeList is null", null);
            return null;
        }
        int length = m9VarArr.length;
        r[] rVarArr = new r[length];
        for (int i16 = 0; i16 < length; i16++) {
            rVarArr[(length - i16) - 1] = c(context, m9VarArr[i16]);
        }
        return rVarArr;
    }

    public static r[] h(Context context, z6[] z6VarArr) {
        z6 z6Var;
        if (z6VarArr != null && z6VarArr.length != 0 && (z6Var = z6VarArr[0]) != null) {
            String str = z6Var.field_sayhiuser;
        }
        if (z6VarArr == null || z6VarArr.length == 0) {
            m2.e("MicroMsg.FMessageProvider", "convert lbs fail, lbsList is null", null);
            return null;
        }
        int length = z6VarArr.length;
        r[] rVarArr = new r[length];
        for (int i16 = 0; i16 < length; i16++) {
            rVarArr[(length - i16) - 1] = d(context, z6VarArr[i16]);
        }
        return rVarArr;
    }

    public static void k(String str, int i16, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        if (m2.k()) {
            boolean z16 = x8.f182599a;
            c4.b(true);
        } else {
            m2.j("MicroMsg.FMessageProviderKt", "tryToAddSayHiMsg called with: userName = " + str + ", addScene = " + i16 + " source:" + source, null);
        }
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            kotlinx.coroutines.l.d(lifecycleScope, p1.f293214a, null, new s(str, i16, null), 2, null);
        }
    }

    public q30 i() {
        LinkedList linkedList;
        dp3 dp3Var = this.f215602j;
        if (dp3Var == null || (linkedList = dp3Var.f397477e) == null || linkedList.isEmpty()) {
            return null;
        }
        return (q30) this.f215602j.f397477e.get(0);
    }

    public boolean j() {
        LinkedList linkedList;
        dp3 dp3Var = this.f215602j;
        return (dp3Var == null || (linkedList = dp3Var.f397477e) == null || linkedList.isEmpty()) ? false : true;
    }
}
