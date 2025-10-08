package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class p1 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f112773m;

    /* renamed from: n, reason: collision with root package name */
    public final int f112774n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f112773m = "Finder.FinderGameLivePostStickerWidget";
        this.f112774n = 2345;
    }

    public static final void N3(p1 p1Var, ny2 ny2Var) {
        Resources resources;
        p1Var.getClass();
        zw2 zw2Var = (zw2) ny2Var.getCustom(1);
        CharSequence text = null;
        String string = zw2Var != null ? zw2Var.getString(17) : null;
        if (string == null || string.length() == 0) {
            View viewF3 = p1Var.F3(R.id.goz);
            if (viewF3 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostStickerWidget", "refresh", "(Lcom/tencent/mm/protocal/protobuf/GameUserInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostStickerWidget", "refresh", "(Lcom/tencent/mm/protocal/protobuf/GameUserInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewF32 = p1Var.F3(R.id.goz);
        if (viewF32 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewF32, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostStickerWidget", "refresh", "(Lcom/tencent/mm/protocal/protobuf/GameUserInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF32.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewF32, "com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostStickerWidget", "refresh", "(Lcom/tencent/mm/protocal/protobuf/GameUserInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewF33 = p1Var.F3(R.id.goz);
        TextView textView = viewF33 != null ? (TextView) viewF33.findViewById(R.id.gpa) : null;
        if (textView != null) {
            MMActivity mMActivityA3 = p1Var.A3();
            if (mMActivityA3 != null && (resources = mMActivityA3.getResources()) != null) {
                zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
                text = resources.getText(zw2Var2 != null && zw2Var2.getBoolean(16) ? R.string.cyn : R.string.cyl);
            }
            textView.setText(text);
        }
        View viewF34 = p1Var.F3(R.id.goz);
        if (viewF34 != null) {
            viewF34.setOnClickListener(new o1(ny2Var, string, p1Var));
        }
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) {
        MMActivity mMActivityA3;
        zw2 zw2Var;
        if (((zd2.v0) business(zd2.v0.class)).P4() && i16 == this.f112774n && (mMActivityA3 = A3()) != null) {
            ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) getStore().business(zd2.z0.class)).f444365i).getValue();
            String string = (ny2Var == null || (zw2Var = (zw2) ny2Var.getCustom(1)) == null) ? null : zw2Var.getString(0);
            if (string != null) {
                i62.v vVar = new i62.v(string, 0, false, null, false, null, 60, null);
                vVar.q(mMActivityA3, mMActivityA3.getResources().getString(R.string.f9y), 800L);
                vVar.j().m(mMActivityA3).K(new j1(this, string));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new l1(this, null), 3, null);
        ld2.u.p(this, null, null, new n1(this, null), 3, null);
    }
}
