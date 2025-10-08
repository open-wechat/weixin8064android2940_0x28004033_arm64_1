package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.ui.chatting.ChattingAnimFrame;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes7.dex */
public class ChattingScrollLayout extends LinearLayout implements r75.a0 {

    /* renamed from: d */
    public OverScroller f179812d;

    /* renamed from: e */
    public Runnable f179813e;

    /* renamed from: f */
    public int f179814f;

    /* renamed from: g */
    public int f179815g;

    /* renamed from: h */
    public int f179816h;

    /* renamed from: i */
    public int f179817i;

    /* renamed from: m */
    public int f179818m;

    /* renamed from: n */
    public View f179819n;

    /* renamed from: o */
    public View f179820o;

    /* renamed from: p */
    public MMChattingListView f179821p;

    /* renamed from: q */
    public boolean f179822q;

    /* renamed from: r */
    public final List f179823r;

    /* renamed from: s */
    public final List f179824s;

    /* renamed from: t */
    public float f179825t;

    /* renamed from: u */
    public ViewPropertyAnimator f179826u;

    public ChattingScrollLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getInterTranslationY() {
        int i16 = this.f179816h;
        if (i16 != 0) {
            return (int) (((this.f179814f * 1.0d) / i16) * this.f179818m);
        }
        return 0;
    }

    public void a(int i16, boolean z16, int i17, int i18) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingScrollLayout", "scrollContentTo: y:%s, targetScroll:%s, alwaysScroll:%s", Integer.valueOf(i16), Integer.valueOf(this.f179815g), Boolean.valueOf(this.f179822q));
        if (this.f179815g != i16 || this.f179822q) {
            this.f179815g = i16;
            if (i16 != 0) {
                this.f179816h = i16;
            }
            this.f179818m = i18;
            View viewFindViewById = (ChattingAnimFrame) findViewById(R.id.bhk);
            if (viewFindViewById == null) {
                viewFindViewById = findViewById(R.id.p2g);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingScrollLayout", "resizeChatAnimFrame: use view stub", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingScrollLayout", "resizeChatAnimFrame: use view", null);
            }
            if (viewFindViewById != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()) != null) {
                marginLayoutParams.bottomMargin = this.f179815g;
                viewFindViewById.setLayoutParams(marginLayoutParams);
            }
            this.f179812d.forceFinished(true);
            removeCallbacks(this.f179813e);
            x4 x4Var = new x4(this, i17, z16);
            this.f179813e = x4Var;
            post(x4Var);
        }
    }

    public final void b(boolean z16, boolean z17) {
        MMChattingListView mMChattingListView = this.f179821p;
        if (mMChattingListView == null) {
            return;
        }
        int bottomSpace = mMChattingListView.getBottomSpace();
        float translationY = this.f179819n.getTranslationY();
        float interTranslationY = (bottomSpace > 0 ? bottomSpace + translationY : translationY) + getInterTranslationY();
        if (interTranslationY > 0.0f) {
            interTranslationY = 0.0f;
        }
        if (translationY == 0.0f && interTranslationY < 0.0f) {
            String str = String.format("updateListContent isValueException:%s footerTranslationY:%s bottomSpace:%s targetTranslate:%s curTranslationY:%s targetScroll:%s scroller.isFinished:%s isFromOnLayout:%s isFromScroller:%s lastTranslateY:%s targetTranslate:%s", Boolean.TRUE, Float.valueOf(translationY), Integer.valueOf(bottomSpace), Float.valueOf(interTranslationY), Float.valueOf(this.f179821p.getTranslationY()), Integer.valueOf(this.f179815g), Boolean.valueOf(this.f179812d.isFinished()), Boolean.valueOf(z16), Boolean.valueOf(z17), Float.valueOf(this.f179825t), Float.valueOf(interTranslationY));
            ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
            errorMsgInfoStruct.f53339e = 2998L;
            errorMsgInfoStruct.f53343i = (long) interTranslationY;
            errorMsgInfoStruct.f53344j = z16 ? 1L : 0L;
            errorMsgInfoStruct.f53345k = z17 ? 1L : 0L;
            errorMsgInfoStruct.r(str);
            errorMsgInfoStruct.k();
        }
        if (this.f179825t != interTranslationY) {
            if (z16 && this.f179812d.isFinished() && this.f179815g > 0 && interTranslationY < this.f179821p.getTranslationY() && eo.h.c(24)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingScrollLayout", "updateListContent called with animate:%s", Float.valueOf(interTranslationY));
                ViewPropertyAnimator duration = this.f179821p.animate().translationY(interTranslationY).setDuration(100L);
                this.f179826u = duration;
                duration.start();
            } else {
                if (this.f179826u != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingScrollLayout", "tryCancelContentListViewPropertyAnimator called", null);
                    this.f179826u.cancel();
                    this.f179826u = null;
                }
                this.f179821p.setTranslationY(interTranslationY);
            }
        }
        this.f179825t = interTranslationY;
        if (z16) {
            return;
        }
        boolean z18 = z17 && this.f179812d.isFinished();
        Iterator it = new ArrayList(this.f179823r).iterator();
        while (it.hasNext()) {
            ((y4) it.next()).r(interTranslationY, z18);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f179812d.computeScrollOffset()) {
            this.f179814f = this.f179812d.getCurrY();
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                View childAt = getChildAt(i16);
                if (childAt != this.f179820o) {
                    childAt.setTranslationY(-this.f179814f);
                }
            }
            b(false, true);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.x0.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.f179817i = this.f179814f;
        } else {
            motionEvent.offsetLocation(0.0f, this.f179817i - this.f179814f);
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                this.f179817i = 0;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f179819n = findViewById(R.id.k52);
        this.f179820o = findViewById(R.id.bki);
        this.f179821p = (MMChattingListView) findViewById(R.id.bm6);
        if (this.f179820o == null) {
            this.f179820o = findViewById(R.id.r3z);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingScrollLayout", "onLayout: %s, %s, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        super.onLayout(z16, i16, i17, i18, i19);
        Runnable runnable = this.f179813e;
        if (runnable != null) {
            removeCallbacks(runnable);
            post(this.f179813e);
        }
        OverScroller overScroller = this.f179812d;
        if (overScroller == null || !overScroller.isFinished()) {
            return;
        }
        b(true, true);
    }

    public void setAlwaysScroll(boolean z16) {
        this.f179822q = z16;
    }

    public ChattingScrollLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179814f = 0;
        this.f179815g = 0;
        this.f179816h = 0;
        this.f179817i = 0;
        this.f179822q = false;
        this.f179823r = new LinkedList();
        this.f179824s = new LinkedList();
        this.f179825t = 0.0f;
        this.f179812d = new OverScroller(getContext(), new r4.b());
    }
}
