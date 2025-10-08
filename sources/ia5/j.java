package ia5;

import com.tencent.mm.wepicker.WePicker;
import di5.l;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WePicker f269029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f269030e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(WePicker wePicker, List list) {
        super(1);
        this.f269029d = wePicker;
        this.f269030e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        WePicker wePicker = this.f269029d;
        wePicker.post(new i(iIntValue, wePicker, this.f269030e));
        return f0.f319900a;
    }
}
