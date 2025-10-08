package gx4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.tools.sb;

/* loaded from: classes9.dex */
public class e implements sb {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f256955a;

    public e(f fVar) {
        this.f256955a = fVar;
    }

    @Override // com.tencent.mm.ui.tools.sb
    public void a() {
        m2.j("ChattingCompat", "[onDrawed]", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.f256955a;
        fVar.f256956a = jCurrentTimeMillis;
        ChattingUIFragment chattingUIFragment = fVar.f256957b.f256971f;
        if (chattingUIFragment == null) {
            m2.e("ChattingCompat", "chattingFragmet is null!", null);
            return;
        }
        if (chattingUIFragment.getSwipeBackLayout() != null) {
            fVar.f256957b.f256971f.getSwipeBackLayout().startAnimation(fVar.f256957b.f256973h);
        } else {
            fVar.f256957b.f256971f.getView().startAnimation(fVar.f256957b.f256973h);
        }
        fVar.f256957b.f256974i.setOndispatchDraw(null);
    }
}
