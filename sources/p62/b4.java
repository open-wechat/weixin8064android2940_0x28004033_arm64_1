package p62;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class b4 extends UIComponent implements pp2.h7 {

    /* renamed from: d */
    public final com.tencent.mm.plugin.finder.feed.model.e4 f324651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f324651d = new com.tencent.mm.plugin.finder.feed.model.e4(activity);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f324651d.onDetach();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f324651d = new com.tencent.mm.plugin.finder.feed.model.e4(fragment);
    }
}
