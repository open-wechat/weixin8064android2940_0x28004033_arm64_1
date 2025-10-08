package ef4;

import android.view.View;

/* loaded from: classes10.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f220904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f220905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f220906f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(s sVar, d dVar, a aVar) {
        super(0);
        this.f220904d = sVar;
        this.f220905e = dVar;
        this.f220906f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f220904d;
        int iB = is4.a.b(sVar.f221078a, 12) * 2;
        a aVar = this.f220906f;
        this.f220905e.f220938e = aVar.itemView.getWidth();
        View view = sVar.f221086i;
        if (view == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        aVar.itemView.getLayoutParams().width = ((view.getWidth() - is4.a.b(sVar.f221078a, 32)) - iB) / 3;
        aVar.itemView.requestLayout();
        return oh5.f0.f319900a;
    }
}
