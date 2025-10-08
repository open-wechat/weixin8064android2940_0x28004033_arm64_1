package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes12.dex */
public class a2 implements ec0.e {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f135280a;

    public a2(b2 b2Var, com.tencent.mm.ipcinvoker.r rVar) {
        this.f135280a = rVar;
    }

    @Override // ec0.e
    public void a(String str) {
        this.f135280a.a(new IPCBoolean(false));
    }

    @Override // ec0.e
    public void onSuccess(String str) {
        this.f135280a.a(new IPCBoolean(true));
    }
}
