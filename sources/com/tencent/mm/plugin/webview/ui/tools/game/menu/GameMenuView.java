package com.tencent.mm.plugin.webview.ui.tools.game.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import lk4.d;
import lk4.f;
import lk4.m;
import lk4.q;

/* loaded from: classes6.dex */
public class GameMenuView extends LinearLayout {

    /* renamed from: d */
    public final Context f174734d;

    /* renamed from: e */
    public final LayoutInflater f174735e;

    /* renamed from: f */
    public View f174736f;

    /* renamed from: g */
    public LinearLayout f174737g;

    /* renamed from: h */
    public LinearLayout f174738h;

    /* renamed from: i */
    public q f174739i;

    /* renamed from: m */
    public f f174740m;

    /* renamed from: n */
    public d f174741n;

    /* renamed from: o */
    public final boolean f174742o;

    public GameMenuView(Context context) {
        super(context, null);
        this.f174742o = false;
        this.f174734d = context;
        this.f174735e = LayoutInflater.from(context);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f174742o = displayMetrics.widthPixels > displayMetrics.heightPixels;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuView r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuView.a(com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuView):void");
    }

    public final void b() {
        View viewInflate;
        boolean z16 = this.f174742o;
        LayoutInflater layoutInflater = this.f174735e;
        if (z16) {
            setOrientation(0);
            layoutInflater.inflate(R.layout.bh4, (ViewGroup) this, true);
            viewInflate = layoutInflater.inflate(R.layout.bh1, (ViewGroup) this, true);
        } else {
            setOrientation(1);
            layoutInflater.inflate(R.layout.bh5, (ViewGroup) this, true);
            viewInflate = layoutInflater.inflate(R.layout.bh2, (ViewGroup) this, true);
        }
        this.f174736f = viewInflate.findViewById(R.id.gnb);
        this.f174737g = (LinearLayout) viewInflate.findViewById(R.id.gna);
        this.f174738h = (LinearLayout) viewInflate.findViewById(R.id.gnc);
    }

    public void setAdapter(q qVar) {
        this.f174739i = qVar;
        qVar.registerDataSetObserver(new m(this));
        qVar.notifyDataSetChanged();
    }

    public void setDismissListener(d dVar) {
        this.f174741n = dVar;
    }

    public void setGameMenuItemSelectedListener(f fVar) {
        this.f174740m = fVar;
    }

    public GameMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f174742o = false;
        this.f174734d = context;
        b();
    }
}
