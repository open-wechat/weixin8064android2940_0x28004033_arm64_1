package rv2;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.plugin.game.media.GameRecommendVideoFragment;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class z1 extends androidx.fragment.app.y1 {

    /* renamed from: i */
    public final LinkedList f350038i;

    /* renamed from: m */
    public final /* synthetic */ a2 f350039m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(a2 a2Var, FragmentManager fragmentManager, LinkedList linkedList) {
        super(fragmentManager, 0);
        this.f350039m = a2Var;
        this.f350038i = linkedList;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f350038i.size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        return new GameRecommendVideoFragment((yt2.e0) this.f350038i.get(i16), i16, this.f350039m.f349750t);
    }
}
