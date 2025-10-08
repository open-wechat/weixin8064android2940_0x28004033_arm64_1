package com.tencent.mm.plugin.fav.ui.detail;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95200d;

    public v(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95200d = favoriteFileDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95200d;
        if (!FavoriteFileDetailUI.W6(favoriteFileDetailUI.G) || favoriteFileDetailUI.F.S0() || x8.K0(favoriteFileDetailUI.G.f416107s)) {
            FavoriteFileDetailUI.P6(favoriteFileDetailUI);
        } else {
            o3 o3Var = new o3(favoriteFileDetailUI.getContext(), 1, 2, false);
            o3Var.m(favoriteFileDetailUI.getResources().getString(R.string.f46319sg), favoriteFileDetailUI.getResources().getString(R.string.dsz));
            o3Var.o(0);
            oj.o0(o3Var.C.getPaint(), 0.8f);
            o3Var.u(favoriteFileDetailUI.getResources().getColor(R.color.a0c));
            t tVar = new t(this, o3Var);
            u uVar = new u(this, o3Var);
            o3Var.D = tVar;
            o3Var.E = uVar;
            o3Var.q(favoriteFileDetailUI.getString(R.string.f47130dt2));
            TextView textView = new TextView(favoriteFileDetailUI.getContext());
            textView.setText(R.string.f47129dt1);
            textView.setTextColor(favoriteFileDetailUI.getColor(R.color.f35557fa));
            textView.setTextSize(14.0f);
            o3Var.j(textView);
            o3Var.A();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
