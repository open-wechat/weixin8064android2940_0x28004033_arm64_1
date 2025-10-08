package xx;

import android.content.Context;

/* loaded from: classes7.dex */
public class d extends com.tencent.mm.ui.contact.item.d {
    public final b A;

    /* renamed from: x, reason: collision with root package name */
    public String f428141x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f428142y;

    /* renamed from: z, reason: collision with root package name */
    public final c f428143z;

    public d(int i16) {
        super(0, i16);
        this.f428143z = new c(this);
        this.A = new b(this);
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, com.tencent.mm.ui.contact.item.b bVar) {
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public com.tencent.mm.ui.contact.item.c b() {
        return this.f428143z;
    }
}
