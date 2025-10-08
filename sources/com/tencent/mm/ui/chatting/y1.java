package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletQueryAAStatusEvent;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class y1 {
    public static int a(rn0.q qVar, boolean z16) {
        if (qVar == null || qVar.f347501y1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtil", "content == null || content.c2cNewAAType <= 0", null);
            return -8868722;
        }
        String str = qVar.f347497x1;
        WalletQueryAAStatusEvent walletQueryAAStatusEvent = new WalletQueryAAStatusEvent();
        walletQueryAAStatusEvent.f52308g.f214140a = str;
        walletQueryAAStatusEvent.e();
        int i16 = walletQueryAAStatusEvent.f52309h.f214199a;
        if (i16 == 4 && qVar.f347501y1 == 5) {
            return -12479656;
        }
        if (i16 != 3 && i16 != 2 && i16 != 4) {
            x1 x1VarE = e(qVar);
            int i17 = qVar.f347501y1;
            long j16 = x1VarE.f193287e;
            int i18 = x1VarE.f193286d;
            int i19 = x1VarE.f193285c;
            int i26 = x1VarE.f193283a;
            int i27 = x1VarE.f193284b;
            if (i17 == 2 || i17 == 3) {
                if (i26 == 1 || z16) {
                    if (i27 > 0 && i19 >= 0 && i18 >= 0) {
                        if (i27 == 1 || i27 == 2) {
                            return -12479656;
                        }
                    }
                } else if (i26 == 2 && i27 > 0 && j16 >= 0 && i27 == 1) {
                    return -12479656;
                }
            } else if (i17 == 5) {
                if (i26 == 1 || z16) {
                    if (i27 <= 0 || i19 < 0 || i18 < 0) {
                        return -8868722;
                    }
                    if (i27 == 1 || i27 == 2) {
                        return -12479656;
                    }
                } else {
                    if (i26 != 2) {
                        int i28 = f(qVar).f193284b;
                        if (i28 > 0) {
                            return ((i28 == 1 || i28 == 2 || i28 == 3) && !qVar.D1) ? -12479656 : -8868722;
                        }
                        return -8868722;
                    }
                    if (i27 > 0 && j16 >= 0 && i27 == 1) {
                        return -12479656;
                    }
                }
            }
            return -8868722;
        }
        return -8868722;
    }

    public static float b(rn0.q qVar, boolean z16, boolean z17) {
        if (qVar == null || qVar.f347501y1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtil", "content == null || content.c2cNewAAType <= 0", null);
            return 0.3f;
        }
        String str = qVar.f347497x1;
        WalletQueryAAStatusEvent walletQueryAAStatusEvent = new WalletQueryAAStatusEvent();
        walletQueryAAStatusEvent.f52308g.f214140a = str;
        walletQueryAAStatusEvent.e();
        int i16 = walletQueryAAStatusEvent.f52309h.f214199a;
        if (i16 == 4 && qVar.f347501y1 == 5) {
            return z17 ? 0.5f : 0.8f;
        }
        if (i16 != 3 && i16 != 2 && i16 != 4) {
            x1 x1VarE = e(qVar);
            int i17 = qVar.f347501y1;
            long j16 = x1VarE.f193287e;
            int i18 = x1VarE.f193286d;
            int i19 = x1VarE.f193285c;
            int i26 = x1VarE.f193283a;
            int i27 = x1VarE.f193284b;
            if (i17 == 2 || i17 == 3) {
                if (i26 == 1 || z16) {
                    if (i27 > 0 && i19 >= 0 && i18 >= 0) {
                        if (i27 == 1 || i27 == 2) {
                            return z17 ? 0.5f : 0.8f;
                        }
                    }
                } else if (i26 == 2 && i27 > 0 && j16 >= 0 && i27 == 1) {
                    return z17 ? 0.5f : 0.8f;
                }
            } else if (i17 == 5) {
                if (i26 == 1 || z16) {
                    if (i27 <= 0 || i19 < 0 || i18 < 0) {
                        return 0.3f;
                    }
                    if (i27 == 1 || i27 == 2) {
                        return z17 ? 0.5f : 0.8f;
                    }
                } else {
                    if (i26 != 2) {
                        int i28 = f(qVar).f193284b;
                        if (i28 <= 0) {
                            return 0.3f;
                        }
                        if ((i28 == 1 || i28 == 2 || i28 == 3) && !qVar.D1) {
                            return z17 ? 0.5f : 0.8f;
                        }
                        return 0.3f;
                    }
                    if (i27 > 0 && j16 >= 0 && i27 == 1) {
                        return z17 ? 0.5f : 0.8f;
                    }
                }
            }
            return 0.3f;
        }
        return 0.3f;
    }

    public static int c(rn0.q qVar, boolean z16) {
        if (qVar == null || qVar.f347501y1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtil", "content == null || content.c2cNewAAType <= 0", null);
            return z16 ? R.drawable.k : R.drawable.i;
        }
        String str = qVar.f347497x1;
        WalletQueryAAStatusEvent walletQueryAAStatusEvent = new WalletQueryAAStatusEvent();
        walletQueryAAStatusEvent.f52308g.f214140a = str;
        walletQueryAAStatusEvent.e();
        int i16 = walletQueryAAStatusEvent.f52309h.f214199a;
        if (i16 == 4 && qVar.f347501y1 == 5) {
            return qVar.D1 ? z16 ? R.drawable.k : R.drawable.i : z16 ? R.drawable.j : R.drawable.h;
        }
        if (i16 == 3 || i16 == 2 || i16 == 4) {
            return z16 ? R.drawable.k : R.drawable.i;
        }
        x1 x1VarE = e(qVar);
        int i17 = qVar.f347501y1;
        long j16 = x1VarE.f193287e;
        int i18 = x1VarE.f193286d;
        int i19 = x1VarE.f193285c;
        int i26 = x1VarE.f193283a;
        int i27 = x1VarE.f193284b;
        if (i17 == 2 || i17 == 3) {
            if (i26 == 1 || z16) {
                if (i27 <= 0 || i19 < 0 || i18 < 0) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
                if (i27 == 1 || i27 == 2) {
                    return z16 ? R.drawable.j : R.drawable.h;
                }
                if (i27 == 3 || i27 == 4) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
            } else {
                if (i26 != 2) {
                    return i26 == 3 ? z16 ? R.drawable.k : R.drawable.i : z16 ? R.drawable.k : R.drawable.i;
                }
                if (i27 <= 0 || j16 < 0) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
                if (i27 == 1) {
                    return z16 ? R.drawable.j : R.drawable.h;
                }
                if (i27 == 2 || i27 == 3 || i27 == 4) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
            }
        } else if (i17 == 5) {
            if (i26 == 1 || z16) {
                if (i27 <= 0 || i19 < 0 || i18 < 0) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
                if (i27 == 1 || i27 == 2) {
                    return z16 ? R.drawable.j : R.drawable.h;
                }
                if (i27 == 3 || i27 == 4) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
            } else if (i26 != 2) {
                int i28 = f(qVar).f193284b;
                if (i28 <= 0) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
                if (i28 == 1 || i28 == 2 || i28 == 3) {
                    return qVar.D1 ? z16 ? R.drawable.k : R.drawable.i : z16 ? R.drawable.j : R.drawable.h;
                }
                if (i28 == 4) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
            } else {
                if (i27 <= 0 || j16 < 0) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
                if (i27 == 1) {
                    return z16 ? R.drawable.j : R.drawable.h;
                }
                if (i27 == 2 || i27 == 3 || i27 == 4) {
                    return z16 ? R.drawable.k : R.drawable.i;
                }
            }
        }
        return z16 ? R.drawable.k : R.drawable.i;
    }

    public static int d(rn0.q qVar, boolean z16) {
        if (qVar == null || qVar.f347501y1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtil", "content == null || content.c2cNewAAType <= 0", null);
            return R.raw.c2c_aa_icon_close;
        }
        x1 x1VarE = e(qVar);
        int i16 = qVar.f347501y1;
        long j16 = x1VarE.f193287e;
        int i17 = x1VarE.f193286d;
        int i18 = x1VarE.f193285c;
        int i19 = x1VarE.f193283a;
        int i26 = x1VarE.f193284b;
        if (i16 == 2 || i16 == 3) {
            if (i19 == 1 || z16) {
                return (i26 <= 0 || i18 < 0 || i17 < 0) ? R.raw.c2c_aa_icon_close : (i26 == 1 || i26 == 2) ? R.raw.c2c_aa_icon_default : i26 != 3 ? R.raw.c2c_aa_icon_close : R.raw.c2c_aa_icon_check;
            }
            if (i19 != 2 || i26 <= 0 || j16 < 0) {
                return R.raw.c2c_aa_icon_close;
            }
            if (i26 == 1) {
                return R.raw.c2c_aa_icon_default;
            }
            if (i26 == 2 || i26 == 3) {
                return R.raw.c2c_aa_icon_check;
            }
        } else if (i16 == 5) {
            if (i19 == 1 || z16) {
                if (i26 <= 0 || i18 < 0 || i17 < 0) {
                    return R.raw.c2c_aa_icon_close;
                }
                if (i26 == 1 || i26 == 2) {
                    return R.raw.c2c_aa_icon_default;
                }
                if (i26 == 3) {
                    return R.raw.c2c_aa_icon_check;
                }
            } else {
                if (i19 != 2) {
                    int i27 = f(qVar).f193284b;
                    return i27 > 0 ? ((i27 == 1 || i27 == 2 || i27 == 3) && !qVar.D1) ? R.raw.c2c_aa_icon_default : R.raw.c2c_aa_icon_close : R.raw.c2c_aa_icon_close;
                }
                if (i26 <= 0 || j16 < 0) {
                    return R.raw.c2c_aa_icon_close;
                }
                if (i26 == 1) {
                    return R.raw.c2c_aa_icon_default;
                }
                if (i26 == 2 || i26 == 3) {
                    return R.raw.c2c_aa_icon_check;
                }
            }
        }
        return R.raw.c2c_aa_icon_close;
    }

    public static x1 e(rn0.q qVar) {
        String strS = nt0.w1.s();
        int i16 = qVar.f347501y1;
        if (i16 == 2 || i16 == 3 || i16 == 5) {
            if (!com.tencent.mm.sdk.platformtools.x8.L0(qVar.B1)) {
                Iterator it = ((ArrayList) qVar.B1).iterator();
                while (it.hasNext()) {
                    String[] strArrSplit = ((String) it.next()).split(",");
                    if (strArrSplit.length == 4 && strArrSplit[0].equals(strS)) {
                        return new x1(1, com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[1], -1), com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[2], -1), com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[3], -1));
                    }
                }
            }
            if (!com.tencent.mm.sdk.platformtools.x8.L0(qVar.C1)) {
                Iterator it5 = ((ArrayList) qVar.C1).iterator();
                while (it5.hasNext()) {
                    String[] strArrSplit2 = ((String) it5.next()).split(",");
                    if (strArrSplit2.length == 3 && strArrSplit2[0].equals(strS)) {
                        return new x1(2, com.tencent.mm.sdk.platformtools.x8.O(strArrSplit2[2], -1), com.tencent.mm.sdk.platformtools.x8.U(strArrSplit2[1], -1L));
                    }
                }
            }
        }
        return new x1(3);
    }

    public static x1 f(rn0.q qVar) {
        int i16 = qVar.f347501y1;
        if ((i16 == 2 || i16 == 3 || i16 == 5) && !com.tencent.mm.sdk.platformtools.x8.L0(qVar.B1)) {
            Iterator it = ((ArrayList) qVar.B1).iterator();
            while (it.hasNext()) {
                String[] strArrSplit = ((String) it.next()).split(",");
                if (strArrSplit.length == 4) {
                    return new x1(1, com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[1], -1), com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[2], -1), com.tencent.mm.sdk.platformtools.x8.O(strArrSplit[3], -1));
                }
            }
        }
        return new x1(3);
    }

    public static String g(rn0.q qVar, boolean z16) {
        if (qVar == null || qVar.f347501y1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtil", "content == null || content.c2cNewAAType <= 0", null);
            return z16 ? qVar.f347445k1 : qVar.f347449l1;
        }
        x1 x1VarE = e(qVar);
        String str = qVar.f347497x1;
        WalletQueryAAStatusEvent walletQueryAAStatusEvent = new WalletQueryAAStatusEvent();
        walletQueryAAStatusEvent.f52308g.f214140a = str;
        walletQueryAAStatusEvent.e();
        int i16 = qVar.f347501y1;
        long j16 = x1VarE.f193287e;
        int i17 = x1VarE.f193286d;
        int i18 = x1VarE.f193285c;
        int i19 = x1VarE.f193283a;
        int i26 = x1VarE.f193284b;
        if (i16 == 2 || i16 == 3) {
            if (i19 == 1 || z16) {
                if (i26 <= 0 || i18 < 0 || i17 < 0) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.am);
                }
                if (i26 == 1) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.an);
                }
                if (i26 == 2) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ak, Integer.valueOf(i18 - i17));
                }
                if (i26 == 3) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ai);
                }
                if (i26 == 4) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.am);
                }
            } else {
                if (i19 != 2) {
                    return i19 == 3 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag);
                }
                if (i26 <= 0 || j16 < 0) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag);
                }
                if (i26 == 1) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ae, Float.valueOf(j16 / 100.0f));
                }
                if (i26 == 2) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ad, Float.valueOf(j16 / 100.0f));
                }
                if (i26 == 3) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ah, Float.valueOf(j16 / 100.0f));
                }
                if (i26 == 4) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag);
                }
            }
        } else if (i16 == 5) {
            if (i19 == 1 || z16) {
                if (i26 <= 0 || i18 < 0 || i17 < 0) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.am);
                }
                if (i26 == 1) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.an);
                }
                if (i26 == 2) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.al, Integer.valueOf(i17));
                }
                if (i26 == 3) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ai);
                }
                if (i26 == 4) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.am);
                }
            } else if (i19 != 2) {
                int i27 = f(qVar).f193284b;
                if (i27 <= 0) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag);
                }
                if (i27 == 1 || i27 == 2 || i27 == 3) {
                    return qVar.D1 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.aj);
                }
                if (i27 == 4) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag);
                }
            } else {
                if (i26 <= 0 || j16 < 0) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag);
                }
                if (i26 == 1) {
                    return qVar.D1 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.af) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ae, Float.valueOf(j16 / 100.0f));
                }
                if (i26 == 2) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ad, Float.valueOf(j16 / 100.0f));
                }
                if (i26 == 3) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ah, Float.valueOf(j16 / 100.0f));
                }
                if (i26 == 4) {
                    return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ag);
                }
            }
        }
        return z16 ? qVar.f347445k1 : qVar.f347449l1;
    }

    public static int h(int i16, int i17, boolean z16) {
        return i16 == 5 ? z16 ? R.drawable.k9 : R.drawable.k6 : i16 == 4 ? z16 ? R.drawable.k9 : R.drawable.k6 : i16 == 3 ? i17 == 2 ? z16 ? R.drawable.k9 : R.drawable.k6 : z16 ? R.drawable.k8 : R.drawable.k5 : z16 ? R.drawable.k8 : R.drawable.k5;
    }

    public static String i(int i16, int i17, int i18, boolean z16, boolean z17, String str, rn0.q qVar, TextView textView) {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        rn0.c cVar = (rn0.c) qVar.x(rn0.c.class);
        String str2 = cVar.f347228n;
        if (i17 == 5) {
            return context.getString(R.string.gji);
        }
        if (i16 == 1) {
            return i17 == 4 ? i18 == 2 ? context.getString(R.string.gjj) : context.getString(R.string.gje) : (i17 == 3 && i18 == 2) ? context.getString(R.string.gjj) : "";
        }
        if (i16 == 0) {
            if (i17 != 4) {
                return (i17 == 3 && !z16 && i18 == 2) ? context.getString(R.string.gjj) : "";
            }
            if (z16) {
                return context.getString(R.string.gje);
            }
            if (z17 && i18 != 2) {
                return context.getString(R.string.gje);
            }
            return context.getString(R.string.gjj);
        }
        if (i16 == 3 && !com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str3 = cVar.f347228n;
            ((o53.a) u0Var).getClass();
            String strD = nt0.x1.d(str3, str);
            if (i17 == 4) {
                return context.getString(R.string.gjh, strD);
            }
            String string = context.getString(R.string.gjf, strD);
            if (textView == null) {
                return string + context.getString(R.string.gjg);
            }
            if (textView.getWidth() <= 0) {
                is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 150);
            }
            return string + context.getString(R.string.gjg);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(cVar.f347228n)) {
            return i17 == 4 ? (!z17 || (z16 && i18 == 2)) ? context.getString(R.string.gjj) : context.getString(R.string.gje) : (i17 == 3 && i18 == 2 && !z16) ? context.getString(R.string.gjj) : "";
        }
        p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
        String str4 = cVar.f347228n;
        ((o53.a) u0Var2).getClass();
        String strD2 = nt0.x1.d(str4, str);
        if (i17 == 4) {
            return context.getString(R.string.gjj);
        }
        String string2 = context.getString(R.string.gjf, strD2);
        if (textView == null) {
            return string2 + context.getString(R.string.gjg);
        }
        if (textView.getWidth() <= 0) {
            is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 150);
        }
        return string2 + context.getString(R.string.gjg);
    }

    public static int j(int i16, int i17, boolean z16) {
        return i16 == 5 ? z16 ? R.drawable.an2 : R.drawable.am8 : i16 == 4 ? z16 ? R.drawable.an2 : R.drawable.am8 : i16 == 3 ? i17 == 2 ? z16 ? R.drawable.an2 : R.drawable.am8 : z16 ? R.drawable.an1 : R.drawable.am7 : z16 ? R.drawable.an1 : R.drawable.am7;
    }

    public static int k(int i16, int i17, boolean z16) {
        if (i16 == 5 || i16 == 4) {
            return R.drawable.cap;
        }
        if (i16 == 3 && i17 == 2 && !z16) {
            return R.drawable.cap;
        }
        return -1;
    }
}
