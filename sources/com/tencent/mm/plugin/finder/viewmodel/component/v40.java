package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderNewStyleTimelineUI;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class v40 extends UIComponent implements pp2.z9 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v40(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final boolean B3(View anchor, long j16, int i16) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        Context context = anchor.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        f4 f4Var = (f4) zVar.a((AppCompatActivity) context).e(f4.class);
        if (f4Var != null && f4Var.f126304x) {
            return false;
        }
        if (getActivity() instanceof FinderNewStyleTimelineUI) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderShareTipsBubbleUIC", "checkShowShareTips: do not show tips", null);
            return false;
        }
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        boolean z16 = ((Number) ((r32.a) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.O7).getValue()).p()).intValue() == 1;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_SET_SHARE_BUBBLE_TIPS_INT_SYNC;
        int iR = r2VarD.r(y2Var, 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderShareTipsBubbleUIC", "checkShowShareTips open: " + z16 + ", count: " + iR, null);
        if (!z16) {
            return false;
        }
        if (iR < 3) {
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_SHARE_BUBBLE_TIPS_LAST_TIME_LONG_SYNC;
            long jT = r2VarD2.t(y2Var2, 0L);
            long jA = md2.j4.f304079a.A();
            com.tencent.mm.sdk.platformtools.m2.j("FinderShareTipsBubbleUIC", "checkShowShareTips lastTime: " + jT + ", startTime: " + jA, null);
            if (jA >= jT) {
                com.tencent.mm.plugin.finder.view.kk kkVar = new com.tencent.mm.plugin.finder.view.kk(getContext(), null, 2, null);
                kkVar.f124513l = -1L;
                kkVar.f124512k = is4.a.b(getContext(), 68);
                String string = kkVar.f124504c.getString(R.string.f4j);
                TextView textView = kkVar.f124507f;
                textView.setText(string);
                textView.setTextSize(0, getContext().getResources().getDimension(R.dimen.f36662gz));
                kkVar.b(anchor);
                kkVar.a();
                kkVar.setOnDismissListener(new u40(this));
                rg0.j1.u().d().x(y2Var2, Long.valueOf(System.currentTimeMillis()));
                rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                Activity context2 = getContext();
                String strT = ah0.v.t(j16);
                f3Var.getClass();
                kotlin.jvm.internal.o.g(context2, "context");
                lf0.g gVar = new lf0.g();
                gVar.h("feedid", strT);
                gVar.o("trigger_reason", i16);
                String string2 = gVar.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                String strR = wk5.i0.r(string2, ",", ";", false);
                jz jzVar = context2 instanceof MMFragmentActivity ? (jz) zVar.a((AppCompatActivity) context2).a(jz.class) : null;
                fk2.f3.Ma(f3Var, 0, "forward_edu", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
                return true;
            }
        }
        return false;
    }

    public final boolean C3() {
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        return (((Number) ((r32.a) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.O7).getValue()).p()).intValue() == 1) && rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_SET_SHARE_BUBBLE_TIPS_INT_SYNC, 0) < 3 && md2.j4.f304079a.A() >= rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_SHARE_BUBBLE_TIPS_LAST_TIME_LONG_SYNC, 0L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v40(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
