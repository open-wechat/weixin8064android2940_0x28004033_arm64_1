package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class ej implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: d */
    public final /* synthetic */ String f187346d;

    /* renamed from: e */
    public final /* synthetic */ long f187347e;

    /* renamed from: f */
    public final /* synthetic */ cj f187348f;

    public ej(cj cjVar, String str, long j16) {
        this.f187348f = cjVar;
        this.f187346d = str;
        this.f187347e = j16;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        String str = this.f187346d;
        long j16 = this.f187347e;
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh != null) {
            if (i8VarCh.l2()) {
                i8VarCh.t1(i8VarCh.F | 16);
            }
            ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).sa(i8VarCh, true);
            com.tencent.mm.sdk.platformtools.x3.h(new dj(this));
        }
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).sb(j16, i8VarCh);
        return false;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        return false;
    }
}
