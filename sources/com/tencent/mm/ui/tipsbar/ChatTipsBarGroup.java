package com.tencent.mm.ui.tipsbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.component.n8;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import hx4.k0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wk5.n0;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0003-./B\u001d\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u00a2\u0006\u0004\b+\u0010,J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/ui/tipsbar/ChatTipsBarGroup;", "Landroid/widget/FrameLayout;", "", "paddingTopToSet", "Loh5/f0;", "setListViewPaddingTop", "visibility", "setVisibility", "Ljava/util/ArrayList;", "Lc75/c;", "Lkotlin/collections/ArrayList;", "q", "Ljava/util/ArrayList;", "getDataList", "()Ljava/util/ArrayList;", "dataList", "Ljava/lang/ref/WeakReference;", "Lnx4/c;", "r", "Ljava/lang/ref/WeakReference;", "getChattingContextRef", "()Ljava/lang/ref/WeakReference;", "setChattingContextRef", "(Ljava/lang/ref/WeakReference;)V", "chattingContextRef", "Landroid/view/View$OnClickListener;", "s", "Landroid/view/View$OnClickListener;", "getSelfClickListener", "()Landroid/view/View$OnClickListener;", "selfClickListener", "", "t", "Ljava/lang/String;", "getCurTalkerName", "()Ljava/lang/String;", "setCurTalkerName", "(Ljava/lang/String;)V", "curTalkerName", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/ui/tipsbar/c", "com/tencent/mm/ui/tipsbar/d", "com/tencent/mm/ui/tipsbar/e", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ChatTipsBarGroup extends FrameLayout {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f196689v = 0;

    /* renamed from: d, reason: collision with root package name */
    public final MaxHeightWxRecyclerView f196690d;

    /* renamed from: e, reason: collision with root package name */
    public final RelativeLayout f196691e;

    /* renamed from: f, reason: collision with root package name */
    public final View f196692f;

    /* renamed from: g, reason: collision with root package name */
    public final View f196693g;

    /* renamed from: h, reason: collision with root package name */
    public final View f196694h;

    /* renamed from: i, reason: collision with root package name */
    public final View f196695i;

    /* renamed from: m, reason: collision with root package name */
    public final View f196696m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f196697n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f196698o;

    /* renamed from: p, reason: collision with root package name */
    public final d f196699p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final ArrayList dataList;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public WeakReference chattingContextRef;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final View.OnClickListener selfClickListener;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public String curTalkerName;

    /* renamed from: u, reason: collision with root package name */
    public final o f196704u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatTipsBarGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        d dVar = new d();
        this.f196699p = dVar;
        this.dataList = dVar.f196712c;
        p pVar = new p(this);
        this.selfClickListener = pVar;
        View.inflate(getContext(), R.layout.f44495s3, this);
        int iH = is4.a.h(context, R.dimen.f36550dv);
        View viewFindViewById = findViewById(R.id.m98);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MaxHeightWxRecyclerView maxHeightWxRecyclerView = (MaxHeightWxRecyclerView) viewFindViewById;
        this.f196690d = maxHeightWxRecyclerView;
        View viewFindViewById2 = findViewById(R.id.hyi);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f196691e = (RelativeLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.b1n);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f196692f = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ovu);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f196693g = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ovt);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f196694h = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f43675ow1);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f196695i = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.ovv);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f196696m = viewFindViewById7;
        maxHeightWxRecyclerView.N(new a(iH));
        maxHeightWxRecyclerView.P(new b(this));
        maxHeightWxRecyclerView.setLayoutManager(new WxLinearLayoutManager(getContext()));
        setOnClickListener(pVar);
        this.curTalkerName = "";
        this.f196704u = new o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setListViewPaddingTop(int i16) {
        nx4.c cVar;
        WeakReference weakReference = this.chattingContextRef;
        if (weakReference == null || (cVar = (nx4.c) weakReference.get()) == null) {
            return;
        }
        ViewGroup viewGroupD = cVar.o().d();
        Object tag = viewGroupD.getTag(R.id.bgd);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (i16 != iIntValue) {
            viewGroupD.setTag(R.id.bgd, Integer.valueOf(i16));
            viewGroupD.setPadding(viewGroupD.getPaddingLeft(), viewGroupD.getPaddingTop() + (i16 - iIntValue), viewGroupD.getPaddingRight(), viewGroupD.getPaddingBottom());
        }
    }

    public final void b() {
        if (!this.f196697n && !this.f196698o && this.f196699p.f196710a == c.f196708e) {
            d();
        }
        setVisibility(8);
        setListViewPaddingTop(0);
        this.f196690d.setAdapter(null);
    }

    public final void c() {
        nx4.c cVar;
        k0 k0Var;
        ChatFooter chatFooter;
        c cVar2 = c.f196708e;
        d dVar = this.f196699p;
        dVar.getClass();
        dVar.f196710a = cVar2;
        c2 adapter = this.f196690d.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        int color = getContext().getResources().getColor(R.color.a07);
        RelativeLayout relativeLayout = this.f196691e;
        relativeLayout.setBackgroundColor(color);
        relativeLayout.setBackgroundResource(R.drawable.afn);
        View view = this.f196692f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f196693g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f196694h;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f196695i;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f196695i;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view5.setAlpha(((Float) arrayList5.get(0)).floatValue());
        ie0.a.f(view5, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toExpandMode", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        WeakReference weakReference = this.chattingContextRef;
        if (weakReference != null && (cVar = (nx4.c) weakReference.get()) != null && (k0Var = (k0) cVar.f315255c.a(k0.class)) != null && (chatFooter = ((n8) k0Var).f187816e) != null) {
            chatFooter.f0(true);
        }
        e();
        if (d3.G4(this.curTalkerName)) {
            g0.INSTANCE.c(27193, 1, 4);
        }
    }

    public final void d() {
        c cVar = c.f196707d;
        d dVar = this.f196699p;
        dVar.getClass();
        dVar.f196710a = cVar;
        c2 adapter = this.f196690d.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.f196691e.setBackgroundColor(getContext().getResources().getColor(R.color.a07));
        View view = this.f196692f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f196693g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f196693g;
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        ArrayList arrayList3 = dVar.f196712c;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = arrayList3.size() > 1 ? is4.a.h(getContext(), R.dimen.f36464bn) : 0;
            view3.setLayoutParams(marginLayoutParams);
        }
        View view4 = this.f196694h;
        int i16 = arrayList3.size() > 1 ? 0 : 8;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i16));
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f196695i;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "toFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        e();
    }

    public final void e() {
        String string;
        d dVar = this.f196699p;
        boolean zA = dVar.a();
        ArrayList arrayList = dVar.f196712c;
        MaxHeightWxRecyclerView maxHeightWxRecyclerView = this.f196690d;
        if (zA) {
            maxHeightWxRecyclerView.setImportantForAccessibility(4);
            string = getContext().getString(R.string.jzd, Integer.valueOf(arrayList.size()));
        } else {
            if (dVar.f196710a == c.f196708e) {
                maxHeightWxRecyclerView.setImportantForAccessibility(1);
                getContext().getString(R.string.jzc, Integer.valueOf(arrayList.size()));
                string = null;
            } else {
                string = "";
            }
        }
        if (string == null || n0.K(string)) {
            setContentDescription(null);
        } else {
            setContentDescription(string);
        }
        this.f196695i.setContentDescription(null);
    }

    public final WeakReference<nx4.c> getChattingContextRef() {
        return this.chattingContextRef;
    }

    public final String getCurTalkerName() {
        return this.curTalkerName;
    }

    public final ArrayList<c75.c> getDataList() {
        return this.dataList;
    }

    public final View.OnClickListener getSelfClickListener() {
        return this.selfClickListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            com.tencent.mm.ui.tipsbar.d r0 = r5.f196699p
            com.tencent.mm.ui.tipsbar.c r1 = r0.f196710a
            com.tencent.mm.ui.tipsbar.c r2 = com.tencent.mm.ui.tipsbar.c.f196707d
            r3 = 1
            r4 = 0
            if (r1 != r2) goto Lc
            r1 = r3
            goto Ld
        Lc:
            r1 = r4
        Ld:
            if (r1 == 0) goto L1d
            java.util.ArrayList r0 = r0.f196712c
            int r0 = r0.size()
            if (r0 <= r3) goto L19
            r0 = r3
            goto L1a
        L19:
            r0 = r4
        L1a:
            if (r0 == 0) goto L1d
            goto L1e
        L1d:
            r3 = r4
        L1e:
            if (r6 == 0) goto L25
            int r6 = r6.getAction()
            goto L26
        L25:
            r6 = -1
        L26:
            android.view.MotionEvent.actionToString(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tipsbar.ChatTipsBarGroup.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public final void setChattingContextRef(WeakReference<nx4.c> weakReference) {
        this.chattingContextRef = weakReference;
    }

    public final void setCurTalkerName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.curTalkerName = str;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        int visibility = getVisibility();
        boolean z16 = visibility == 8 || visibility == 4;
        if (i16 != 0 || !z16) {
            super.setVisibility(i16);
            return;
        }
        setAlpha(0.0f);
        super.setVisibility(i16);
        post(new q(this));
    }
}
