package qq;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.t6;
import com.tencent.mm.feature.emoji.f4;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f338862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.feature.emoji.api.a f338863e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, com.tencent.mm.feature.emoji.api.a aVar) {
        super(0);
        this.f338862d = jVar;
        this.f338863e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar;
        j jVar = this.f338862d;
        ArrayList arrayList = jVar.f338868a;
        com.tencent.mm.feature.emoji.api.a aVar = this.f338863e;
        IEmojiInfo iEmojiInfo = aVar.f62240b;
        if (iEmojiInfo != null) {
            cVar = new c(aVar.f62239a, iEmojiInfo);
            cVar.f338854d = aVar.f62242d;
            cVar.f338853c = aVar.f62241c;
        } else {
            t6 t6Var = (t6) n0.c(t6.class);
            String md52 = aVar.f62239a;
            f4 f4Var = (f4) t6Var;
            f4Var.getClass();
            o.g(md52, "md5");
            cVar = new c(aVar.f62239a, f4Var.da(md52, null));
            cVar.f338854d = aVar.f62242d;
            cVar.f338853c = aVar.f62241c;
        }
        arrayList.add(cVar);
        j.a(jVar);
        return f0.f319900a;
    }
}
