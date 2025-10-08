package xp2;

import android.content.Context;
import b32.a1;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCommentErrorEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import dl.wa;
import dz0.w6;
import eo4.e;
import kotlin.jvm.internal.o;
import lf0.g;
import pp2.f5;
import ql3.f;
import rg0.j1;
import tw4.u7;
import wq4.aj1;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a */
    public static final d f425846a = new d();

    public final boolean a(String business) {
        o.g(business, "business");
        int iB = b(business);
        m2.j("Finder.FinderSpamLogic", "checkFunctionSpam function spam action:" + iB + " business:" + business, null);
        if (iB == 0) {
            return false;
        }
        m(c(business));
        f.INSTANCE.idkeyStat(1264L, 3L, 1L, false);
        m2.j("Finder.FinderSpamLogic", "function spam ".concat(business), null);
        return true;
    }

    public final int b(String business) {
        o.g(business, "business");
        String strD = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().d("FinderSpamObject");
        m2.j("Finder.FinderSpamLogic", "getFunctionSpamAction " + strD, null);
        if (x8.K0(strD)) {
            return 0;
        }
        try {
            return new g(strD).b(business).optInt("action", 0);
        } catch (Exception unused) {
            m2.j("Finder.FinderSpamLogic", "getFunctionSpamAction spamValue " + strD, null);
            return 0;
        }
    }

    public final String c(String business) {
        o.g(business, "business");
        String strD = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().d("FinderSpamObject");
        if (x8.K0(strD)) {
            return "";
        }
        try {
            String strOptString = new g(strD).b(business).optString("tip", "");
            o.f(strOptString, "optString(...)");
            return strOptString;
        } catch (Exception unused) {
            m2.j("Finder.FinderSpamLogic", "getFunctionSpamTip spamValue " + strD, null);
            return "";
        }
    }

    public final void d(int i16, int i17, String str) {
        if (i16 == 4 && i17 == -4010) {
            if (str != null) {
                f425846a.m(str);
            }
            f.INSTANCE.idkeyStat(1264L, 4L, 1L, false);
        }
    }

    public final void e(int i16, int i17, String str) {
        if (i16 == 4) {
            if ((i17 == -5300 || i17 == -5000) && str != null) {
                f425846a.m(str);
            }
        }
    }

    public final void f(int i16, int i17, String str) {
        if (i16 == 4 && i17 == -4013 && str != null) {
            f425846a.m(str);
            FinderCommentErrorEvent finderCommentErrorEvent = new FinderCommentErrorEvent();
            wa waVar = finderCommentErrorEvent.f51612g;
            waVar.f214459a = i17;
            waVar.f214460b = str;
            finderCommentErrorEvent.e();
        }
    }

    public final void g(int i16, int i17, String str) {
        if (i16 == 4 && i17 == -4005) {
            if (str != null) {
                f425846a.m(str);
            }
            f.INSTANCE.idkeyStat(1264L, 5L, 1L, false);
        }
    }

    public final void h(int i16, int i17, String str) {
        if (i16 == 4) {
            if (i17 == -5800) {
                String string = a3.f181960a.getString(R.string.ctn);
                o.f(string, "getString(...)");
                m(string);
                return;
            }
            d dVar = f425846a;
            if (i17 == -4017) {
                if (str != null) {
                    dVar.m(str);
                }
                f.INSTANCE.idkeyStat(1264L, 2L, 1L, false);
            } else if (i17 == -5002) {
                if (str != null) {
                    dVar.o(str);
                }
                f.INSTANCE.idkeyStat(1264L, 1L, 1L, false);
            } else if (i17 == -5001) {
                if (str != null) {
                    dVar.n(str);
                }
                f.INSTANCE.idkeyStat(1264L, 1L, 1L, false);
            } else if (i17 == -4007) {
                if (str != null) {
                    dVar.m(str);
                }
                f.INSTANCE.idkeyStat(1264L, 1L, 1L, false);
            } else if (i17 == -4006) {
                if (str != null) {
                    dVar.m(str);
                }
                f.INSTANCE.idkeyStat(1264L, 0L, 1L, false);
            }
        }
    }

    public final void i(int i16, int i17, String str) {
        if (i16 == 4 && i17 == -4019) {
            if (str != null) {
                f425846a.m(str);
            }
            f.INSTANCE.idkeyStat(1264L, 6L, 1L, false);
        }
    }

    public final boolean j(int i16, int i17, aj1 aj1Var) {
        if (i16 != 4) {
            return false;
        }
        if (i17 != -200046) {
            switch (i17) {
                case -200012:
                case -200011:
                case -200010:
                case -200009:
                case -200008:
                    break;
                default:
                    return false;
            }
        }
        if (aj1Var == null) {
            return false;
        }
        int integer = aj1Var.getInteger(0);
        if (integer == 1) {
            d dVar = f425846a;
            String string = aj1Var.getString(1);
            dVar.m(string != null ? string : "");
        } else {
            if (integer != 3) {
                return false;
            }
            Context context = a3.f181960a;
            String string2 = aj1Var.getString(1);
            u7.m(context, string2 != null ? string2 : "");
        }
        return true;
    }

    public final void k(Context context, int i16, int i17, g gVar) {
        if (i16 == 1) {
            return;
        }
        String strOptString = gVar.a("link_h5").optString("link");
        g gVarA = gVar.a("toast_config");
        String strOptString2 = gVarA.optString("msg");
        String strOptString3 = gVarA.optString("cancel");
        String strOptString4 = gVarA.optString("confirm");
        r1 r1Var = new r1(context);
        r1Var.g(strOptString2);
        r1Var.a(true);
        r1Var.j(strOptString3);
        r1Var.n(strOptString4);
        r1Var.b(new a(strOptString, i17, context));
        r1Var.o();
    }

    public final void l(Context context, int i16, int i17, g gVar) {
        g gVarB = gVar.b("link_lite_app");
        if (gVarB == null) {
            return;
        }
        String strOptString = gVarB.optString(ConstantsKinda.INTENT_LITEAPP_APPID);
        String strOptString2 = gVarB.optString(WxaLiteAppInfo.KEY_PAGE);
        String strOptString3 = gVarB.optString("query");
        String strOptString4 = gVarB.optString("default_url");
        ((f5) n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        o.d(strOptString);
        o.d(strOptString2);
        o.d(strOptString3);
        o.d(strOptString4);
        a1Var.F(context, strOptString, strOptString2, strOptString3, strOptString4);
    }

    public final void m(String errMsg) {
        o.g(errMsg, "errMsg");
        r1 r1Var = new r1(((w6) ((f5) n0.c(f5.class))).Xg());
        r1Var.g(errMsg);
        r1Var.m(R.string.l_e);
        r1Var.a(true);
        r1Var.l(b.f425843a);
        r1Var.o();
    }

    public final void n(String str) {
        Context contextXg = ((w6) ((f5) n0.c(f5.class))).Xg();
        try {
            m2.j("Finder.FinderSpamLogic", "[showSpamDialogWithH5] json = " + str, null);
            g gVar = new g(str);
            String strOptString = gVar.optString("msg");
            String strOptString2 = gVar.optString("cancel");
            String strOptString3 = gVar.optString("confirm");
            String strOptString4 = gVar.optString("confirm_link");
            r1 r1Var = new r1(contextXg);
            r1Var.g(strOptString);
            r1Var.a(true);
            r1Var.j(strOptString2);
            r1Var.n(strOptString3);
            r1Var.b(new c(strOptString4, contextXg));
            r1Var.o();
        } catch (Exception e16) {
            m2.j("Finder.FinderSpamLogic", "[showSpamDialogWithH5] catch exception:" + e16.getMessage(), null);
        }
    }

    public final void o(String str) {
        Context contextXg = ((w6) ((f5) n0.c(f5.class))).Xg();
        try {
            m2.j("Finder.FinderSpamLogic", "[showSpamDialogWithJumpErrMsg] json = " + str, null);
            g gVar = new g(str);
            int i16 = gVar.getInt("show_type");
            int i17 = gVar.getInt("link_type");
            d dVar = f425846a;
            if (i17 == 1) {
                dVar.k(contextXg, i16, i17, gVar);
            } else if (i17 == 2) {
                dVar.l(contextXg, i16, i17, gVar);
            }
        } catch (Exception e16) {
            m2.j("Finder.FinderSpamLogic", "[showSpamDialogWithJumpErrMsg] catch exception:" + e16.getMessage(), null);
        }
    }
}
