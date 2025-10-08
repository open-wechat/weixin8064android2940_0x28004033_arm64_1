package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class zc extends UIComponent implements h54.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f164493d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f164494e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f164495f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(AppCompatActivity activity) throws Resources.NotFoundException {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f164493d = oh5.h.a(new wc(this));
        this.f164494e = oh5.h.a(new vc(this));
        this.f164495f = oh5.h.a(new yc(this));
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36518cz);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36490c9);
    }

    public final void B3() {
        String string;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(cb.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ArrayList arrayList = ((cb) c1VarA).f163852e;
        r44.f0 f0Var = r44.f0.f341985a;
        w54.b bVarK = f0Var.k();
        int iA = bVarK.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusNotifyItemUIC", "checkNotifyItem: dataList:" + arrayList.size() + " showTipsType:" + iA + ' ', null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(C3(), ph5.c1.j(new oh5.l("status_scenesessionid", ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).da()), new oh5.l("status_notif_new_msg_cnt_comment", Integer.valueOf(f0Var.j(-1))), new oh5.l("status_notif_new_msg_cnt_like", Integer.valueOf(f0Var.l())), new oh5.l("status_notif_new_msg_cnt", Integer.valueOf(bVarK.f389063b))));
        if (iA == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusNotifyItemUIC", "hideNotifyView: ", null);
            ViewGroup viewGroupC3 = C3();
            if (viewGroupC3 == null) {
                return;
            }
            viewGroupC3.setVisibility(8);
            return;
        }
        ViewGroup viewGroupC32 = C3();
        if (viewGroupC32 != null) {
            viewGroupC32.setVisibility(0);
        }
        e54.x xVar = e54.x.f218689d;
        Activity context = getContext();
        LinearLayout linearLayout = (LinearLayout) ((oh5.n) this.f164494e).getValue();
        kotlin.jvm.internal.o.g(context, "context");
        HashMap avatarSizeMap = e54.x.f218691f;
        kotlin.jvm.internal.o.g(avatarSizeMap, "avatarSizeMap");
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        List listL = f0Var.L();
        if (listL.size() != 0) {
            String str = (String) listL.get(0);
            ImageView imageView = new ImageView(context);
            if (linearLayout != null) {
                linearLayout.addView(imageView);
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            int i16 = e54.x.f218690e;
            if (layoutParams2 != null) {
                layoutParams2.width = i16;
            }
            if (layoutParams2 != null) {
                layoutParams2.height = i16;
            }
            int iB = is4.a.b(context, 1);
            imageView.setPadding(iB, iB, iB, iB);
            imageView.setImageResource(R.raw.default_avatar);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
        }
        w54.b bVarK2 = f0Var.k();
        TextView textView = (TextView) ((oh5.n) this.f164495f).getValue();
        oj.p0(textView != null ? textView.getPaint() : null);
        if (textView != null) {
            int iA2 = bVarK2.a();
            if (iA2 != 1) {
                string = iA2 != 2 ? "" : getString(R.string.jw_);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusNotifyItemUIC", "showNotifyView: num:%" + bVarK2.f389063b, null);
                string = getContext().getString(R.string.jwa, Integer.valueOf(bVarK2.f389063b));
            }
            textView.setText(string);
        }
        ViewGroup viewGroupC33 = C3();
        if (viewGroupC33 != null) {
            viewGroupC33.setOnClickListener(new xc(this));
        }
    }

    public final ViewGroup C3() {
        return (ViewGroup) ((oh5.n) this.f164493d).getValue();
    }

    @Override // h54.b
    public void H3(String event, int i16, String str) {
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusNotifyItemUIC", "onNotifyChange", null);
        B3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        Objects.toString(bundle);
        r44.f0.f341985a.r(this, this);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(C3(), "status_notification_bar");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(C3(), 24, 28809);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        r44.f0.f341985a.K(this, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        B3();
    }
}
