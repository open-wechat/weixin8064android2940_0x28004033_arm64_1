package com.tencent.mm.plugin.messenger.foundation;

import java.io.IOException;
import r53.f4;
import r53.g4;
import r53.j4;
import wq4.b20;
import wq4.ml4;

/* loaded from: classes7.dex */
public class m2 implements co4.u {

    /* renamed from: b, reason: collision with root package name */
    public static final i2 f139902b = new i2(null);

    /* renamed from: a, reason: collision with root package name */
    public j4 f139903a;

    public void a(Object obj, int i16, int i17, b20 b20Var, byte[] bArr, boolean z16, ml4 ml4Var) {
        g4 g4Var = (g4) f4.f342388a.get(Integer.valueOf(b20Var.f395256d));
        if (g4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SyncDoCmdExtensions", "SyncDoCmdExtension for cmd id [%s] is null.", Integer.valueOf(b20Var.f395256d));
            return;
        }
        try {
            nl.w.e("SyncDoCmd");
            g4Var.a(obj, b20Var, i16, bArr, z16, ml4Var, this.f139903a);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncDoCmdExtensions", "docmd: parse protobuf error, " + e16.getMessage(), null);
            throw new RuntimeException("docmd: parse protobuf error");
        }
    }
}
