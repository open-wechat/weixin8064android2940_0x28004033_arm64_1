package um;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f374178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f374178d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f374178d.J3()).h("room_set_to_conv_box");
        if (preferenceH instanceof CheckBoxPreference) {
            return (CheckBoxPreference) preferenceH;
        }
        return null;
    }
}
