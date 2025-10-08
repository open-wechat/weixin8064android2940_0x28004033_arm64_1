package com.tencent.mm.ui.tools;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.DoFavoriteEvent;

/* loaded from: classes3.dex */
public class qa implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197379d;

    public qa(ShowVideoUI showVideoUI) {
        this.f197379d = showVideoUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        ShowVideoUI showVideoUI = this.f197379d;
        if (itemId != 1) {
            if (itemId == 2) {
                showVideoUI.R6(showVideoUI.f196973g, showVideoUI);
                return;
            }
            if (itemId != 3) {
                return;
            }
            if (showVideoUI.f196981r) {
                v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
                ShowVideoUI showVideoUI2 = this.f197379d;
                ((u40.s) vVar).Ca(showVideoUI2, showVideoUI2.f196988y, showVideoUI2.L, 2, 4, 2);
            }
            showVideoUI.getClass();
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            int intExtra = showVideoUI.getIntent().getIntExtra("key_favorite_source_type", 1);
            com.tencent.mm.pluginsdk.model.x1.h(doFavoriteEvent, 1, showVideoUI.f196973g, showVideoUI.f196972f, 0, "", "", true);
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212565i = showVideoUI;
            d4Var.f212569m = intExtra;
            doFavoriteEvent.e();
            if (showVideoUI.f196981r) {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).cb(2);
                return;
            }
            return;
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        rz4.a aVar = new rz4.a();
        String str = showVideoUI.f196973g;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        aVar.s(str);
        String str2 = showVideoUI.f196972f;
        aVar.o(str2 != null ? str2 : "");
        aVar.r(showVideoUI.f196974h);
        ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
        AppCompatActivity context = showVideoUI.getContext();
        ds2.r rVarA = ds2.r.a(1);
        rVarA.f215819d.f215830a = 9;
        ((b45.d0) b0Var).da(context, aVar, rVarA);
        if (showVideoUI.getIntent().hasExtra("jumpChat")) {
            ql3.f.INSTANCE.c(25464, 27, 0, 2);
        }
        if (showVideoUI.f196981r) {
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).cb(1);
            v40.v vVar2 = (v40.v) bv4.n0.c(v40.v.class);
            ShowVideoUI showVideoUI3 = this.f197379d;
            ((u40.s) vVar2).Ca(showVideoUI3, showVideoUI3.f196988y, showVideoUI3.L, 2, 4, 1);
        }
    }
}
