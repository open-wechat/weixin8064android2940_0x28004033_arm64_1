package u32;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class f0 implements oj0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f369328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f369329b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f369330c;

    public f0(WeImageView weImageView, int i16, int i17) {
        this.f369328a = weImageView;
        this.f369329b = i16;
        this.f369330c = i17;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        if (z16) {
            return;
        }
        this.f369328a.s(this.f369329b, this.f369330c);
    }
}
