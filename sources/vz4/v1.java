package vz4;

import com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.rm;

/* loaded from: classes7.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i8 f387773d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387774e;

    /* renamed from: f */
    public final /* synthetic */ ju0.f f387775f;

    /* renamed from: g */
    public final /* synthetic */ x1 f387776g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(i8 i8Var, nx4.c cVar, ju0.f fVar, x1 x1Var) {
        super(1);
        this.f387773d = i8Var;
        this.f387774e = cVar;
        this.f387775f = fVar;
        this.f387776g = x1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z1 it = (z1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        RTChattingEmojiView content = it.c().getContent();
        nx4.c cVar = this.f387774e;
        content.setTag(new gt(this.f387773d, cVar.B(), it, cVar.r()));
        x1 x1Var = this.f387776g;
        if (x1Var.f192093t == null) {
            x1Var.f192093t = new rm(cVar);
        }
        rm rmVar = x1Var.f192093t;
        ju0.f fVar = this.f387775f;
        fVar.f284178d = rmVar;
        fVar.f284179e = x1Var.q(cVar);
        hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
        fVar.f284180f = wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null;
        it.c().setViewModel(fVar);
        return oh5.f0.f319900a;
    }
}
