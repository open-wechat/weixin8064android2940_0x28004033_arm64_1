package com.tencent.mm.ui.chatting.component.biz;

import android.app.Activity;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetConvEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.LauncherUI;
import dl.qf;
import java.util.ArrayList;
import nt0.b2;
import nt0.kc;
import nt0.w1;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f187118d;

    public m(a aVar) {
        this.f187118d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f187118d;
        vj.o oVar = aVar.f187068h;
        if (oVar == null) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "bizInfo is null", null);
            return;
        }
        if (!oVar.V0()) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "bizInfo is not serviceType: %d", Integer.valueOf(aVar.f187068h.field_type));
            return;
        }
        if (aVar.f186947d.s() == null || aVar.f186947d.s().h1() == null) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "talker or username is null", null);
            return;
        }
        String strH1 = aVar.f186947d.s().h1();
        if (!strH1.equals(aVar.f187068h.field_username)) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "biz username is not equal chatting talker: %s", strH1);
            return;
        }
        if (b2.d(strH1)) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "in whitelist, talker: %s", strH1);
            return;
        }
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI == null) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "launcherUI is null", null);
            return;
        }
        m2.j("MicroMsg.ChattingUI.BizComponent", "showBottomSheet", null);
        r4.H("biz_mute_guide_config_" + w1.s()).putLong("biz_mute_guide_show_time", kc.a());
        i0 i0Var = new i0(launcherUI);
        LayoutInflater.from(i0Var.f187104f.getContext()).inflate(R.layout.f44335nl, (ViewGroup) i0Var.f187104f.findViewById(R.id.av6), true);
        ImageView imageView = (ImageView) i0Var.f187104f.findViewById(R.id.aj_);
        ImageView imageView2 = (ImageView) i0Var.f187104f.findViewById(R.id.f40106aj5);
        ImageView imageView3 = (ImageView) i0Var.f187104f.findViewById(R.id.aj9);
        TextView textView = (TextView) i0Var.f187104f.findViewById(R.id.o_u);
        FrameLayout frameLayout = (FrameLayout) i0Var.f187104f.findViewById(R.id.aj6);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new o(aVar));
        imageView.setClickable(false);
        imageView.setLongClickable(false);
        imageView2.setClickable(false);
        imageView2.setLongClickable(false);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(imageView, strH1);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(imageView2, strH1);
        gw4.b.b(imageView3).i(1000L).f(450L).d(0.625f).e(0.625f).j(new p(aVar, textView)).k();
        GetConvEvent getConvEvent = new GetConvEvent();
        qf qfVar = getConvEvent.f51735g;
        qfVar.f213914c = 1;
        qfVar.f213912a = new r(aVar, strH1, i0Var);
        getConvEvent.e();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strH1);
        i0Var.f187104f.findViewById(R.id.aj8).setOnClickListener(new w(aVar, launcherUI, arrayList, i0Var));
        i0Var.f187105g = i0Var.a();
        i0Var.f187106h = launcherUI instanceof Activity ? launcherUI.getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0;
        if (i0Var.f187102d != null) {
            ((ViewGroup) i0Var.f187104f.getParent()).setVisibility(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i0Var.f187104f.getLayoutParams();
            boolean z16 = i0Var.f187105g;
            View view = i0Var.f187107i;
            if (z16 && view != null) {
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                layoutParams.width = rect.right;
            }
            i0Var.f187104f.setLayoutParams(layoutParams);
            i0Var.f187102d.getWindow().addFlags(Integer.MIN_VALUE);
            i0Var.f187102d.getWindow().clearFlags(8);
            i0Var.f187102d.getWindow().clearFlags(131072);
            i0Var.f187102d.getWindow().clearFlags(128);
            i0Var.f187102d.getWindow().getDecorView().setSystemUiVisibility(0);
            if (view != null) {
                boolean z17 = i0Var.f187108m == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                i0Var.f187108m = viewTreeObserver;
                if (z17) {
                    viewTreeObserver.addOnGlobalLayoutListener(i0Var);
                }
            }
            if (!launcherUI.isFinishing()) {
                i0Var.f187102d.show();
            }
            BottomSheetBehavior bottomSheetBehavior = i0Var.f187109n;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = false;
            }
        }
    }
}
