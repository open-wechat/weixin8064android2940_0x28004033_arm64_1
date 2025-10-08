package cv0;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.aa;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class b {
    public static a a(String str) throws Resources.NotFoundException, UnsupportedEncodingException {
        Map mapD = d(str.toUpperCase(), null, true);
        return aa.b() ? (a) mapD.get("US") : (a) mapD.get(str.toUpperCase());
    }

    public static String b(String str) {
        for (a aVar : d(null, str, true).values()) {
            if (aVar.f206379b.equals(str)) {
                return aVar.f206380c;
            }
        }
        return "";
    }

    public static String c(String str) {
        for (a aVar : d(null, str, false).values()) {
            if (aVar.f206379b.equals(str)) {
                return aVar.f206378a;
            }
        }
        return "";
    }

    public static Map d(String str, String str2, boolean z16) throws Resources.NotFoundException, UnsupportedEncodingException {
        int i16;
        a aVar;
        int i17;
        int i18;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        String[] stringArray = a3.f181964e.getStringArray(R.array.bd);
        int i19 = 0;
        int i26 = 0;
        while (i26 < stringArray.length) {
            String[] strArrSplit = stringArray[i26].trim().split(":");
            int i27 = 4;
            if (strArrSplit.length < 4) {
                m2.e("MicroMsg.CountryCodeUtil", "this country item has problem %s", stringArray[i26].trim());
            } else if ((str == null || strArrSplit[i19].equalsIgnoreCase(str)) && (str2 == null || strArrSplit[1].equalsIgnoreCase(str2))) {
                String strL = strArrSplit[2];
                if (z16) {
                    strL = e9.k().l(strArrSplit[i19]);
                    if (x8.K0(strL)) {
                        strL = strArrSplit[2];
                    }
                }
                if (k2.m()) {
                    String str3 = strArrSplit[i19];
                    String str4 = strArrSplit[1];
                    String str5 = strArrSplit[3];
                    if (strL == null || strL.length() <= 0) {
                        m2.e("Big5Util", "getStrokesCount buffer is empty", null);
                        i16 = 0;
                    } else {
                        try {
                            byte[] bytes = strL.getBytes("big5");
                            if (bytes == null || bytes.length < 2) {
                                m2.e("Big5Util", "byteToShort", null);
                                i18 = 0;
                            } else {
                                int i28 = 0;
                                short s16 = 0;
                                for (int i29 = 2; i28 < i29; i29 = 2) {
                                    s16 = (short) (((short) (s16 << 8)) | (bytes[i28] & 255));
                                    i28++;
                                }
                                i18 = 65535 & s16;
                            }
                        } catch (UnsupportedEncodingException e16) {
                            boolean z17 = x8.f182599a;
                            m2.e("Big5Util", "exception:%s", c4.c(e16));
                        }
                        if (i18 >= 42048 && i18 <= 42049) {
                            i27 = 1;
                        } else if ((i18 >= 42050 && i18 <= 42067) || (i18 >= 51520 && i18 <= 51524)) {
                            i17 = 2;
                            i16 = i17;
                        } else if ((i18 >= 42068 && i18 <= 42110) || (i18 >= 51525 && i18 <= 51532)) {
                            i27 = 3;
                        } else if ((i18 < 42145 || i18 > 42237) && (i18 < 51533 || i18 > 51548)) {
                            if ((i18 >= 42238 && i18 <= 42463) || (i18 >= 51549 && i18 <= 51626)) {
                                i27 = 5;
                            } else if ((i18 >= 42464 && i18 <= 42729) || (i18 >= 51627 && i18 <= 51545)) {
                                i27 = 6;
                            } else if ((i18 >= 42730 && i18 <= 43202) || (i18 >= 51802 && i18 <= 52144)) {
                                i27 = 7;
                            } else if ((i18 >= 43203 && i18 <= 43844) || (i18 >= 52145 && i18 <= 52700)) {
                                i27 = 8;
                            } else if ((i18 >= 43845 && i18 <= 44475) || ((i18 >= 52701 && i18 <= 53447) || i18 == 63962)) {
                                i27 = 9;
                            } else if ((i18 >= 44476 && i18 <= 45229) || (i18 >= 53448 && i18 <= 54346)) {
                                i27 = 10;
                            } else if ((i18 >= 45230 && i18 <= 46018) || (i18 >= 54347 && i18 <= 55376)) {
                                i27 = 11;
                            } else if ((i18 >= 46019 && i18 <= 46787) || ((i18 >= 55377 && i18 <= 56496) || i18 == 63963)) {
                                i27 = 12;
                            } else if ((i18 >= 46788 && i18 <= 47531) || ((i18 >= 56497 && i18 <= 57583) || (i18 >= 63958 && i18 <= 63960))) {
                                i27 = 13;
                            } else if ((i18 >= 47532 && i18 <= 48116) || (i18 >= 57584 && i18 <= 58597)) {
                                i27 = 14;
                            } else if ((i18 >= 48117 && i18 <= 48806) || ((i18 >= 58598 && i18 <= 59635) || i18 == 63964)) {
                                i27 = 15;
                            } else if ((i18 >= 48807 && i18 <= 49268) || ((i18 >= 59636 && i18 <= 60600) || i18 == 63961)) {
                                i27 = 16;
                            } else if ((i18 >= 49269 && i18 <= 49742) || (i18 >= 60601 && i18 <= 61366)) {
                                i27 = 17;
                            } else if ((i18 >= 49743 && i18 <= 50014) || (i18 >= 61367 && i18 <= 61930)) {
                                i27 = 18;
                            } else if ((i18 >= 50015 && i18 <= 50260) || (i18 >= 61931 && i18 <= 62460)) {
                                i27 = 19;
                            } else if ((i18 >= 50261 && i18 <= 50390) || (i18 >= 62461 && i18 <= 62911)) {
                                i27 = 20;
                            } else if ((i18 >= 50135 && i18 <= 50538) || (i18 >= 62912 && i18 <= 63189)) {
                                i27 = 21;
                            } else if ((i18 >= 50539 && i18 <= 50631) || (i18 >= 63190 && i18 <= 63439)) {
                                i27 = 22;
                            } else if ((i18 >= 50632 && i18 <= 50672) || (i18 >= 63440 && i18 <= 63652)) {
                                i27 = 23;
                            } else if ((i18 >= 50673 && i18 <= 50772) || (i18 >= 63653 && i18 <= 63725)) {
                                i27 = 24;
                            } else if ((i18 >= 50773 && i18 <= 50788) || (i18 >= 63721 && i18 <= 63850)) {
                                i27 = 25;
                            } else if ((i18 >= 50789 && i18 <= 50795) || (i18 >= 63906 && i18 <= 63905)) {
                                i27 = 26;
                            } else if ((i18 >= 50796 && i18 <= 50805) || (i18 >= 63190 && i18 <= 63929)) {
                                i27 = 27;
                            } else if ((i18 < 50806 || i18 > 50810) && (i18 < 63930 || i18 > 63941)) {
                                if ((i18 >= 50811 && i18 <= 50814) || (i18 >= 63942 && i18 <= 63957)) {
                                    i27 = 29;
                                }
                                i17 = 0;
                                i16 = i17;
                            } else {
                                i27 = 28;
                            }
                        }
                        i17 = i27;
                        i16 = i17;
                    }
                    aVar = new a(str3, str4, strL, str5, i16);
                } else {
                    String str6 = strArrSplit[i19];
                    String str7 = strArrSplit[1];
                    String str8 = strArrSplit[3];
                    aVar = new a(str6, str7, strL, str8, str8.charAt(i19));
                }
                map.put(aVar.f206378a + aVar.f206379b, aVar);
            }
            i26++;
            i19 = 0;
        }
        if (aa.b()) {
            a aVar2 = (a) map.get("US1");
            map = new HashMap();
            map.put("US1", aVar2);
        }
        m2.j("MicroMsg.CountryCodeUtil", "initCacheMapCountryCode cost %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return map;
    }
}
