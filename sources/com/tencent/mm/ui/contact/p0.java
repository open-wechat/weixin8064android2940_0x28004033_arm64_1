package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class p0 implements rw4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f194138a;

    public p0(r0 r0Var) {
        this.f194138a = r0Var;
    }

    @Override // rw4.e
    public int a() {
        return this.f194138a.getCount();
    }

    @Override // rw4.e
    public String b(int i16) {
        if (i16 >= 0) {
            r0 r0Var = this.f194138a;
            if (i16 < r0Var.getCount()) {
                com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) r0Var.getItem(i16);
                if (d3Var == null) {
                    return null;
                }
                return d3Var.h1();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomContactAdapter", "pos is invalid", null);
        return null;
    }
}
