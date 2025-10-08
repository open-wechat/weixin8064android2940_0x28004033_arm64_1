package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;

/* loaded from: classes9.dex */
public class GameIndexListView extends LoadMoreRecyclerView implements r75.a0 {

    /* renamed from: m2 */
    public static int f132420m2 = 0;

    /* renamed from: n2 */
    public static boolean f132421n2 = true;

    /* renamed from: o2 */
    public static int f132422o2;

    /* renamed from: p2 */
    public static int f132423p2;

    /* renamed from: q2 */
    public static boolean f132424q2;

    /* renamed from: b2 */
    public final Context f132425b2;

    /* renamed from: c2 */
    public u3 f132426c2;

    /* renamed from: d2 */
    public vv2.y1 f132427d2;

    /* renamed from: e2 */
    public boolean f132428e2;

    /* renamed from: f2 */
    public Scroller f132429f2;

    /* renamed from: g2 */
    public ImageView f132430g2;

    /* renamed from: h2 */
    public ImageView f132431h2;

    /* renamed from: i2 */
    public View f132432i2;

    /* renamed from: j2 */
    public float f132433j2;

    /* renamed from: k2 */
    public int f132434k2;

    /* renamed from: l2 */
    public boolean f132435l2;

    public GameIndexListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132428e2 = true;
        this.f132425b2 = context;
    }

    public static int getSourceScene() {
        return f132420m2;
    }

    public static void setCanPulldown(boolean z16) {
        f132424q2 = z16;
    }

    public static void setDefaultPadding(int i16) {
        f132422o2 = i16;
    }

    public static void setInitPadding(int i16) {
        f132423p2 = i16;
        f132421n2 = true;
    }

    public static void setSourceScene(int i16) {
        f132420m2 = i16;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f132432i2 != null && this.f132429f2.computeScrollOffset()) {
            this.f132432i2.setPadding(0, this.f132429f2.getCurrY(), 0, 0);
            int i16 = (int) (((r1 - r0) / f132422o2) * 255.0f);
            this.f132431h2.setAlpha(255 - i16);
            this.f132430g2.setAlpha(i16);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        if (!f132424q2 || this.f132432i2 == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        boolean z16 = false;
        if (action == 0) {
            this.f132435l2 = false;
            this.f132433j2 = motionEvent.getRawY();
        } else if (action == 2) {
            if (((LinearLayoutManager) getLayoutManager()).w() == 0 && (view = this.f132432i2) != null && view.getTop() == 0) {
                z16 = true;
            }
            if (z16) {
                if (this.f132435l2) {
                    return true;
                }
                int rawY = (int) (motionEvent.getRawY() - this.f132433j2);
                if (this.f132432i2.getPaddingTop() <= f132422o2 + this.f132434k2) {
                    if (rawY > 0 && Math.abs(rawY) >= this.f132434k2) {
                        this.f132435l2 = true;
                        this.f132429f2.startScroll(0, this.f132432i2.getPaddingTop(), 0, -this.f132432i2.getPaddingTop(), 500);
                        this.f132430g2.setClickable(true);
                        invalidate();
                        motionEvent.setAction(3);
                        super.dispatchTouchEvent(motionEvent);
                        return true;
                    }
                } else if (this.f132432i2.getPaddingTop() >= (-this.f132434k2) && rawY < 0 && Math.abs(rawY) >= this.f132434k2) {
                    this.f132435l2 = true;
                    this.f132429f2.startScroll(0, 0, 0, f132422o2, 500);
                    invalidate();
                    motionEvent.setAction(3);
                    super.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void l1() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        vv2.x1 x1Var = new vv2.x1();
        vv2.y1 y1Var = this.f132427d2;
        x1Var.f386881d = y1Var != null ? y1Var.f386914e : null;
        lVar.f66574a = x1Var;
        lVar.f66575b = new vv2.y1();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getgameindex4feedslist";
        lVar.f66577d = 2943;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        r3 r3Var = new r3(this);
        Object obj = this.f132425b2;
        com.tencent.mm.modelbase.c3.e(oVarA, r3Var, false, obj instanceof c65.b ? (c65.b) obj : null);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        Context context = this.f132425b2;
        this.f132434k2 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f132429f2 = new Scroller(context);
        setLayoutManager(new LinearLayoutManager(getContext()));
        u3 u3Var = new u3(this);
        this.f132426c2 = u3Var;
        setAdapter(u3Var);
        N(new s3(this, getResources(), R.color.rs));
        setLoadingView(R.layout.bfv);
        setOnLoadingStateChangedListener(new q3(this));
        k1(true);
        l1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (f132421n2 || this.f132432i2 == null || this.f132431h2 == null || this.f132430g2 == null) {
            View childAt = getChildAt(0);
            this.f132432i2 = childAt;
            if (childAt != null) {
                childAt.setPadding(0, f132423p2, 0, 0);
                this.f132431h2 = (ImageView) this.f132432i2.findViewById(R.id.n0h);
                this.f132430g2 = (ImageView) this.f132432i2.findViewById(R.id.ahg);
            }
            f132421n2 = false;
        }
    }
}
