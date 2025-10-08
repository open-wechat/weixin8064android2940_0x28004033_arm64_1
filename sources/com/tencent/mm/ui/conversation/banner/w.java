package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import nt0.d9;

/* loaded from: classes7.dex */
public class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194680e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f194681f;

    public w(a0 a0Var, int i16, int i17) {
        this.f194681f = a0Var;
        this.f194679d = i16;
        this.f194680e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/MainFrameBanner$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9.e().b(this.f194679d, this.f194680e);
        a0 a0Var = this.f194681f;
        Context context = (Context) a0Var.f438412g.get();
        a0Var.getClass();
        vj.z zVar = new vj.z();
        zVar.f383170a = 17;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            m2.e("MicroMsg.MainFrameBanner", "unable to get emoticon liteapp feature service", null);
        } else {
            ((t3) p6Var).aa(context, zVar);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11002, 10, 1);
        g0Var.c(12065, 2);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/MainFrameBanner$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
