package jq;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a */
    public final List f281929a;

    /* renamed from: b */
    public final com.tencent.mm.protobuf.g f281930b;

    /* renamed from: c */
    public final di5.p f281931c;

    /* renamed from: d */
    public final String f281932d;

    /* renamed from: e */
    public int f281933e;

    /* renamed from: f */
    public int f281934f;

    public h(List md5List, com.tencent.mm.protobuf.g gVar, di5.p pVar) {
        kotlin.jvm.internal.o.g(md5List, "md5List");
        this.f281929a = md5List;
        this.f281930b = gVar;
        this.f281931c = pVar;
        this.f281932d = "MicroMsg.EmojiMd5ToInfo";
        m2.j("MicroMsg.EmojiMd5ToInfo", "request size: " + md5List.size(), null);
        if (!md5List.isEmpty()) {
            a();
        } else if (pVar != null) {
            pVar.invoke(Boolean.TRUE, 0);
        }
    }

    public final void a() {
        int i16 = this.f281934f;
        this.f281933e = i16;
        int i17 = i16 + 100;
        this.f281934f = i17;
        List list = this.f281929a;
        if (i17 > list.size()) {
            this.f281934f = list.size();
        }
        new cq.a(1, 0, list.subList(this.f281933e, this.f281934f), this.f281930b, null, 16, null).j().K(new g(this));
    }
}
