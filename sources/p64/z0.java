package p64;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Random;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class z0 {

    /* renamed from: a */
    public static final z0 f325517a = new z0();

    /* renamed from: b */
    public static final Pattern f325518b;

    static {
        String strFa = "#([^\\n\\s\\t#@\\,\uff0c\\.\u3002]{1,32})";
        if (s44.r1.f()) {
            strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_text_state_topic_separator_list_and, "#([^\\n\\s\\t#@\\,\uff0c\\.\u3002]{1,32})", true);
        }
        f325518b = Pattern.compile(strFa);
    }

    public final String a(int i16) {
        return i16 == R.raw.text_state_default_image_1_filled_colorful ? "text_state_default_image_1" : i16 == R.raw.text_state_default_image_2_filled_colorful ? "text_state_default_image_2" : i16 == R.raw.text_state_default_image_3_filled_colorful ? "text_state_default_image_3" : i16 == R.raw.text_state_default_image_4_filled_colorful ? "text_state_default_image_4" : i16 == R.raw.text_state_default_image_5_filled_colorful ? "text_state_default_image_5" : i16 == R.raw.text_state_default_image_6_filled_colorful ? "text_state_default_image_6" : i16 == R.raw.text_state_default_image_7_filled_colorful ? "text_state_default_image_7" : i16 == R.raw.text_state_default_image_8_filled_colorful ? "text_state_default_image_8" : i16 == R.raw.text_state_default_image_9_filled_colorful ? "text_state_default_image_9" : i16 == R.raw.text_state_default_image_10_filled_colorful ? "text_state_default_image_10" : (i16 != R.raw.text_state_default_image_11_filled_colorful && i16 == R.raw.text_state_default_image_12_filled_colorful) ? "text_state_default_image_12" : "text_state_default_image_11";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final int b(String str) {
        if (str == null) {
            return R.raw.text_state_default_image_11_filled_colorful;
        }
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -1083859711:
                if (!str.equals("text_state_default_image_10")) {
                }
                break;
            case -1083859710:
                str.equals("text_state_default_image_11");
                break;
            case -1083859709:
                if (!str.equals("text_state_default_image_12")) {
                }
                break;
            default:
                switch (iHashCode) {
                    case 1073415439:
                        if (!str.equals("text_state_default_image_1")) {
                        }
                        break;
                    case 1073415440:
                        if (!str.equals("text_state_default_image_2")) {
                        }
                        break;
                    case 1073415441:
                        if (!str.equals("text_state_default_image_3")) {
                        }
                        break;
                    case 1073415442:
                        if (!str.equals("text_state_default_image_4")) {
                        }
                        break;
                    case 1073415443:
                        if (!str.equals("text_state_default_image_5")) {
                        }
                        break;
                    case 1073415444:
                        if (!str.equals("text_state_default_image_6")) {
                        }
                        break;
                    case 1073415445:
                        if (!str.equals("text_state_default_image_7")) {
                        }
                        break;
                    case 1073415446:
                        if (!str.equals("text_state_default_image_8")) {
                        }
                        break;
                    case 1073415447:
                        if (!str.equals("text_state_default_image_9")) {
                        }
                        break;
                }
        }
        return R.raw.text_state_default_image_11_filled_colorful;
    }

    public final int c() {
        int iE = e();
        m2.j("MicroMsg.TextStatus.TextStatusPostUtil", "getDefaultEditBackground :" + iE, null);
        switch (iE) {
            case 1:
                return R.raw.text_state_default_image_1_filled_colorful;
            case 2:
                return R.raw.text_state_default_image_2_filled_colorful;
            case 3:
                return R.raw.text_state_default_image_3_filled_colorful;
            case 4:
                return R.raw.text_state_default_image_4_filled_colorful;
            case 5:
                return R.raw.text_state_default_image_5_filled_colorful;
            case 6:
                return R.raw.text_state_default_image_6_filled_colorful;
            case 7:
                return R.raw.text_state_default_image_7_filled_colorful;
            case 8:
                return R.raw.text_state_default_image_8_filled_colorful;
            case 9:
                return R.raw.text_state_default_image_9_filled_colorful;
            case 10:
                return R.raw.text_state_default_image_10_filled_colorful;
            case 11:
            default:
                return R.raw.text_state_default_image_11_filled_colorful;
            case 12:
                return R.raw.text_state_default_image_12_filled_colorful;
        }
    }

    public final String d() {
        switch (e()) {
            case 1:
                return "text_state_default_image_1";
            case 2:
                return "text_state_default_image_2";
            case 3:
                return "text_state_default_image_3";
            case 4:
                return "text_state_default_image_4";
            case 5:
                return "text_state_default_image_5";
            case 6:
                return "text_state_default_image_6";
            case 7:
                return "text_state_default_image_7";
            case 8:
                return "text_state_default_image_8";
            case 9:
                return "text_state_default_image_9";
            case 10:
                return "text_state_default_image_10";
            case 11:
            default:
                return "text_state_default_image_11";
            case 12:
                return "text_state_default_image_12";
        }
    }

    public final int e() {
        return (((int) (System.currentTimeMillis() % 12)) + new Random(rg0.j1.b().h()).nextInt(12)) % 12;
    }

    public final long f(long j16) {
        return u44.c.f369894a.b() ? j16 | 16 : (j16 & 16) != 0 ? j16 ^ 16 : j16;
    }
}
