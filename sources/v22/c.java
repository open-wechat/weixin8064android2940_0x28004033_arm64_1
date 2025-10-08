package v22;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.topic.fragment.FinderActivityTabParentFragment;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityTabParentFragment f377914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderActivityTabParentFragment finderActivityTabParentFragment) {
        super(0);
        this.f377914d = finderActivityTabParentFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f377914d.getView();
        if (view != null) {
            return (FrameLayout) view.findViewById(R.id.ohb);
        }
        return null;
    }
}
