package fl3;

import android.widget.TextView;
import com.tencent.mm.wepicker.WePicker;

/* loaded from: classes3.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f231517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WePicker f231518e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(TextView textView, WePicker wePicker) {
        super(1);
        this.f231517d = textView;
        this.f231518e = wePicker;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).intValue();
        this.f231517d.setText(this.f231518e.getCurrentValue());
        return oh5.f0.f319900a;
    }
}
