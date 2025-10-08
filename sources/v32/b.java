package v32;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import f12.a2;
import pp2.e7;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class b extends u42.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // u42.c
    public void D3() {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        s0 s0Var = this.f369882d.f369890i;
        BaseFinderFeed baseFinderFeed = s0Var != null ? (BaseFinderFeed) s0Var.f20435i : null;
        if (s0Var != null) {
            e7 e7Var = (e7) n0.c(e7.class);
            int iHashCode = s0Var.hashCode();
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
                string = "";
            }
            String str = string;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Window window = ((Activity) context).getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            long j16 = 0;
            long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
            if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null) {
                j16 = liveInfo.getLong(0);
            }
            ((a2) e7Var).aa(iHashCode, "FinderFeedFullLive", str, context, window, itemId, j16);
        }
    }

    @Override // u42.c
    public void I3() {
        String string;
        s0 s0Var = this.f369882d.f369890i;
        if (s0Var != null) {
            e7 e7Var = (e7) n0.c(e7.class);
            int iHashCode = s0Var.hashCode();
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
                string = "";
            }
            ((a2) e7Var).da(iHashCode, "FinderFeedFullLive", string);
        }
    }
}
