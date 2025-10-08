package es0;

import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f223393d;

    /* renamed from: e */
    public final /* synthetic */ String f223394e;

    /* renamed from: f */
    public final /* synthetic */ i1 f223395f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(kotlin.jvm.internal.c0 c0Var, String str, i1 i1Var) {
        super(1);
        this.f223393d = c0Var;
        this.f223394e = str;
        this.f223395f = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMPAGView it = (MMPAGView) obj;
        kotlin.jvm.internal.o.g(it, "it");
        kotlin.jvm.internal.c0 c0Var = this.f223393d;
        if (!c0Var.f292771d) {
            c0Var.f292771d = true;
            it.setPath(this.f223394e);
            i1 i1Var = this.f223395f;
            i1Var.getClass();
            it.o(qy1.d.g().c(new RepairerConfigRfxSnsSwitch()) == 1);
            it.setRepeatCount(0);
            it.g();
            i1Var.f223406d = it;
        }
        return oh5.f0.f319900a;
    }
}
