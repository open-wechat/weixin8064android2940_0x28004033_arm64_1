package v22;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.topic.fragment.FinderTopicTabParentFragment;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicTabParentFragment f377919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderTopicTabParentFragment finderTopicTabParentFragment) {
        super(0);
        this.f377919d = finderTopicTabParentFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f377919d.getView();
        if (view != null) {
            return (FrameLayout) view.findViewById(R.id.ohb);
        }
        return null;
    }
}
