package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class m1 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public Context f130814d;

    /* renamed from: e */
    public RecyclerView f130815e;

    /* renamed from: f */
    public int f130816f;

    /* renamed from: g */
    public int f130817g;

    /* renamed from: h */
    public androidx.recyclerview.widget.d3 f130818h;

    /* renamed from: i */
    public androidx.recyclerview.widget.d3 f130819i;

    /* renamed from: n */
    public int f130821n;

    /* renamed from: r */
    public LinearLayoutManager f130825r;

    /* renamed from: t */
    public final int f130827t;

    /* renamed from: m */
    public int f130820m = 0;

    /* renamed from: o */
    public final float f130822o = ViewConfiguration.get(com.tencent.mm.sdk.platformtools.a3.f181960a).getScaledTouchSlop();

    /* renamed from: p */
    public int f130823p = -1;

    /* renamed from: q */
    public boolean f130824q = false;

    /* renamed from: s */
    public boolean f130826s = false;

    /* renamed from: u */
    public int f130828u = 0;

    /* renamed from: v */
    public boolean f130829v = false;

    /* renamed from: w */
    public boolean f130830w = false;

    /* renamed from: x */
    public boolean f130831x = false;

    public m1(int i16) {
        this.f130827t = i16;
    }

    public final int a(int i16) {
        int iB = this.f130820m;
        float width = this.f130815e.getWidth();
        int i17 = this.f130820m;
        int i18 = i16 - this.f130817g;
        float f16 = i18;
        float f17 = width / 2.0f;
        int i19 = this.f130827t;
        if (f16 >= f17) {
            iB = b(this.f130825r.y());
        } else {
            if (i18 >= 0 && f16 < this.f130822o) {
                com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "[getOffsetToPosition] targetPage: %s targetPos: %s", Integer.valueOf(iB), Integer.valueOf(iB == 0 ? 0 : (this.f130821n * iB) + i19));
                if (iB == 0) {
                    return 0;
                }
                return (iB * this.f130821n) + i19;
            }
            if (f16 <= (-width) / 2.0f) {
                iB = b(this.f130825r.w());
            }
        }
        int itemCount = this.f130815e.getAdapter().getItemCount();
        int i26 = this.f130821n;
        int i27 = itemCount / i26;
        if (itemCount % i26 != 0) {
            i27++;
        }
        int iMax = Math.max(Math.min(iB, i27 - 1), -1);
        if (iMax - i17 > 1) {
            iMax = i17 + 1;
        } else if (i17 - iMax > 1) {
            iMax = i17 - 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "[getOffsetToPosition] lastPage: %d, targetPage: %d targetPos: %d", Integer.valueOf(i17), Integer.valueOf(iMax), Integer.valueOf(iMax == 0 ? 0 : (this.f130821n * iMax) + 1));
        if (iMax == 0) {
            return 0;
        }
        return (iMax * this.f130821n) + i19;
    }

    public int b(int i16) {
        if (this.f130827t == 0) {
            return i16 / this.f130821n;
        }
        int i17 = this.f130821n;
        int i18 = i16 / i17;
        return (i16 % i17 != 0 || i16 == 0) ? i18 : i18 - 1;
    }

    public final void c() {
        if (this.f130824q) {
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "onScrollAnimationEnd", null);
            this.f130824q = false;
            this.f130826s = false;
            this.f130823p = -1;
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/CommonLineViewPagerHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "onScrollStateChanged newState: %d", Integer.valueOf(i16));
        if (i16 == 0 && this.f130828u != 2) {
            int iA = a(this.f130816f);
            RecyclerView recyclerView2 = this.f130815e;
            if (recyclerView2 != null && this.f130830w) {
                this.f130818h.f7684a = iA;
                this.f130831x = true;
                recyclerView2.getLayoutManager().startSmoothScroll(this.f130818h);
            }
            this.f130829v = true;
        } else if (!this.f130829v && i16 == 2) {
            this.f130829v = true;
        } else if (i16 == 0) {
            this.f130817g = this.f130816f;
            this.f130829v = false;
            int iW = this.f130825r.w();
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "onScrollStateChanged firstPos: %d", Integer.valueOf(iW));
            if (iW != -1) {
                int i17 = iW / this.f130821n;
                this.f130820m = i17;
                com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "onScrollStateChanged mCurPage: %d, firstVisible: %d", Integer.valueOf(i17), Integer.valueOf(iW));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("GameChatRoom.CommonLineViewPagerHelper", "onScrollStateChanged firstPos is -1, invalid, mCurPage: %d", Integer.valueOf(this.f130820m));
            }
            this.f130830w = false;
            if (this.f130826s) {
                this.f130815e.getAdapter().notifyItemRangeChanged(this.f130815e.getAdapter().getItemCount(), 5);
                this.f130826s = false;
                int itemCount = this.f130815e.getAdapter().getItemCount();
                int i18 = this.f130821n;
                int i19 = itemCount / i18;
                if (itemCount % i18 == 0) {
                    i19++;
                }
                int i26 = i19 + 1;
                int i27 = i18 * i26;
                if (i27 <= 0) {
                    i27 = 0;
                }
                com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "smoothScrollToLastPage allCount: %d, lastPage: %d, targetPos: %d", Integer.valueOf(itemCount), Integer.valueOf(i26), Integer.valueOf(i27));
                this.f130824q = true;
                int iB = b(i27);
                this.f130823p = iB == 0 ? 0 : (this.f130821n * iB) + 1;
                int iB2 = b(this.f130825r.t());
                this.f130820m = iB2;
                com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "fastScroll curPage: %d, pos: %d, targetPage: %d, targetPos: %d", Integer.valueOf(iB2), Integer.valueOf(i27), Integer.valueOf(iB), Integer.valueOf(this.f130823p));
                if (iB == this.f130820m) {
                    c();
                } else {
                    int i28 = this.f130823p;
                    RecyclerView recyclerView3 = this.f130815e;
                    if (recyclerView3 != null) {
                        boolean z16 = this.f130830w;
                        this.f130819i.f7684a = i28;
                        this.f130831x = true;
                        recyclerView3.getLayoutManager().startSmoothScroll(this.f130819i);
                    }
                }
            } else {
                c();
            }
            if (this.f130831x) {
                com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "scrollBy x: -1, y: 0", null);
                this.f130831x = false;
                this.f130815e.scrollBy(-1, 0);
            }
        } else if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.CommonLineViewPagerHelper", "SCROLL_STATE_DRAGGING", null);
            this.f130830w = true;
        }
        this.f130828u = i16;
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/CommonLineViewPagerHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/CommonLineViewPagerHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        this.f130816f += i16;
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/CommonLineViewPagerHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
