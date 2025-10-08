package com.tencent.mm.plugin.appbrand.launching;

import java.util.Locale;

/* loaded from: classes8.dex */
public class a7 implements j7 {
    public final String a(g9 g9Var) {
        if (g9Var == null) {
            return "NULL";
        }
        try {
            return String.format(Locale.US, "bytes[%d]", Integer.valueOf(g9Var.field_jsapiInfo.f401144d.f181696a.length));
        } catch (Exception e16) {
            return String.format(Locale.US, "Exception[%s]", e16);
        }
    }
}
