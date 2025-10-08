package vz4;

import com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.rm;

/* loaded from: classes7.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i8 f387750d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387751e;

    /* renamed from: f */
    public final /* synthetic */ ju0.f f387752f;

    /* renamed from: g */
    public final /* synthetic */ t1 f387753g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(i8 i8Var, nx4.c cVar, ju0.f fVar, t1 t1Var) {
        super(1);
        this.f387750d = i8Var;
        this.f387751e = cVar;
        this.f387752f = fVar;
        this.f387753g = t1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z1 it = (z1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        RTChattingEmojiView content = it.c().getContent();
        nx4.c cVar = this.f387751e;
        content.setTag(new gt(this.f387750d, cVar.B(), it, cVar.r()));
        t1 t1Var = this.f387753g;
        if (t1Var.f192002t == null) {
            t1Var.f192002t = new rm(cVar);
        }
        rm rmVar = t1Var.f192002t;
        ju0.f fVar = this.f387752f;
        fVar.f284178d = rmVar;
        fVar.f284179e = t1Var.q(cVar);
        hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
        fVar.f284180f = wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null;
        it.c().setViewModel(fVar);
        return oh5.f0.f319900a;
    }
}
