package com.tencent.mm.plugin.wear.model;

import android.content.pm.PackageManager;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public class q extends gh4.c {
    public q(r rVar) {
    }

    @Override // gh4.d
    public String b() {
        return "SendMsgSyncTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException, IOException {
        try {
            g.sa().b(20007, g.fa().f171414d.f229385a.getBytes("utf8"), false);
        } catch (UnsupportedEncodingException unused) {
        }
    }
}
