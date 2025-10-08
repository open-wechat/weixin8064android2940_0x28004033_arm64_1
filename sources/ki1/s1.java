package ki1;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.ball.view.FloatMenuView;

/* loaded from: classes13.dex */
public class s1 extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ FloatMenuView f289857v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(FloatMenuView floatMenuView, Context context) {
        super(context);
        this.f289857v = floatMenuView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return this.f289857v.F;
    }
}
