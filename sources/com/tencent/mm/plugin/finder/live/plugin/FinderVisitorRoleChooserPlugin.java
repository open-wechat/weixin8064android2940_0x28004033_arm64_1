package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import kotlin.Metadata;
import wq4.k91;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B%\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0010\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/plugin/FinderVisitorRoleChooserPlugin;", "Landroid/widget/RelativeLayout;", "Lwq4/k91;", "aliasInfo", "Loh5/f0;", "setVisitorRole", "", "d", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderVisitorRoleChooserPlugin extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: e, reason: collision with root package name */
    public LiveBottomSheetPanel f105890e;

    /* renamed from: f, reason: collision with root package name */
    public View f105891f;

    /* renamed from: g, reason: collision with root package name */
    public RecyclerView f105892g;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f105893h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f105894i;

    /* renamed from: m, reason: collision with root package name */
    public od2.v8 f105895m;

    public FinderVisitorRoleChooserPlugin(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "FinderLiveVisitorRoleChooserPlugin";
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVisitorRole(k91 k91Var) {
        int integer = k91Var.getInteger(2);
        int integer2 = k12.b.f285577e.u1().getInteger(4);
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "setVisitorRole chooseType:" + integer + ", curRoleType:" + integer2, null);
        if (integer != integer2) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            new i62.i0(np2.c.e(context), integer, null, null, new qk0(this, integer), 12, null).j();
        }
        di5.l lVar = this.f105893h;
        if (lVar != null) {
            b(false);
            lVar.invoke(Integer.valueOf(integer));
            this.f105893h = null;
        }
    }

    public final void b(boolean z16) {
        Context context;
        Integer num;
        if (!z16) {
            Context context2 = getContext();
            context = context2 instanceof Activity ? context2 : null;
            if (context == null || (num = this.f105894i) == null) {
                return;
            }
            int iIntValue = num.intValue();
            Window window = ((Activity) context).getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            window.setStatusBarColor(iIntValue);
            return;
        }
        Context context3 = getContext();
        context = context3 instanceof Activity ? context3 : null;
        if (context != null) {
            Window window2 = ((Activity) context).getWindow();
            kotlin.jvm.internal.o.f(window2, "getWindow(...)");
            if (com.tencent.mm.ui.oj.C()) {
                window2.setStatusBarColor(Color.parseColor("#05FFFFFF"));
            } else {
                window2.setStatusBarColor(Color.parseColor("#05000000"));
            }
        }
    }

    public final void c() {
        setId(R.id.f41006ea4);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b1a, this);
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewInflate.findViewById(R.id.p4a);
        this.f105890e = liveBottomSheetPanel;
        if (liveBottomSheetPanel != null) {
            liveBottomSheetPanel.setTranslationY(com.tencent.mm.ui.nk.b(viewInflate.getContext()).y);
            liveBottomSheetPanel.setOnVisibilityListener(rk0.f108149d);
        }
        View viewFindViewById = viewInflate.findViewById(R.id.asv);
        this.f105891f = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new sk0(this));
        }
        this.f105892g = (RecyclerView) viewInflate.findViewById(R.id.p4b);
        TextView textView = (TextView) viewInflate.findViewById(R.id.b5w);
        if (textView != null) {
            textView.setOnClickListener(new tk0(this));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = com.tencent.mm.ui.nk.c(textView.getContext());
            }
        }
        od2.v8 v8Var = new od2.v8();
        this.f105895m = v8Var;
        v8Var.f318643d = new uk0(this);
        RecyclerView recyclerView = this.f105892g;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setAdapter(this.f105895m);
        }
        Context context = getContext();
        if (!(context instanceof Activity)) {
            context = null;
        }
        this.f105894i = context != null ? Integer.valueOf(((Activity) context).getWindow().getStatusBarColor()) : null;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public FinderVisitorRoleChooserPlugin(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.TAG = "FinderLiveVisitorRoleChooserPlugin";
        c();
    }
}
