package com.tencent.mm.plugin.profile.ui.tab.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ng3.a0;
import ng3.b0;
import ng3.c0;
import ph5.q1;
import ph5.z;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B#\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0014\u0010\u0018R0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR0\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "Landroid/widget/TextView;", "Loh5/f0;", "m", "Ldi5/l;", "getOnClickExpandBtn", "()Ldi5/l;", "setOnClickExpandBtn", "(Ldi5/l;)V", "onClickExpandBtn", "n", "getOnClickCollapseBtn", "setOnClickCollapseBtn", "onClickCollapseBtn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ProfileLiveNotifyTextLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final View f145453d;

    /* renamed from: e, reason: collision with root package name */
    public final View f145454e;

    /* renamed from: f, reason: collision with root package name */
    public final MMNeat7extView f145455f;

    /* renamed from: g, reason: collision with root package name */
    public final MMNeat7extView f145456g;

    /* renamed from: h, reason: collision with root package name */
    public final View f145457h;

    /* renamed from: i, reason: collision with root package name */
    public final View f145458i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public l onClickExpandBtn;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public l onClickCollapseBtn;

    /* renamed from: o, reason: collision with root package name */
    public final Set f145461o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileLiveNotifyTextLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.f45380cb0, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.icj);
        o.f(viewFindViewById, "findViewById(...)");
        this.f145453d = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ich);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f145454e = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ick);
        o.f(viewFindViewById3, "findViewById(...)");
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewFindViewById3;
        this.f145455f = mMNeat7extView;
        View viewFindViewById4 = findViewById(R.id.ici);
        o.f(viewFindViewById4, "findViewById(...)");
        MMNeat7extView mMNeat7extView2 = (MMNeat7extView) viewFindViewById4;
        this.f145456g = mMNeat7extView2;
        View viewFindViewById5 = findViewById(R.id.icg);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f145457h = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.icf);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f145458i = viewFindViewById6;
        this.f145461o = z.y0(new View[]{viewFindViewById, viewFindViewById2, mMNeat7extView, mMNeat7extView2, viewFindViewById5, viewFindViewById6});
        viewFindViewById5.setOnClickListener(new a0(this));
        viewFindViewById6.setOnClickListener(new b0(this));
    }

    public static final void a(ProfileLiveNotifyTextLayout profileLiveNotifyTextLayout, View view) {
        profileLiveNotifyTextLayout.getClass();
        Object parent = view.getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        view2.post(new c0(profileLiveNotifyTextLayout, view, view2));
    }

    public final void b(View... viewArr) {
        HashSet hashSet = new HashSet();
        for (View view : viewArr) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout", "batchSetVisible", "([Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout", "batchSetVisible", "([Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            hashSet.add(view);
        }
        for (View view2 : q1.e(this.f145461o, hashSet)) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout", "batchSetVisible", "([Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout", "batchSetVisible", "([Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final l getOnClickCollapseBtn() {
        return this.onClickCollapseBtn;
    }

    public final l getOnClickExpandBtn() {
        return this.onClickExpandBtn;
    }

    public final void setOnClickCollapseBtn(l lVar) {
        this.onClickCollapseBtn = lVar;
    }

    public final void setOnClickExpandBtn(l lVar) {
        this.onClickExpandBtn = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileLiveNotifyTextLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.f45380cb0, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.icj);
        o.f(viewFindViewById, "findViewById(...)");
        this.f145453d = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ich);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f145454e = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ick);
        o.f(viewFindViewById3, "findViewById(...)");
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewFindViewById3;
        this.f145455f = mMNeat7extView;
        View viewFindViewById4 = findViewById(R.id.ici);
        o.f(viewFindViewById4, "findViewById(...)");
        MMNeat7extView mMNeat7extView2 = (MMNeat7extView) viewFindViewById4;
        this.f145456g = mMNeat7extView2;
        View viewFindViewById5 = findViewById(R.id.icg);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f145457h = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.icf);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f145458i = viewFindViewById6;
        this.f145461o = z.y0(new View[]{viewFindViewById, viewFindViewById2, mMNeat7extView, mMNeat7extView2, viewFindViewById5, viewFindViewById6});
        viewFindViewById5.setOnClickListener(new a0(this));
        viewFindViewById6.setOnClickListener(new b0(this));
    }
}
