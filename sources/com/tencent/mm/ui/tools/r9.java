package com.tencent.mm.ui.tools;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class r9 implements tw4.e8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197392a;

    public r9(ShowImageUI showImageUI) {
        this.f197392a = showImageUI;
    }

    @Override // tw4.e8
    public void a() {
        ShowImageUI showImageUI = this.f197392a;
        boolean z16 = showImageUI.f196954q;
        if (z16) {
            if (z16) {
                View viewFindViewById = showImageUI.findViewById(R.id.ght);
                View viewFindViewById2 = showImageUI.findViewById(R.id.tvk);
                viewFindViewById2.setBackgroundColor(showImageUI.getResources().getColor(R.color.f35550f3));
                RelativeLayout relativeLayout = showImageUI.f196956s;
                if (relativeLayout != null) {
                    gw4.b.b(relativeLayout).j(new u8(showImageUI, viewFindViewById)).n(new t8(showImageUI, viewFindViewById, viewFindViewById2)).f(150L).k();
                }
            }
            showImageUI.R6(false);
            return;
        }
        if (!z16) {
            View viewFindViewById3 = showImageUI.findViewById(R.id.ght);
            showImageUI.setNavigationbarColor(showImageUI.getResources().getColor(R.color.f35393an));
            View viewFindViewById4 = showImageUI.findViewById(R.id.tvk);
            viewFindViewById4.setBackgroundColor(showImageUI.getResources().getColor(R.color.f35393an));
            RelativeLayout relativeLayout2 = showImageUI.f196956s;
            if (relativeLayout2 != null) {
                gw4.b.b(relativeLayout2).j(new w8(showImageUI, viewFindViewById3)).n(new v8(showImageUI, viewFindViewById3, viewFindViewById4)).f(150L).k();
            }
        }
        showImageUI.R6(true);
    }

    @Override // tw4.e8
    public void b() {
    }
}
