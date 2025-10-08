package pw2;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes9.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLifeConversationUI f331287d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(GameLifeConversationUI gameLifeConversationUI) {
        super(0);
        this.f331287d = gameLifeConversationUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f331287d.findViewById(R.id.cg7);
        TouchableLayout touchableLayout = (TouchableLayout) viewFindViewById;
        int i16 = R.id.cix;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.cix);
        if (frameLayout != null) {
            i16 = R.id.f40576cj3;
            RecyclerView recyclerView = (RecyclerView) q5.b.a(viewFindViewById, R.id.f40576cj3);
            if (recyclerView != null) {
                i16 = R.id.m6e;
                RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewFindViewById, R.id.m6e);
                if (refreshLoadMoreLayout != null) {
                    return new jw2.c(touchableLayout, touchableLayout, frameLayout, recyclerView, refreshLoadMoreLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
