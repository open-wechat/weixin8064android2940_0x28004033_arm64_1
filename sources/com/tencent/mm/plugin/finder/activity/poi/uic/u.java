package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.DeleteFavoriteEvent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.fav.ui.z9;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.model.y1;
import com.tencent.mm.sdk.platformtools.m2;
import dl.x3;
import java.util.ArrayList;
import vz1.b4;
import vz1.d4;
import wq4.bm0;
import wq4.kw5;
import wq4.tl0;

/* loaded from: classes2.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96280d;

    public u(u0 u0Var) {
        this.f96280d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$initDrawerHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f96280d;
        u0Var.getClass();
        u0Var.P = ((z9) ((b4) bv4.n0.c(b4.class))).aa(u0Var.N3());
        m2.j(u0Var.f96282g, "doFavorite favId=" + u0Var.P + ", favorited=" + u0Var.N, null);
        if (u0Var.N) {
            DeleteFavoriteEvent deleteFavoriteEvent = new DeleteFavoriteEvent();
            int i16 = u0Var.P;
            x3 x3Var = deleteFavoriteEvent.f51431g;
            x3Var.f214547b = i16;
            x3Var.f214548c = 9;
            x3Var.f214549d = "";
            deleteFavoriteEvent.e();
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("kfavorite", true);
            kw5 kw5Var = u0Var.f96292t;
            if (kw5Var != null) {
                String str = u0Var.f96290r;
                intent2.putExtra("kPoiName", str == null || str.length() == 0 ? kw5Var.getString(3) : u0Var.f96290r);
                intent2.putExtra("kwebmap_slat", kw5Var.getFloat(1));
                intent2.putExtra("kwebmap_lng", kw5Var.getFloat(0));
                intent2.putExtra("Kwebmap_locaion", kw5Var.getString(4));
                intent2.putExtra("kPoiid", kw5Var.getString(5));
                intent2.putExtra("KIsFromPoiList", kw5Var.getBoolean(16));
                intent2.putExtra("KPoiCategoryTips", kw5Var.getString(17));
                intent2.putExtra("kPoiBusinessHour", kw5Var.getString(18));
                intent2.putExtra("KPoiPhone", kw5Var.getString(19));
                intent2.putExtra("KPoiPriceTips", kw5Var.getFloat(20));
            }
            AppCompatActivity activity = u0Var.getActivity();
            if (activity != null && (intent = activity.getIntent()) != null) {
                String stringExtra = intent.getStringExtra("kBuildingID");
                if (stringExtra != null) {
                    intent2.putExtra("kBuildingID", stringExtra);
                }
                String stringExtra2 = intent.getStringExtra("kFloorName");
                if (stringExtra2 != null) {
                    intent2.putExtra("kFloorName", stringExtra2);
                }
                String stringExtra3 = intent.getStringExtra("kRemark");
                if (stringExtra3 != null) {
                    intent2.putExtra("kRemark", stringExtra3);
                }
            }
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            ((y1) ((d4) bv4.n0.c(d4.class))).getClass();
            x1.l(doFavoriteEvent, intent2);
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            tl0 tl0Var = d4Var.f212557a;
            bm0 bm0Var = tl0Var != null ? tl0Var.f410836d : null;
            if (bm0Var != null) {
                bm0Var.i(u0Var.N3());
            }
            d4Var.f212565i = u0Var.getActivity();
            d4Var.f212569m = 42;
            doFavoriteEvent.e();
        }
        u0Var.N = !u0Var.N;
        u0Var.R3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$initDrawerHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
