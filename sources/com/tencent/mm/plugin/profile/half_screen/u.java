package com.tencent.mm.plugin.profile.half_screen;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class u extends kotlin.jvm.internal.m implements di5.l {
    public u(Object obj) {
        super(1, obj, ModImageDescriptionUI.class, "onClickRecommendImage", "onClickRecommendImage(Lcom/tencent/mm/plugin/profile/half_screen/desc_image/DescImageData;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rf3.h p06 = (rf3.h) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        ModImageDescriptionUI modImageDescriptionUI = (ModImageDescriptionUI) this.receiver;
        t tVar = ModImageDescriptionUI.f144638w;
        ((rf3.j) ((oh5.n) modImageDescriptionUI.f144642u).getValue()).f344951f = null;
        List list = modImageDescriptionUI.f144641t;
        String str = p06.f344944f;
        String str2 = p06.f344945g;
        String str3 = p06.f344946h;
        String fileName = p06.f344942d;
        kotlin.jvm.internal.o.g(fileName, "fileName");
        String username = p06.f344943e;
        kotlin.jvm.internal.o.g(username, "username");
        ((ArrayList) list).add(new rf3.h(fileName, username, str, str2, str3, 0));
        modImageDescriptionUI.onChange();
        return oh5.f0.f319900a;
    }
}
