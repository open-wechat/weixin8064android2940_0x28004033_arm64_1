package y22;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.activity.uic.w1;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import d05.z;

/* loaded from: classes2.dex */
public final class i extends w1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int B3(int i16) {
        return 1;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int C3() {
        return 22;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public FinderTabUIC E3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(n.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (FinderTabUIC) c1VarA;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public String F3() {
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        return stringExtra == null ? "" : stringExtra;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int G3() {
        return 1;
    }
}
