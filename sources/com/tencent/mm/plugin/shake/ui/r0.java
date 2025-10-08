package com.tencent.mm.plugin.shake.ui;

import com.tencent.mm.sdk.platformtools.m2;
import tw4.e6;

/* loaded from: classes7.dex */
public class r0 implements e6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152577a;

    public r0(ShakeSayHiListUI shakeSayHiListUI) {
        this.f152577a = shakeSayHiListUI;
    }

    @Override // tw4.e6
    public void a(Object obj) {
        if (obj == null) {
            m2.e("MicroMsg.SayHiListUI", "onItemDel object null", null);
        } else {
            yv0.w.ga().x0(obj.toString());
            this.f152577a.f152461f.f();
        }
    }
}
