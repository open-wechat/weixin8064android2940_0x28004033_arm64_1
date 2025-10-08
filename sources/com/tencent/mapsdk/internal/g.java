package com.tencent.mapsdk.internal;

import com.eclipsesource.mmv8.Platform;
import java.io.InputStream;
import java.util.Properties;

/* loaded from: classes9.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static String f30983a;

    /* renamed from: b, reason: collision with root package name */
    private static String f30984b;

    /* renamed from: c, reason: collision with root package name */
    private static String f30985c;

    static {
        try {
            InputStream resourceAsStream = g.class.getResourceAsStream("/com/qq/jce/wup/wup.properties");
            Properties properties = new Properties();
            properties.load(resourceAsStream);
            resourceAsStream.close();
            f30983a = properties.getProperty("client.info");
            f30984b = properties.getProperty("client.built");
            f30985c = properties.getProperty("client.number");
        } catch (Throwable unused) {
        }
        if (f30983a == null) {
            f30983a = "Tencent Taf";
        }
        if (f30984b == null) {
            f30984b = Platform.UNKNOWN;
        }
        if (f30985c == null) {
            f30985c = Platform.UNKNOWN;
        }
    }

    private static String a() {
        return f30983a;
    }

    private static String b() {
        return f30984b;
    }

    private static String c() {
        return f30985c;
    }

    private static String d() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("Client version: " + f30983a + "\n");
        sb6.append("Client built:   " + f30984b + "\n");
        sb6.append("Client number:  " + f30985c + "\n");
        sb6.append("OS Name:        " + System.getProperty("os.name") + "\n");
        sb6.append("OS Version:     " + System.getProperty("os.version") + "\n");
        sb6.append("Architecture:   " + System.getProperty("os.arch") + "\n");
        sb6.append("JVM Version:    " + System.getProperty("java.runtime.version") + "\n");
        sb6.append("JVM Vendor:     " + System.getProperty("java.vm.vendor") + "\n");
        return sb6.toString();
    }
}
