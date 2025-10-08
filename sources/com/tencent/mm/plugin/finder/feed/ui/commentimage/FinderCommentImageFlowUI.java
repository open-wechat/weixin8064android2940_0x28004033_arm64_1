package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.finder.view.FinderInterceptFrameLayout;
import com.tencent.mm.plugin.finder.view.i5;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.n3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import org.json.JSONException;
import pp2.d5;
import pp2.f5;
import u32.d1;
import u32.e1;
import wq4.h47;
import wq4.k04;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "ImageRecyclerView", "com/tencent/mm/plugin/finder/feed/ui/commentimage/o", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderCommentImageFlowUI extends MMFinderUI {
    public static final /* synthetic */ int R = 0;
    public boolean D;
    public boolean E;
    public Bundle F;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public Rect f104022J;
    public Rect K;
    public boolean L;
    public int M;
    public boolean N;

    /* renamed from: r, reason: collision with root package name */
    public RecyclerView f104024r;

    /* renamed from: s, reason: collision with root package name */
    public WxRefreshLayout f104025s;

    /* renamed from: u, reason: collision with root package name */
    public WxRecyclerAdapter f104027u;

    /* renamed from: v, reason: collision with root package name */
    public z3 f104028v;

    /* renamed from: w, reason: collision with root package name */
    public View f104029w;

    /* renamed from: x, reason: collision with root package name */
    public View f104030x;

    /* renamed from: y, reason: collision with root package name */
    public View f104031y;

    /* renamed from: z, reason: collision with root package name */
    public FinderCommentFooter f104032z;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f104023q = oh5.h.a(new u0(this));

    /* renamed from: t, reason: collision with root package name */
    public final i6 f104026t = new i6();
    public final o A = new o();
    public final Intent B = new Intent();
    public final n3 C = new n3(this);
    public float G = 1.0f;
    public final h52.n P = new h52.n(this, new z(this));
    public final FinderCommentImageFlowUI$commentChangeEventListener$1 Q = new IListener<FinderCommentChangeEvent>() { // from class: com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI$commentChangeEventListener$1
        {
            super(this.f104038d);
            this.__eventId = 449554913;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r8) {
            /*
                r7 = this;
                com.tencent.mm.autogen.events.FinderCommentChangeEvent r8 = (com.tencent.mm.autogen.events.FinderCommentChangeEvent) r8
                java.lang.String r0 = "event"
                kotlin.jvm.internal.o.g(r8, r0)
                r0 = 1
                com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI r1 = r7.f104038d
                r2 = 0
                dl.va r3 = r8.f51611g
                if (r3 == 0) goto L25
                long r3 = r3.f214343a
                int r5 = com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI.R
                com.tencent.mm.plugin.finder.feed.ui.commentimage.b1 r5 = r1.U6()
                com.tencent.mm.plugin.finder.storage.FinderItem r5 = r5.B3()
                long r5 = r5.getId()
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 != 0) goto L25
                r3 = r0
                goto L26
            L25:
                r3 = r2
            L26:
                if (r3 != 0) goto L2a
                r0 = r2
                goto L32
            L2a:
                com.tencent.mm.plugin.finder.feed.ui.commentimage.y r2 = new com.tencent.mm.plugin.finder.feed.ui.commentimage.y
                r2.<init>(r8, r1)
                ah0.v.V(r2)
            L32:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI$commentChangeEventListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    };

    public final void T6() {
        FinderCommentFooter finderCommentFooter = this.f104032z;
        if (finderCommentFooter != null) {
            finderCommentFooter.u();
        }
        FinderCommentFooter finderCommentFooter2 = this.f104032z;
        if (finderCommentFooter2 != null) {
            finderCommentFooter2.n2(0, false);
        }
        View view = this.f104031y;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "closeCommentFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "closeCommentFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderCommentFooter finderCommentFooter3 = this.f104032z;
        if (finderCommentFooter3 != null) {
            finderCommentFooter3.post(new p(this));
        }
    }

    public final b1 U6() {
        return (b1) ((oh5.n) this.f104023q).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V6() {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI.V6():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchKeyEvent(android.view.KeyEvent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r4, r0)
            int r0 = r4.getKeyCode()
            r1 = 4
            if (r0 != r1) goto L4f
            boolean r0 = r3.isSupportNavigationSwipeBack()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2f
            com.tencent.mm.ui.widget.SwipeBackLayout r0 = r3.getSwipeBackLayout()
            if (r0 == 0) goto L23
            r0.a()
            boolean r0 = r0.f198044v
            if (r0 != r2) goto L23
            r0 = r2
            goto L24
        L23:
            r0 = r1
        L24:
            if (r0 == 0) goto L2f
            r4 = 0
            java.lang.String r0 = "FinderCommentImageFlowUI"
            java.lang.String r1 = "IS SwipeBack ING, ignore KeyBack Event"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r4)
            return r2
        L2f:
            int r0 = r4.getAction()
            if (r0 != 0) goto L4f
            android.view.View r4 = r3.f104031y
            if (r4 == 0) goto L45
            int r4 = r4.getVisibility()
            if (r4 != 0) goto L41
            r4 = r2
            goto L42
        L41:
            r4 = r1
        L42:
            if (r4 != r2) goto L45
            r1 = r2
        L45:
            if (r1 == 0) goto L4b
            r3.T6()
            goto L4e
        L4b:
            r3.V6()
        L4e:
            return r2
        L4f:
            boolean r4 = super.dispatchKeyEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        int i16 = this.A.f104120f;
        Intent intent = this.B;
        if (i16 != -1) {
            sf2.y0 y0Var = (sf2.y0) ph5.n0.Y(U6().f104061n, i16);
            Long lValueOf = y0Var != null ? Long.valueOf(y0Var.getItemId()) : null;
            long j16 = U6().f104057g;
            if (lValueOf == null || j16 != lValueOf.longValue()) {
                intent.putExtra("lastViewedCommentIdKey", lValueOf);
            }
        }
        Bundle extras = intent.getExtras();
        if ((extras == null || extras.isEmpty()) ? false : true) {
            setResult(0, intent);
        }
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e2i;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 502) {
            String str = (intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("key_select_image_list")) == null) ? null : (String) ph5.n0.X(stringArrayListExtra);
            FinderCommentFooter finderCommentFooter = this.f104032z;
            if (finderCommentFooter != null) {
                finderCommentFooter.w(str);
            }
        }
        if (intent != null && i16 == 501) {
            if (i17 != -1) {
                FinderCommentFooter finderCommentFooter2 = this.f104032z;
                if (finderCommentFooter2 != null) {
                    finderCommentFooter2.getEditText().postDelayed(new i5(finderCommentFooter2), 300L);
                    return;
                }
                return;
            }
            byte[] byteArrayExtra = intent.getByteArrayExtra("key_select_contact");
            if (byteArrayExtra != null) {
                try {
                    k04 k04Var = new k04();
                    k04Var.fromProtobuf(byteArrayExtra);
                    FinderCommentFooter finderCommentFooter3 = this.f104032z;
                    if (finderCommentFooter3 != null) {
                        finderCommentFooter3.t(k04Var);
                    }
                } catch (Exception e16) {
                    String message = e16.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    m2.e("FinderCommentImageFlowUI", message, null);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Object parcelableExtra;
        Object objC;
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        z3 z3Var;
        setTheme(R.style.f49736yj);
        super.onCreate(bundle);
        tw4.f.c(this, null);
        overridePendingTransition(0, 0);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1024 | 256);
        getWindow().setStatusBarColor(0);
        getController().W0(this, getResources().getColor(R.color.a9e));
        com.tencent.mm.ui.t0.a(this, false);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        oj.f0(getWindow(), false);
        oj.e0(getWindow(), false);
        setNavigationbarColor(getResources().getColor(R.color.f35550f3));
        View viewFindViewById = findViewById(R.id.ofb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), oj.p(this), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        getWindow().setSoftInputMode(48);
        p55.j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setBgColor(0);
        }
        this.F = bundle;
        this.f104031y = findViewById(R.id.t5x);
        this.f104032z = (FinderCommentFooter) findViewById(R.id.eat);
        this.f104029w = findViewById(R.id.u4q);
        this.f104030x = findViewById(R.id.ofb);
        this.f104025s = (WxRefreshLayout) findViewById(R.id.m6e);
        this.f104024r = (RecyclerView) findViewById(R.id.t9w);
        this.f104028v = new z3(this);
        Object objA = m45.d.a(getIntent(), "initCommentsKey");
        List list = objA instanceof List ? (List) objA : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((sf2.y0) next).f355659d.F0() == 2) {
                arrayList.add(next);
            }
        }
        Object objA2 = m45.d.a(getIntent(), "feedObjKey");
        FinderItem finderItem = objA2 instanceof FinderItem ? (FinderItem) objA2 : null;
        if (finderItem == null) {
            m2.e("FinderCommentImageFlowUI", "feed is null, finish this activity.", null);
            finish();
            return;
        }
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("initLastBufferKey");
        com.tencent.mm.protobuf.g gVar = byteArrayExtra != null ? new com.tencent.mm.protobuf.g(byteArrayExtra, 0, byteArrayExtra.length) : null;
        findViewById(R.id.aa9).setOnClickListener(new i0(this));
        long longExtra = getIntent().getLongExtra("initCommentIdKey", 0L);
        int intExtra = getIntent().getIntExtra("reasonKey", 0);
        Intent intent = getIntent();
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 34) {
            parcelableExtra = u3.n.c(intent, "commentImageRectKey", Rect.class);
        } else {
            parcelableExtra = intent.getParcelableExtra("commentImageRectKey");
            if (!Rect.class.isInstance(parcelableExtra)) {
                parcelableExtra = null;
            }
        }
        this.f104022J = (Rect) parcelableExtra;
        Intent intent2 = getIntent();
        if (i16 >= 34) {
            objC = u3.n.c(intent2, "commentDrawerRectKey", Rect.class);
        } else {
            Parcelable parcelableExtra2 = intent2.getParcelableExtra("commentDrawerRectKey");
            objC = Rect.class.isInstance(parcelableExtra2) ? parcelableExtra2 : null;
        }
        this.K = (Rect) objC;
        this.L = getIntent().getBooleanExtra("shouldRunDragAnimationKey", false);
        this.M = getIntent().getIntExtra("openContextHashKey", 0);
        alive();
        b1 b1VarU6 = U6();
        Intent intent3 = getIntent();
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        int intExtra2 = intent3.getIntExtra("sceneKey", a20.f118939a.W0());
        h47 h47Var = h47.emFinderGetCommentListSortType_Default;
        b1VarU6.getClass();
        if (!b1VarU6.f104054d) {
            b1VarU6.f104054d = true;
            b1VarU6.f104055e = finderItem;
            b1VarU6.f104056f = intExtra2;
            b1VarU6.f104057g = longExtra;
            b1VarU6.f104058h = null;
            b1VarU6.f104059i = h47Var;
            b1VarU6.f104061n.clear();
            ph5.h0.u(b1VarU6.f104061n, arrayList);
            b1VarU6.f104060m = intExtra;
            b1VarU6.f104063p = gVar;
            b1VarU6.f104064q = true;
        }
        FinderCommentFooter finderCommentFooter = this.f104032z;
        if (finderCommentFooter != null) {
            finderCommentFooter.setClickable(true);
        }
        View view = this.f104031y;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList2.get(0)).intValue();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "initCommentFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "initCommentFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderCommentFooter finderCommentFooter2 = this.f104032z;
        if (finderCommentFooter2 != null) {
            finderCommentFooter2.setFooterMode(0);
        }
        FinderCommentFooter finderCommentFooter3 = this.f104032z;
        if (finderCommentFooter3 != null) {
            finderCommentFooter3.setSwitchSceneListener(new a0(this));
        }
        View view2 = this.f104031y;
        if (view2 != null) {
            view2.setOnClickListener(new b0(this));
        }
        FinderCommentFooter finderCommentFooter4 = this.f104032z;
        FinderCommentEditText finderCommentEditText = finderCommentFooter4 != null ? (FinderCommentEditText) finderCommentFooter4.findViewById(R.id.c6v) : null;
        if (finderCommentEditText != null) {
            finderCommentEditText.setBackListener(new c0(this));
        }
        FinderCommentFooter finderCommentFooter5 = this.f104032z;
        if (finderCommentFooter5 != null && (z3Var = this.f104028v) != null) {
            z3Var.f197543b = finderCommentFooter5;
        }
        FinderInterceptFrameLayout finderInterceptFrameLayout = (FinderInterceptFrameLayout) findViewById(R.id.t_y);
        if (finderInterceptFrameLayout != null) {
            finderInterceptFrameLayout.setInterceptListener(new d0(this));
        }
        RecyclerView recyclerView2 = this.f104024r;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this));
            recyclerView2.setHasFixedSize(true);
            this.f104026t.b(recyclerView2);
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI$initViews$2
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    FinderCommentImageFlowUI finderCommentImageFlowUI = this.this$0;
                    int i17 = FinderCommentImageFlowUI.R;
                    FinderItem finderItemB3 = finderCommentImageFlowUI.U6().B3();
                    int i18 = this.this$0.U6().f104056f;
                    FinderCommentImageFlowUI finderCommentImageFlowUI2 = this.this$0;
                    return new u32.w0(finderItemB3, i18, finderCommentImageFlowUI2.P, new e0(finderCommentImageFlowUI2), new f0(this.this$0), new g0(this.this$0));
                }
            }, U6().f104061n, true);
            this.f104027u = wxRecyclerAdapter;
            recyclerView2.setAdapter(wxRecyclerAdapter);
            if (recyclerView2 instanceof FinderRecyclerView) {
                FinderRecyclerView finderRecyclerView = (FinderRecyclerView) recyclerView2;
                RecyclerView.LayoutManager layoutManager = finderRecyclerView.getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                FinderRecyclerView.h1(finderRecyclerView, (LinearLayoutManager) layoutManager, null, 2, null);
                finderRecyclerView.setPageChangeListener(this.A);
                finderRecyclerView.setHorizontalSwipeOptimizationEnabled(false);
            }
        } else {
            m2.e("FinderCommentImageFlowUI", "initViews recyclerView is null", null);
        }
        WxRefreshLayout wxRefreshLayout = this.f104025s;
        if (wxRefreshLayout != null) {
            wxRefreshLayout.setOnSimpleAction(new h0(this));
        }
        long j16 = U6().f104057g;
        Iterator it5 = U6().f104061n.iterator();
        int i17 = 0;
        while (true) {
            if (!it5.hasNext()) {
                i17 = -1;
                break;
            } else {
                if (((sf2.y0) it5.next()).getItemId() == j16) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        if (i17 >= 0) {
            RecyclerView recyclerView3 = this.f104024r;
            if (recyclerView3 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(Integer.valueOf(i17));
                Collections.reverse(arrayList4);
                ie0.a.d(recyclerView3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "scrollToComment", "(JZ)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView3.Z0(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(recyclerView3, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "scrollToComment", "(JZ)V", "Undefined", "scrollToPosition", "(I)V");
            }
            RecyclerView recyclerView4 = this.f104024r;
            RecyclerView.LayoutManager layoutManager2 = recyclerView4 != null ? recyclerView4.getLayoutManager() : null;
            if (layoutManager2 != null && (recyclerView = this.f104024r) != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnPreDrawListener(new t0(this, layoutManager2, i17));
            }
        }
        kotlinx.coroutines.x0 x0VarB = us4.m.b(this);
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        kotlinx.coroutines.l.d(x0VarB, f3Var, null, new s(this, null), 2, null);
        kotlinx.coroutines.l.d(us4.m.b(this), f3Var, null, new v(this, null), 2, null);
        kotlinx.coroutines.l.d(us4.m.b(this), f3Var, null, new x(this, null), 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        dead();
        FinderCommentFooter finderCommentFooter = this.f104032z;
        if (finderCommentFooter != null) {
            finderCommentFooter.u();
        }
        if (this.M != 0) {
            bv4.m mVarC = bv4.n0.c(f5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((w6) ((f5) mVarC)).tg(d5.f329420d, false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        if (this.M == 0 || isFinishing()) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(f5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((w6) ((f5) mVarC)).zf(false, this.M, isFinishing());
        this.N = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.M == 0 || !this.N) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(f5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((w6) ((f5) mVarC)).zf(true, this.M, false);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        RecyclerView recyclerView;
        super.onStart();
        int size = U6().f104061n.size();
        int i16 = U6().f104062o;
        if (!(i16 >= 0 && i16 < size) || (recyclerView = this.f104024r) == null) {
            return;
        }
        int i17 = U6().f104062o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "onStart", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "onStart", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        U6().f104062o = this.A.f104120f;
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$ImageRecyclerView;", "Lcom/tencent/mm/plugin/finder/event/recyclerview/FinderRecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes3.dex */
    public static final class ImageRecyclerView extends FinderRecyclerView {

        /* renamed from: p2, reason: collision with root package name */
        public float f104033p2;

        /* renamed from: q2, reason: collision with root package name */
        public float f104034q2;

        /* renamed from: r2, reason: collision with root package name */
        public Float f104035r2;

        /* renamed from: s2, reason: collision with root package name */
        public Float f104036s2;

        /* renamed from: t2, reason: collision with root package name */
        public final float[] f104037t2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageRecyclerView(Context context, AttributeSet attrs) {
            super(context, attrs);
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(attrs, "attrs");
            this.f104037t2 = new float[9];
        }

        @Override // com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            MultiTouchImageView multiTouchImageView;
            i75.c loadMoreFooter;
            View view;
            Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                this.f104033p2 = motionEvent.getX();
                this.f104034q2 = motionEvent.getY();
            } else {
                if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                    this.f104035r2 = null;
                    this.f104036s2 = null;
                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                    this.f104035r2 = Float.valueOf(motionEvent.getX() - this.f104033p2);
                    this.f104036s2 = Float.valueOf(motionEvent.getY() - this.f104034q2);
                    Float f16 = this.f104035r2;
                    kotlin.jvm.internal.o.d(f16);
                    float fFloatValue = f16.floatValue();
                    Float f17 = this.f104036s2;
                    kotlin.jvm.internal.o.d(f17);
                    float fFloatValue2 = f17.floatValue();
                    if (motionEvent.getPointerCount() > 1 || Math.abs(fFloatValue) >= Math.abs(fFloatValue2)) {
                        return false;
                    }
                    ViewParent parent = getParent();
                    WxRefreshLayout wxRefreshLayout = parent instanceof WxRefreshLayout ? (WxRefreshLayout) parent : null;
                    if (!kotlin.jvm.internal.o.a((wxRefreshLayout == null || (loadMoreFooter = wxRefreshLayout.getLoadMoreFooter()) == null || (view = loadMoreFooter.getView()) == null) ? null : Float.valueOf(view.getTranslationY()), 0.0f)) {
                        return true;
                    }
                    View childAt = getChildAt(0);
                    FinderCommentImageGalleryView finderCommentImageGalleryView = childAt != null ? (FinderCommentImageGalleryView) childAt.findViewById(R.id.tam) : null;
                    View selectedView = finderCommentImageGalleryView != null ? finderCommentImageGalleryView.getSelectedView() : null;
                    MultiTouchImageView multiTouchImageView2 = selectedView instanceof MultiTouchImageView ? (MultiTouchImageView) selectedView : null;
                    if (multiTouchImageView2 != null) {
                        Matrix imageMatrix = multiTouchImageView2.getImageMatrix();
                        float[] fArr = this.f104037t2;
                        imageMatrix.getValues(fArr);
                        float scale = multiTouchImageView2.getScale() * multiTouchImageView2.getImageHeight();
                        if (Float.isNaN(scale)) {
                            return true;
                        }
                        float f18 = fArr[5];
                        float f19 = scale + f18;
                        if (f18 < 0.0f && f19 > finderCommentImageGalleryView.getHeight()) {
                            return false;
                        }
                        if (Math.abs(f18 - 0.0f) >= 0.001d || Math.abs(f19 - finderCommentImageGalleryView.getHeight()) >= 0.001d) {
                            if (f18 >= 0.0f && fFloatValue2 > 0.0f) {
                                View selectedView2 = finderCommentImageGalleryView.getSelectedView();
                                multiTouchImageView = selectedView2 instanceof MultiTouchImageView ? (MultiTouchImageView) selectedView2 : null;
                                if (multiTouchImageView != null) {
                                    int height = finderCommentImageGalleryView.getHeight();
                                    e1 e1Var = finderCommentImageGalleryView.f97554v1;
                                    e1Var.getClass();
                                    Matrix imageMatrix2 = multiTouchImageView.getImageMatrix();
                                    float[] fArr2 = e1Var.f369325a;
                                    imageMatrix2.getValues(fArr2);
                                    float scale2 = multiTouchImageView.getScale() * multiTouchImageView.getImageHeight();
                                    float f26 = height;
                                    multiTouchImageView.c(0.0f, (scale2 < f26 ? (f26 / 2.0f) - (scale2 / 2.0f) : 0.0f) - fArr2[5]);
                                }
                            } else {
                                if (f19 > finderCommentImageGalleryView.getHeight() || fFloatValue2 >= 0.0f) {
                                    return false;
                                }
                                View selectedView3 = finderCommentImageGalleryView.getSelectedView();
                                multiTouchImageView = selectedView3 instanceof MultiTouchImageView ? (MultiTouchImageView) selectedView3 : null;
                                if (multiTouchImageView != null) {
                                    int height2 = finderCommentImageGalleryView.getHeight();
                                    d1 d1Var = finderCommentImageGalleryView.f97555w1;
                                    d1Var.getClass();
                                    Matrix imageMatrix3 = multiTouchImageView.getImageMatrix();
                                    float[] fArr3 = d1Var.f369317a;
                                    imageMatrix3.getValues(fArr3);
                                    float scale3 = multiTouchImageView.getScale() * multiTouchImageView.getImageHeight();
                                    float f27 = fArr3[5] + scale3;
                                    float f28 = height2;
                                    if (scale3 < f28) {
                                        f28 = (f28 / 2.0f) + (scale3 / 2.0f);
                                    }
                                    multiTouchImageView.c(0.0f, f28 - f27);
                                }
                            }
                        }
                        return true;
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageRecyclerView(Context context, AttributeSet attrs, int i16) {
            super(context, attrs, i16);
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(attrs, "attrs");
            this.f104037t2 = new float[9];
        }
    }
}
