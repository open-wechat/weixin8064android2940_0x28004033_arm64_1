package com.tencent.mm.plugin.report.service;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f148950a = new HashSet(64);

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f148951b = false;

    public static void a() {
        synchronized (f148950a) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a3.f181960a.getResources().openRawResource(R.raw.invalid_idkey)), 4096);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        ((HashSet) f148950a).add(Integer.valueOf(Integer.parseInt(line)));
                    } catch (Throwable th6) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
                }
                bufferedReader.close();
            } catch (IOException unused) {
                m2.e("IDKeyInvalidList", "invalid value in R file", null);
            }
            f148951b = true;
        }
    }

    public static boolean b(int i16) {
        if (!f148951b) {
            synchronized (f148950a) {
                if (!f148951b) {
                    a();
                }
            }
        }
        return ((HashSet) f148950a).contains(Integer.valueOf(i16));
    }
}
