package v22;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.topic.fragment.FinderTopicTabParentFragment;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicTabParentFragment f377918d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FinderTopicTabParentFragment finderTopicTabParentFragment) {
        super(0);
        this.f377918d = finderTopicTabParentFragment;
    }

    @Override // di5.a
    public Object invoke() {
        FragmentActivity activity = this.f377918d.getActivity();
        if (activity != null) {
            return (FrameLayout) activity.findViewById(R.id.ohb);
        }
        return null;
    }
}
