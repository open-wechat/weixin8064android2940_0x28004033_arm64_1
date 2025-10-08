package ff4;

import af4.s;
import ah0.b0;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.r1;
import java.math.BigDecimal;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import rg0.j1;
import tw4.e1;
import wq4.bq3;
import wq4.fy4;
import wq4.yf5;
import x90.x;

/* loaded from: classes10.dex */
public abstract class h {

    /* renamed from: a */
    public static long f228729a;

    public static final void a(Context context, fy4 fy4Var, df4.b bVar) {
        if (fy4Var != null) {
            int i16 = fy4Var.f399496e;
            if (i16 == 1) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", fy4Var.f399497f);
                r1.W(context, intent);
            } else if (i16 == 2) {
                r1.d0(fy4Var.f399498g, fy4Var.f399499h, 0, 1188);
            }
            if (bVar != null) {
                bVar.a(fy4Var);
            }
        }
    }

    public static final void b(TextView textView, String text) {
        o.g(textView, "textView");
        o.g(text, "text");
        textView.setText(text);
        ((w90.e) ((x) n0.c(x.class))).getClass();
        textView.setText(a0.p(textView, 1, false, null));
        textView.setClickable(true);
        textView.setOnTouchListener(new w0());
    }

    public static final double c(String d16, String d26, int i16) {
        String string;
        o.g(d16, "d1");
        o.g(d26, "d2");
        try {
            int length = d16.length() - 1;
            int i17 = 0;
            boolean z16 = false;
            while (i17 <= length) {
                boolean z17 = o.i(d16.charAt(!z16 ? i17 : length), 32) <= 0;
                if (z16) {
                    if (!z17) {
                        break;
                    }
                    length--;
                } else if (z17) {
                    i17++;
                } else {
                    z16 = true;
                }
            }
            if (x8.F(d16.subSequence(i17, length + 1).toString(), 0.0d) == 0.0d) {
                string = "0";
            } else {
                int length2 = d16.length() - 1;
                int i18 = 0;
                boolean z18 = false;
                while (i18 <= length2) {
                    boolean z19 = o.i(d16.charAt(!z18 ? i18 : length2), 32) <= 0;
                    if (z18) {
                        if (!z19) {
                            break;
                        }
                        length2--;
                    } else if (z19) {
                        i18++;
                    } else {
                        z18 = true;
                    }
                }
                string = d16.subSequence(i18, length2 + 1).toString();
            }
            BigDecimal bigDecimal = new BigDecimal(string);
            int length3 = d26.length() - 1;
            int i19 = 0;
            boolean z26 = false;
            while (i19 <= length3) {
                boolean z27 = o.i(d26.charAt(!z26 ? i19 : length3), 32) <= 0;
                if (z26) {
                    if (!z27) {
                        break;
                    }
                    length3--;
                } else if (z27) {
                    i19++;
                } else {
                    z26 = true;
                }
            }
            return bigDecimal.divide(new BigDecimal(d26.subSequence(i19, length3 + 1).toString()), 5, i16).doubleValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.WeCoinUtils", e16, "", new Object[0]);
            return 0.0d;
        }
    }

    public static final int d(int i16) {
        switch (i16) {
            case 0:
                return 2;
            case 1:
            case 2:
                return 1;
            case 3:
            case 4:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                return 1 + s.a(i16);
            case 5:
            case 7:
            default:
                return -1;
        }
    }

    public static final void e(Context context, df4.a aVar, DialogInterface.OnClickListener onClickListener) {
        o.g(context, "context");
        if (aVar != null) {
            if (aVar.f210938a == 0 && aVar.f210939b == 0) {
                return;
            }
            String str = aVar.f210940c;
            if (str == null || str.length() == 0) {
                e1.D(context, context.getString(R.string.l9p), "", context.getString(R.string.l9_), false, onClickListener);
            } else {
                e1.D(context, aVar.f210940c, "", context.getString(R.string.l9_), false, onClickListener);
            }
        }
    }

    public static final void f(Context context, bq3 bq3Var, df4.b bVar) {
        o.g(context, "context");
        if (bq3Var != null) {
            int i16 = bq3Var.f395828g;
            if (i16 == 1) {
                e1.D(context, bq3Var.f395825d, "", bq3Var.f395826e.f399495d, false, new c(context, bq3Var, bVar));
            } else {
                if (i16 != 2) {
                    return;
                }
                e1.B(context, bq3Var.f395825d, "", bq3Var.f395827f.f399495d, bq3Var.f395826e.f399495d, false, new d(context, bq3Var, bVar), new e(context, bq3Var, bVar));
            }
        }
    }

    public static final boolean g(com.tencent.mm.modelbase.f callback) {
        com.tencent.mm.protobuf.f fVar;
        o.g(callback, "callback");
        return (callback.f66520a == 0 && callback.f66521b == 0 && (fVar = callback.f66523d) != null && ((yf5) fVar).BaseResponse != null && ((yf5) fVar).BaseResponse.f403044d == 0) ? false : true;
    }

    public static final boolean h(com.tencent.mm.modelbase.f callback) {
        o.g(callback, "callback");
        return (callback.f66520a == 0 && callback.f66521b == 0) ? false : true;
    }

    public static final long i() {
        Object objM = j1.u().d().m(y2.USERINFO_WECOIN_BALANCE_LONG_SYNC, 0L);
        o.e(objM, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objM).longValue();
    }

    public static final int j(String d16, String d26) {
        o.g(d16, "d1");
        o.g(d26, "d2");
        try {
            double dF = x8.F(d16, 0.0d);
            double dF2 = x8.F(d26, 0.0d);
            boolean z16 = true;
            if (dF == 0.0d) {
                d16 = "0";
            }
            BigDecimal bigDecimal = new BigDecimal(d16);
            if (dF2 != 0.0d) {
                z16 = false;
            }
            if (z16) {
                d26 = "0";
            }
            return bigDecimal.multiply(new BigDecimal(d26)).intValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.WeCoinUtils", e16, "", new Object[0]);
            return 0;
        }
    }

    public static final void k(String tag, com.tencent.mm.protobuf.f originObj) {
        o.g(tag, "tag");
        o.g(originObj, "originObj");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = b0.b(originObj);
        } catch (Exception e16) {
            StringBuilder sb6 = new StringBuilder("printPbLog account exception, error: ");
            sb6.append(e16.getMessage());
            sb6.append(", stack trace: ");
            boolean z16 = x8.f182599a;
            sb6.append(c4.c(e16));
            m2.e("MicroMsg.WeCoinUtils", sb6.toString(), null);
        }
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        m2.j(tag, string, null);
    }

    public static final void l(long j16) {
        j1.u().d().x(y2.USERINFO_WECOIN_BALANCE_LONG_SYNC, Long.valueOf(j16));
    }

    public static final void m(TextView textView, int i16) {
        o.g(textView, "textView");
        textView.setTextSize(1, i16);
    }
}
