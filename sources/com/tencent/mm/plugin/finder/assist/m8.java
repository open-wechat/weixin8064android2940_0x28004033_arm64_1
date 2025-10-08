package com.tencent.mm.plugin.finder.assist;

import com.tencent.live.TXLivePluginDef;
import wq4.mj6;

/* loaded from: classes9.dex */
public final class m8 implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f96917a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f96918b;

    public m8(di5.l lVar, di5.l lVar2) {
        this.f96917a = lVar;
        this.f96918b = lVar2;
    }

    @Override // pp2.m4
    public final void a(Object obj) {
        if (obj instanceof mj6) {
            this.f96917a.invoke(obj);
        } else {
            this.f96918b.invoke(Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND));
        }
    }
}
