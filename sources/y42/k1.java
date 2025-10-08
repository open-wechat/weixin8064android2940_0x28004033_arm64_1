package y42;

import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeImageView f429598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f429599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f429600f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f429601g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k0 f429602h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(WeImageView weImageView, boolean z16, int i16, View view, k0 k0Var) {
        super(0);
        this.f429598d = weImageView;
        this.f429599e = z16;
        this.f429600f = i16;
        this.f429601g = view;
        this.f429602h = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        WeImageView weImageView = this.f429598d;
        weImageView.clearColorFilter();
        weImageView.setLayerPaint(null);
        weImageView.setIconColor(0);
        if (this.f429599e) {
            int i16 = this.f429600f;
            if (i16 != 0) {
                weImageView.setIconColor(i16);
            }
            View view = this.f429601g;
            if (view != null) {
                view.setBackground(null);
            }
        } else {
            t2.f429717a.p0(weImageView, this.f429602h);
        }
        return oh5.f0.f319900a;
    }
}
