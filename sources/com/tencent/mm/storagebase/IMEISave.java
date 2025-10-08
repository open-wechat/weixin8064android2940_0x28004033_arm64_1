package com.tencent.mm.storagebase;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.LinkedHashSet;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.SecretKeySpec;
import vn.w0;

/* loaded from: classes8.dex */
public class IMEISave {
    public static Collection a() throws Throwable {
        Context context = a3.f181960a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(w0.g(true));
        linkedHashSet.add(w0.g(false));
        BufferedReader bufferedReader = null;
        try {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec("_wEcHAT_".getBytes(), "RC4");
                Cipher cipher = Cipher.getInstance("RC4");
                cipher.init(2, secretKeySpec);
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new CipherInputStream(context.openFileInput("KeyInfo.bin"), cipher)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        linkedHashSet.add(line);
                    } catch (Exception e16) {
                        e = e16;
                        bufferedReader = bufferedReader2;
                        m2.n("MicroMsg.IMEISave", e, "Failed to load key information.", new Object[0]);
                        x8.v1(bufferedReader);
                        linkedHashSet.add("1234567890ABCDEF");
                        return linkedHashSet;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = bufferedReader2;
                        x8.v1(bufferedReader);
                        throw th;
                    }
                }
                x8.v1(bufferedReader2);
            } catch (Exception e17) {
                e = e17;
            }
            linkedHashSet.add("1234567890ABCDEF");
            return linkedHashSet;
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
