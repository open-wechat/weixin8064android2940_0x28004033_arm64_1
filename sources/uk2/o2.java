package uk2;

import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveFixClickIssueRecyclerView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPanel;

/* loaded from: classes3.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public final FinderLiveShoppingPanel f373796a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderLiveFixClickIssueRecyclerView f373797b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f373798c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f373799d;

    /* renamed from: e, reason: collision with root package name */
    public final long f373800e;

    /* renamed from: f, reason: collision with root package name */
    public long f373801f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayoutManager f373802g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f373803h;

    /* renamed from: i, reason: collision with root package name */
    public final long f373804i;

    /* renamed from: j, reason: collision with root package name */
    public float f373805j;

    /* renamed from: k, reason: collision with root package name */
    public float f373806k;

    public o2(FinderLiveShoppingPanel container, FinderLiveFixClickIssueRecyclerView linearLayoutRecyclerView) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(linearLayoutRecyclerView, "linearLayoutRecyclerView");
        this.f373796a = container;
        this.f373797b = linearLayoutRecyclerView;
        this.f373798c = oh5.h.a(m2.f373784d);
        this.f373799d = true;
        this.f373800e = 600L;
        this.f373804i = 600L;
    }

    public static final void a(o2 o2Var, MotionEvent motionEvent) {
        boolean z16;
        if (o2Var.f373803h) {
            return;
        }
        o2Var.f373803h = true;
        o2Var.f373805j = motionEvent.getY();
        o2Var.f373806k = 0.0f;
        FinderLiveShoppingPanel finderLiveShoppingPanel = o2Var.f373796a;
        finderLiveShoppingPanel.j();
        boolean enableNestScrolled = finderLiveShoppingPanel.getEnableNestScrolled();
        LinearLayoutManager linearLayoutManager = o2Var.f373802g;
        if (linearLayoutManager == null) {
            z16 = false;
        } else {
            z16 = linearLayoutManager.w() == 0;
            if (z16 && !enableNestScrolled) {
                long jCurrentTimeMillis = System.currentTimeMillis() - o2Var.f373801f;
                if (jCurrentTimeMillis <= o2Var.f373800e) {
                    com.tencent.mm.sdk.platformtools.m2.j("ShoppingPanelNestedScrollController", "enableNestedState enable but touchUpPassTime:" + jCurrentTimeMillis + " too fast!", null);
                    z16 = false;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("ShoppingPanelNestedScrollController", "enableNestedState :" + z16, null);
        finderLiveShoppingPanel.setEnableNestScrolled(z16);
        o2Var.f373797b.setConsumedTouchEnvent(false);
    }
}
