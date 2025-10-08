package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f164231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f164232e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(t1 t1Var, Context context) {
        super(0);
        this.f164231d = t1Var;
        this.f164232e = context;
    }

    @Override // di5.a
    public Object invoke() {
        final t1 t1Var = this.f164231d;
        final String scene = t1Var.getScene();
        final Context context = this.f164232e;
        return new f1(new c75.s() { // from class: com.tencent.mm.plugin.textstatus.ui.MultipleStatusCardView$buildItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 1) {
                    return new x54.c();
                }
                s44.m0 cardEventListener = t1Var.getCardEventListener();
                String str = scene;
                ArrayList<String> likedStatusIdList = t1Var.getLikedStatusIdList();
                if (likedStatusIdList == null) {
                    likedStatusIdList = new ArrayList<>();
                }
                return new x54.h(cardEventListener, str, likedStatusIdList, context);
            }
        }, new ArrayList());
    }
}
