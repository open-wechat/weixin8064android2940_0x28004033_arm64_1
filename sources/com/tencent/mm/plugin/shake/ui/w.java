package com.tencent.mm.plugin.shake.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class w implements rw4.e {

    /* renamed from: a */
    public final /* synthetic */ y f152586a;

    public w(y yVar) {
        this.f152586a = yVar;
    }

    @Override // rw4.e
    public int a() {
        return this.f152586a.getCount();
    }

    @Override // rw4.e
    public String b(int i16) {
        if (i16 >= 0) {
            y yVar = this.f152586a;
            if (i16 < yVar.getCount()) {
                eq3.r rVar = (eq3.r) yVar.getItem(i16);
                if (rVar == null) {
                    return null;
                }
                return rVar.field_username;
            }
        }
        m2.e("MicroMsg.ShakeFriendAdapter", "pos is invalid", null);
        return null;
    }
}
