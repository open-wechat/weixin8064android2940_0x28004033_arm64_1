package r25;

import com.tencent.mm.ui.contact.h5;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f341694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f341694d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f341694d.f341695d.getIntent().getIntExtra("Select_Conv_Type", h5.g(1, 2)));
    }
}
