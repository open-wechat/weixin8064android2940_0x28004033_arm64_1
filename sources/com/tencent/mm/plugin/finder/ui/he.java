package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import wq4.h24;
import wq4.q04;

/* loaded from: classes13.dex */
public final class he extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q04 f121644e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he(FinderSelectCoverUI finderSelectCoverUI, q04 q04Var) {
        super(2);
        this.f121643d = finderSelectCoverUI;
        this.f121644e = q04Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap != null) {
            q04 q04Var = this.f121644e;
            FinderSelectCoverUI.U6(this.f121643d, q04Var.getBoolean(13), (h24) q04Var.getCustom(14), bitmap);
        }
        return oh5.f0.f319900a;
    }
}
