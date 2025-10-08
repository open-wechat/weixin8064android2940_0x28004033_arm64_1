package x15;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i extends k43.k implements q43.d {

    /* renamed from: d, reason: collision with root package name */
    public final h f419447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f419447d = new h();
    }

    @Override // q43.d
    public q43.c create() {
        return new l(getActivity(), this.f419447d);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((on0.f) this.f419447d.f419446a).clear();
    }
}
