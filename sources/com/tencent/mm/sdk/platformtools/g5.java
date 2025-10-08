package com.tencent.mm.sdk.platformtools;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class g5 {
    public static String a(String str) {
        return x8.K0(str) ? "" : str.startsWith("+") ? str : "+".concat(str);
    }

    public static String b(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return "";
        }
        return str + "\uff08+" + str2 + "\uff09";
    }

    public static String c(String str) {
        int length;
        int i16;
        String strReplace = h(str).replace("+", "");
        int i17 = 0;
        if (!x8.K0(null)) {
            i5[] i5VarArrValues = i5.values();
            int length2 = i5VarArrValues.length;
            while (i17 < length2) {
                i5 i5Var = i5VarArrValues[i17];
                if (strReplace.startsWith(i5Var.f182248e) && (length = strReplace.length() - i5Var.f182248e.length()) >= i5Var.f182249f && length <= i5Var.f182250g) {
                    throw null;
                }
                i17++;
            }
            return null;
        }
        i5[] i5VarArrValues2 = i5.values();
        int length3 = i5VarArrValues2.length;
        while (i17 < length3) {
            i5 i5Var2 = i5VarArrValues2[i17];
            if (strReplace.startsWith(i5Var2.f182248e)) {
                int length4 = strReplace.length();
                String str2 = i5Var2.f182248e;
                int length5 = length4 - str2.length();
                if (length5 >= i5Var2.f182249f && length5 <= (i16 = i5Var2.f182250g)) {
                    m2.j("MicroMsg.PhoneFormater", "[extractCountryCode] countrycode:%s country isocode: %s country.minlen:%d country.maxlen:%d", str2, i5Var2.f182247d, Integer.valueOf(i16), Integer.valueOf(i16));
                    return str2;
                }
            }
            i17++;
        }
        return null;
    }

    public static String e(String str) {
        String strC;
        if (x8.K0(str) || !x8.Q0(str).booleanValue()) {
            return str;
        }
        g5 g5Var = new g5();
        if (str.startsWith("+")) {
            str = str.replace("+", "");
            strC = c(str);
            if (strC != null) {
                str = str.substring(strC.length());
            }
        } else {
            strC = "86";
        }
        return g5Var.f(strC, str);
    }

    public static String g(String str) {
        return x8.K0(str) ? "" : str.replace("+", "");
    }

    public static String h(String str) {
        return x8.K0(str) ? "" : str.replaceAll("[\\.\\-\\ ]", "").trim();
    }

    public final String d(String str, String str2, String str3) {
        Matcher matcher = Pattern.compile(str).matcher(str3);
        return matcher.find() ? matcher.replaceAll(str2) : str3;
    }

    public String f(String str, String str2) {
        List<j5> list;
        i5[] i5VarArr;
        int i16;
        i5 i5Var;
        if (!x8.K0(str) && !x8.K0(str2)) {
            i5[] i5VarArrValues = i5.values();
            int length = i5VarArrValues.length;
            int i17 = 0;
            while (i17 < length) {
                i5 i5Var2 = i5VarArrValues[i17];
                if (i5Var2.f182248e != null && str.trim().toLowerCase().equals(i5Var2.f182248e.trim().toLowerCase()) && (list = i5Var2.f182251h) != null) {
                    String strH = h(str2);
                    if (strH != null && strH.length() > i5Var2.f182249f) {
                        return strH;
                    }
                    for (j5 j5Var : list) {
                        boolean zK0 = x8.K0(j5Var.f182299a);
                        int i18 = i5Var2.f182250g;
                        String str3 = j5Var.f182300b;
                        String str4 = j5Var.f182301c;
                        if (!zK0) {
                            i5VarArr = i5VarArrValues;
                            i16 = length;
                            i5Var = i5Var2;
                            if (Pattern.compile(j5Var.f182299a).matcher(strH).lookingAt()) {
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append(strH);
                                int length2 = strH.length();
                                while (stringBuffer.toString().length() < i18) {
                                    stringBuffer.append(strH.charAt(length2 - 1));
                                }
                                String strD = d(str4, str3, stringBuffer.toString());
                                int i19 = 0;
                                for (int i26 = 0; i26 < strD.length(); i26++) {
                                    char cCharAt = strD.charAt(i26);
                                    if (i19 >= length2) {
                                        strD = strD.substring(0, i26);
                                    }
                                    if (cCharAt != ' ' && cCharAt != '-' && cCharAt != '\u3002') {
                                        i19++;
                                    }
                                }
                                return strD;
                            }
                        } else {
                            if (list.size() <= 1) {
                                StringBuffer stringBuffer2 = new StringBuffer();
                                stringBuffer2.append(strH);
                                int length3 = strH.length();
                                while (stringBuffer2.toString().length() < i18) {
                                    stringBuffer2.append("0");
                                }
                                String strD2 = d(str4, str3, stringBuffer2.toString());
                                int i27 = 0;
                                for (int i28 = 0; i28 < strD2.length(); i28++) {
                                    char cCharAt2 = strD2.charAt(i28);
                                    if (i27 >= length3) {
                                        strD2 = strD2.substring(0, i28);
                                    }
                                    if (cCharAt2 != ' ' && cCharAt2 != '-' && cCharAt2 != '\u3002') {
                                        i27++;
                                    }
                                }
                                return strD2;
                            }
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append(strH);
                            int length4 = strH.length();
                            Pattern patternCompile = Pattern.compile(str4);
                            i5VarArr = i5VarArrValues;
                            i16 = length;
                            String str5 = "1";
                            int i29 = 0;
                            while (i29 < i18 && !patternCompile.matcher(str5).find()) {
                                str5 = str5 + "1";
                                i29++;
                                i5Var2 = i5Var2;
                            }
                            i5Var = i5Var2;
                            if (length4 <= i29 + 1) {
                                while (stringBuffer3.toString().length() < i18) {
                                    stringBuffer3.append("0");
                                }
                                String strD3 = d(str4, str3, stringBuffer3.toString());
                                int i36 = 0;
                                for (int i37 = 0; i37 < strD3.length(); i37++) {
                                    char cCharAt3 = strD3.charAt(i37);
                                    if (i36 >= length4) {
                                        strD3 = strD3.substring(0, i37);
                                    }
                                    if (cCharAt3 != ' ' && cCharAt3 != '-' && cCharAt3 != '\u3002') {
                                        i36++;
                                    }
                                }
                                return strD3;
                            }
                        }
                        i5VarArrValues = i5VarArr;
                        length = i16;
                        i5Var2 = i5Var;
                    }
                }
                i17++;
                i5VarArrValues = i5VarArrValues;
                length = length;
            }
        }
        return str2;
    }
}
