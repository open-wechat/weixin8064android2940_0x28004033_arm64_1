package d05;

import androidx.lifecycle.c1;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.component.UIComponentActivity;

/* loaded from: classes8.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UIComponentActivity f207358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(UIComponentActivity uIComponentActivity) {
        super(1);
        this.f207358d = uIComponentActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c1 vm6 = (c1) obj;
        kotlin.jvm.internal.o.g(vm6, "vm");
        return Boolean.valueOf(!this.f207358d.isChangingConfigurations() || (vm6 instanceof UIComponent));
    }
}
