package oz2;

import android.content.Context;

/* loaded from: classes7.dex */
public final class u4 extends com.tencent.mm.ui.contact.item.a {
    public static final /* synthetic */ int H = 0;
    public final String B;
    public final s4 C;
    public final int D;
    public final n4 E;
    public t4 F;
    public Integer G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(int i16, String labelString) {
        super(1, i16);
        kotlin.jvm.internal.o.g(labelString, "labelString");
        this.B = labelString;
        this.C = new s4(this);
        this.D = 36;
        this.E = new n4(this);
        this.G = 0;
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, com.tencent.mm.ui.contact.item.b bVar) {
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public com.tencent.mm.ui.contact.item.c b() {
        return this.C;
    }
}
