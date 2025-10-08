package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f195416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.b f195417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y9 f195418f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Menu f195419g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f195420h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f195421i;

    public e(View view, androidx.appcompat.app.b bVar, y9 y9Var, Menu menu, View view2, boolean z16) {
        this.f195416d = view;
        this.f195417e = bVar;
        this.f195418f = y9Var;
        this.f195419g = menu;
        this.f195420h = view2;
        this.f195421i = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        View view = this.f195416d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCenterHelper", "setActionTitleCenter, customView measuredWidth inside is %s, customView : %s .", Integer.valueOf(view.getMeasuredWidth()), view);
        androidx.appcompat.app.b bVar = this.f195417e;
        if (view != bVar.j()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ActionBarCenterHelper", "setActionTitleCenter, customView is not equals current actionbar's custom, customView width old = %s customView = %s\uff0c context : %s.", Integer.valueOf(view.getMeasuredWidth()), view, view.getContext());
            if (bVar.j() != null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ActionBarCenterHelper", "setActionTitleCenter, customView is not equals current actionbar's custom, customView width new = %s, customView = %s\uff0c context : %s.", Integer.valueOf(bVar.j().getMeasuredWidth()), bVar.j(), bVar.j().getContext());
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ActionBarCenterHelper", "setActionTitleCenter, actionBar.getCustomView() is null.", null);
            }
        }
        Context context = view.getContext();
        int iB = is4.a.B(context);
        if (!oj.y()) {
            iB = is4.a.B(context);
        } else if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getWindow() != null && activity.getWindow().getDecorView() != null) {
                iB = activity.getWindow().getDecorView().getMeasuredWidth();
            }
        }
        int measuredWidth = view.getMeasuredWidth();
        if (measuredWidth == 0 && "com.tencent.mm.ui.chatting.ChattingUIFragment".equals(this.f195418f.v())) {
            Menu menu = this.f195419g;
            if (menu == null || menu.size() <= 0) {
                i16 = 0;
            } else {
                i16 = 0;
                for (int i17 = 0; i17 < menu.size(); i17++) {
                    MenuItem item = menu.getItem(i17);
                    if (item != null && item.isEnabled() && item.isVisible()) {
                        i16++;
                    }
                }
            }
            int dimension = (i16 > 1 ? i16 : 1) * ((int) view.getContext().getResources().getDimension(R.dimen.f36530db));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCenterHelper", "setActionTitleCenter, menu width is %s, defaultMenuWidth: %s.", Integer.valueOf(i16 * ((int) view.getContext().getResources().getDimension(R.dimen.f36530db))), Integer.valueOf(dimension));
            measuredWidth = iB - dimension;
        }
        View view2 = this.f195420h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/ActionBarCenterHelper$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/ActionBarCenterHelper$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f195420h;
        if (view3 == null || measuredWidth == 0) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.actionbar_up_indicator);
        int dimension2 = (int) view.getResources().getDimension(R.dimen.f36535df);
        if (viewFindViewById != null) {
            dimension2 = viewFindViewById.getMeasuredWidth();
        }
        if (!this.f195421i) {
            View viewFindViewById2 = view.findViewById(R.id.f39276h1);
            if (viewFindViewById2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
                marginLayoutParams.leftMargin = 0;
                viewFindViewById2.setLayoutParams(marginLayoutParams);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            marginLayoutParams2.leftMargin = dimension2;
            view3.setLayoutParams(marginLayoutParams2);
            return;
        }
        int left = view.getLeft();
        int i18 = (iB - measuredWidth) - left;
        int iMax = Math.max(i18 - left, dimension2);
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
        marginLayoutParams3.width = iB - ((iMax + left) * 2);
        marginLayoutParams3.leftMargin = iMax;
        view3.setLayoutParams(marginLayoutParams3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCenterHelper", "setActionTitleCenter, backViewWidth: %s, menuAreaWidth: %s, leftMargin: %s, titleWidth: %s, activityWidth: %s, customMeasuredWidth: %s, customPadding: %s, customRealWidth: %s.", Integer.valueOf(dimension2), Integer.valueOf(i18), Integer.valueOf(iMax), Integer.valueOf(marginLayoutParams3.width), Integer.valueOf(iB), Integer.valueOf(measuredWidth), Integer.valueOf(left), Integer.valueOf(view.getWidth()));
        if (viewFindViewById != null) {
            if (iMax != 0) {
                dimension2 = 0;
            }
            view3.setPadding(dimension2, 0, dimension2, 0);
        }
    }
}
