package t42;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f360933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(TextView textView) {
        super(1);
        this.f360933d = textView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f360933d.setTextColor(((Number) obj).intValue());
        return oh5.f0.f319900a;
    }
}
