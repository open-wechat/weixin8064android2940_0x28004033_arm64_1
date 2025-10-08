package t42;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeImageView f360981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(WeImageView weImageView) {
        super(1);
        this.f360981d = weImageView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f360981d.setIconColor(((Number) obj).intValue());
        return oh5.f0.f319900a;
    }
}
