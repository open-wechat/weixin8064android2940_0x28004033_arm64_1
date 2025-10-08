package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.m2;
import hu0.j1;

/* loaded from: classes9.dex */
public class u0 implements hu0.m0 {

    /* renamed from: a */
    public final /* synthetic */ v0 f66443a;

    public u0(v0 v0Var) {
        this.f66443a = v0Var;
    }

    @Override // hu0.m0
    public void a(j1 j1Var) {
        int iOrdinal = j1Var.f264993a.ordinal();
        v0 v0Var = this.f66443a;
        if (iOrdinal == 3) {
            m2.j("MicroMsg.NetSceneUploadHDHeadImg", "OnUploadCallbackError, SceneResult: %s", j1Var.f264998f);
            v0Var.f66445d.onSceneEnd(3, -2, "", v0Var);
            return;
        }
        if (iOrdinal != 4) {
            if (iOrdinal != 16 && iOrdinal != 17) {
                switch (iOrdinal) {
                }
                return;
            }
            m2.j("MicroMsg.NetSceneUploadHDHeadImg", "action:%s", j1Var.f264993a);
            v0Var.f66445d.onSceneEnd(3, -1, "", v0Var);
            return;
        }
        m2.j("MicroMsg.NetSceneUploadHDHeadImg", "OnUploadCallbackSuccess, SceneResult: %s", j1Var.f264998f);
        dm.g gVar = j1Var.f264998f;
        if (gVar == null) {
            v0Var.f66445d.onSceneEnd(3, -1, "", v0Var);
        } else {
            v0Var.f66453o = gVar.field_fileUrl;
            v0Var.doScene(v0Var.f66455q, v0Var.f66445d);
        }
    }
}
