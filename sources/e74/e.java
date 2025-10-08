package e74;

import com.tencent.mm.plugin.thumbplayer.view.recycler.MMRecyclerVideoLayout;
import kotlin.jvm.internal.q;
import oh5.f0;
import y64.v;

/* loaded from: classes4.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f219565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f219566e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, f fVar) {
        super(0);
        this.f219565d = aVar;
        this.f219566e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = this.f219565d;
        MMRecyclerVideoLayout mMRecyclerVideoLayout = (MMRecyclerVideoLayout) aVar;
        v player = mMRecyclerVideoLayout.getPlayer();
        if (player != null) {
            player.f432467j = new d(this.f219566e, aVar);
        }
        v player2 = mMRecyclerVideoLayout.getPlayer();
        if (player2 != null) {
            player2.stop();
        }
        return f0.f319900a;
    }
}
