package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f82834a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f82835b;

    static {
        InputStream inputStreamOpen;
        try {
            inputStreamOpen = a3.f181960a.getAssets().open("15007_api_list.txt");
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.JsApiInvokeReportProtocol", e16, "open read 15007_api_list.txt", new Object[0]);
            inputStreamOpen = null;
        }
        if (inputStreamOpen != null) {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else if (!x8.K0(line)) {
                            f82834a.add(line);
                        }
                    } catch (Exception e17) {
                        m2.n("MicroMsg.AppBrand.JsApiInvokeReportProtocol", e17, "readLine()", new Object[0]);
                    }
                } finally {
                    x8.v1(bufferedReader);
                    x8.v1(inputStreamReader);
                }
            }
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        e0.f82848e = new Random().nextInt(1000000) % 1000000 < 100;
        f82835b = new a0();
    }
}
