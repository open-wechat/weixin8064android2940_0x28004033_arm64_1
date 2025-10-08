package ei2;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f221537d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(p pVar) {
        super(0);
        this.f221537d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f221537d.getContext().getResources().getDimensionPixelOffset(R.dimen.f36482c2));
    }
}
