package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* loaded from: classes15.dex */
public abstract class g extends Enum implements h {

    /* renamed from: d */
    public static final g f26305d;

    /* renamed from: e */
    public static final /* synthetic */ g[] f26306e;

    static {
        a aVar = new a("IDENTITY", 0);
        f26305d = aVar;
        final String str = "UPPER_CAMEL_CASE";
        final int i16 = 1;
        final String str2 = "UPPER_CAMEL_CASE_WITH_SPACES";
        final int i17 = 2;
        final String str3 = "LOWER_CASE_WITH_UNDERSCORES";
        final int i18 = 3;
        final String str4 = "LOWER_CASE_WITH_DASHES";
        final int i19 = 4;
        final String str5 = "LOWER_CASE_WITH_DOTS";
        final int i26 = 5;
        f26306e = new g[]{aVar, new g(str, i16) { // from class: com.google.gson.b
            @Override // com.google.gson.h
            public String a(Field field) {
                return g.c(field.getName());
            }
        }, new g(str2, i17) { // from class: com.google.gson.c
            @Override // com.google.gson.h
            public String a(Field field) {
                return g.c(g.b(field.getName(), " "));
            }
        }, new g(str3, i18) { // from class: com.google.gson.d
            @Override // com.google.gson.h
            public String a(Field field) {
                return g.b(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        }, new g(str4, i19) { // from class: com.google.gson.e
            @Override // com.google.gson.h
            public String a(Field field) {
                return g.b(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        }, new g(str5, i26) { // from class: com.google.gson.f
            @Override // com.google.gson.h
            public String a(Field field) {
                return g.b(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        }};
    }

    public g(String str, int i16, a aVar) {
        super(str, i16);
    }

    public static String b(String str, String str2) {
        StringBuilder sb6 = new StringBuilder();
        int length = str.length();
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            if (Character.isUpperCase(cCharAt) && sb6.length() != 0) {
                sb6.append(str2);
            }
            sb6.append(cCharAt);
        }
        return sb6.toString();
    }

    public static String c(String str) {
        int length = str.length() - 1;
        int i16 = 0;
        while (!Character.isLetter(str.charAt(i16)) && i16 < length) {
            i16++;
        }
        char cCharAt = str.charAt(i16);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        if (i16 == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i16) + upperCase + str.substring(i16 + 1);
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f26306e.clone();
    }
}
