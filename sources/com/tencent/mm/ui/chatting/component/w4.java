package com.tencent.mm.ui.chatting.component;

import java.util.HashSet;

/* loaded from: classes3.dex */
public class w4 implements d30.a0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188287d;

    /* renamed from: e */
    public final /* synthetic */ HashSet f188288e;

    /* renamed from: f */
    public final /* synthetic */ c5 f188289f;

    public w4(c5 c5Var, com.tencent.mm.storage.i8 i8Var, HashSet hashSet) {
        this.f188289f = c5Var;
        this.f188287d = i8Var;
        this.f188288e = hashSet;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, com.tencent.mm.modelbase.n1 n1Var) {
        Boolean boolValueOf = Boolean.valueOf(i18 == 0 && i19 == 0);
        com.tencent.mm.storage.i8 i8Var = this.f188287d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "oreh downloadImgAndFav taskEnd image succed: %s, msgID:%d, errType: %s, errCode:%s", boolValueOf, Long.valueOf(i8Var.getMsgId()), Integer.valueOf(i18), Integer.valueOf(i19));
        Long lValueOf = Long.valueOf(i8Var.getMsgId());
        HashSet hashSet = this.f188288e;
        hashSet.remove(lValueOf);
        this.f188289f.a(hashSet);
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        com.tencent.mm.storage.i8 i8Var = this.f188287d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "oreh downloadImgAndFav download image taskcancel: msgID:%d", Long.valueOf(i8Var.getMsgId()));
        Long lValueOf = Long.valueOf(i8Var.getMsgId());
        HashSet hashSet = this.f188288e;
        hashSet.remove(lValueOf);
        this.f188289f.a(hashSet);
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
