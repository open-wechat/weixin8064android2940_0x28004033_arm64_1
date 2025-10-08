package com.tencent.mm.plugin.finder.ui;

import wq4.s26;

/* loaded from: classes2.dex */
public final class xi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f122256d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArrayExtra = this.f122256d.getIntent().getByteArrayExtra("streamtabtipsinfo");
        if (byteArrayExtra != null) {
            if (!(byteArrayExtra.length == 0)) {
                s26 s26Var = new s26();
                s26Var.parseFrom(byteArrayExtra);
                return s26Var;
            }
        }
        return null;
    }
}
