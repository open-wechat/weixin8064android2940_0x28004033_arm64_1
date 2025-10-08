package com.tencent.mm.plugin.wear.model;

import android.content.pm.PackageManager;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public class j extends gh4.d {
    public j(o oVar) {
    }

    @Override // gh4.d
    public void a() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException, IOException {
        g.sa().b(20008, null, false);
    }

    @Override // gh4.d
    public String b() {
        return "StepCountRequest";
    }
}
