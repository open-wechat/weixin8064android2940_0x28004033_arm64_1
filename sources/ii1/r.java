package ii1;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.ball.view.ContentFloatBallRecyclerView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class r implements ki1.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f270232a;

    public r(z zVar) {
        this.f270232a = zVar;
    }

    public void a(float f16, float f17, boolean z16, boolean z17) {
        boolean z18 = z.B;
        boolean z19 = z.B;
        z zVar = this.f270232a;
        zVar.getClass();
        if (z.B) {
            if (z17) {
                int i16 = (int) f16;
                a0.b(this.f270232a, true, i16, null, null, true, false, false, 96, null);
                zVar.A = i16 - zVar.f270244g;
            } else if (z16) {
                int i17 = (int) f16;
                a0.a(this.f270232a, false, i17, null, null, true, false, false, 96, null);
                zVar.A = i17 - zVar.f270244g;
            }
            ContentFloatBallView contentFloatBallView = zVar.f270243f;
            if (contentFloatBallView != null) {
                if (z17) {
                    zVar.f270245h = ((float) (-zVar.A)) >= ((float) contentFloatBallView.getMeasuredWidth()) * 0.3f;
                } else if (z16) {
                    zVar.f270245h = ((float) zVar.A) >= ((float) contentFloatBallView.getMeasuredWidth()) * 0.3f;
                }
                int i18 = zVar.A;
            }
        }
    }

    public void b(boolean z16, boolean z17) {
        LinearLayoutManager linearLayoutManager;
        z zVar = this.f270232a;
        if (z17) {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView = zVar.f270241d;
            Object layoutManager = contentFloatBallRecyclerView != null ? contentFloatBallRecyclerView.getLayoutManager() : null;
            linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            zVar.f270257w = linearLayoutManager.w();
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(zVar.f270257w);
            if (viewFindViewByPosition == null) {
                return;
            }
            viewFindViewByPosition.getLeft();
            zVar.getClass();
            ContentFloatBallView contentFloatBallView = zVar.f270243f;
            zVar.f270260z = contentFloatBallView != null ? contentFloatBallView.m(false) : 0;
        } else if (z16) {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView2 = zVar.f270241d;
            Object layoutManager2 = contentFloatBallRecyclerView2 != null ? contentFloatBallRecyclerView2.getLayoutManager() : null;
            linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
            if (linearLayoutManager == null) {
                return;
            }
            zVar.f270258x = linearLayoutManager.y();
            View viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(zVar.f270258x);
            if (viewFindViewByPosition2 == null) {
                return;
            }
            viewFindViewByPosition2.getRight();
            zVar.getClass();
            ContentFloatBallView contentFloatBallView2 = zVar.f270243f;
            zVar.f270259y = contentFloatBallView2 != null ? contentFloatBallView2.n(false) : 0;
        }
        zVar.h();
    }
}
