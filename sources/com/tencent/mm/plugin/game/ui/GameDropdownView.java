package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class GameDropdownView extends TextView implements View.OnClickListener, PopupWindow.OnDismissListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132337d;

    /* renamed from: e, reason: collision with root package name */
    public final l3 f132338e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f132339f;

    /* renamed from: g, reason: collision with root package name */
    public int f132340g;

    /* renamed from: h, reason: collision with root package name */
    public int f132341h;

    /* renamed from: i, reason: collision with root package name */
    public j3 f132342i;

    /* renamed from: m, reason: collision with root package name */
    public View f132343m;

    /* renamed from: n, reason: collision with root package name */
    public final View.OnClickListener f132344n;

    public GameDropdownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132340g = 0;
        this.f132341h = 0;
        this.f132342i = null;
        this.f132343m = null;
        this.f132344n = new i3(this);
        this.f132337d = context;
        this.f132338e = new l3(context);
        setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentSelection(int i16) {
        l3 l3Var = this.f132338e;
        if (l3Var.getContentView() == null || !(l3Var.getContentView() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) l3Var.getContentView();
        int i17 = this.f132341h;
        if (i16 > i17 || this.f132340g > i17 || !(viewGroup.getChildAt(i16) instanceof TextView) || !(viewGroup.getChildAt(this.f132340g) instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) viewGroup.getChildAt(this.f132340g);
        Context context = this.f132337d;
        textView.setTextColor(context.getResources().getColor(R.color.f36062tk));
        ((TextView) viewGroup.getChildAt(i16)).setTextColor(context.getResources().getColor(R.color.a0c));
        setText((CharSequence) this.f132339f.get(i16));
        j3 j3Var = this.f132342i;
        if (j3Var != null && this.f132340g != i16) {
            l4 l4Var = (l4) j3Var;
            l4Var.getClass();
            LinkedList linkedList = new LinkedList();
            GameLibraryUI gameLibraryUI = l4Var.f133017a;
            linkedList.addAll(gameLibraryUI.f132477p.keySet());
            if (i16 <= linkedList.size() - 1) {
                int iIntValue = ((Integer) linkedList.get(i16)).intValue();
                gameLibraryUI.f132478q = iIntValue;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLibraryUI", "Selected SortType: %d", Integer.valueOf(iIntValue));
                gameLibraryUI.f132481t = 0;
                gameLibraryUI.L6();
                com.tencent.mm.game.report.l.c(gameLibraryUI, 11, 1111, gameLibraryUI.f132478q + gameLibraryUI.C, 2, gameLibraryUI.B, null);
            }
        }
        this.f132340g = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameDropdownView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l3 l3Var = this.f132338e;
        if (l3Var.isShowing()) {
            l3Var.dismiss();
        } else {
            View view2 = this.f132343m;
            if (view2 == null) {
                l3Var.showAsDropDown(this);
            } else {
                l3Var.showAsDropDown(view2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameDropdownView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setVisibility(8);
    }

    public void setAnchorView(View view) {
        this.f132343m = view;
    }

    public void setOnSelectionChangedListener(j3 j3Var) {
        this.f132342i = j3Var;
    }
}
