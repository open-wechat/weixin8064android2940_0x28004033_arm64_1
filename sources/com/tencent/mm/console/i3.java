package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes3.dex */
public class i3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "not coolassist or monkey env, disable opengl dump cmd.", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new i3$$a());
    }
}
