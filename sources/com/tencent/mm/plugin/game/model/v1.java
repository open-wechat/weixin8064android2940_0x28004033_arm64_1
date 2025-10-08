package com.tencent.mm.plugin.game.model;

import java.io.IOException;

/* loaded from: classes9.dex */
public class v1 extends t1 {

    /* renamed from: a, reason: collision with root package name */
    public final vv2.e2 f132060a;

    public v1(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null) {
            this.f132060a = new vv2.e2();
        } else {
            this.f132060a = (vv2.e2) fVar;
        }
    }

    public v1(byte[] bArr) {
        vv2.e2 e2Var = new vv2.e2();
        this.f132060a = e2Var;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            e2Var.parseFrom(bArr);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePBDataDownloadGuidance", "Parsing Failed: %s", e16.getMessage());
        }
    }
}
