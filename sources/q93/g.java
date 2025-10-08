package q93;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import d05.z;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f333999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity appCompatActivity) {
        super(0);
        this.f333999d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f333999d;
        o.g(activity, "activity");
        ((MultiTaskUIC) z.f207384a.a(activity).a(MultiTaskUIC.class)).L3(true);
        return f0.f319900a;
    }
}
