package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveDescEditView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class i5 extends d72.b implements d72.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static final void N3(i5 i5Var) {
        String str = (String) ((kotlinx.coroutines.flow.g3) ((zd2.z0) i5Var.business(zd2.z0.class)).f444370q).getValue();
        if (str == null) {
            str = "";
        }
        String str2 = (String) ((kotlinx.coroutines.flow.g3) ((zd2.z0) i5Var.business(zd2.z0.class)).f444371r).getValue();
        if (str2 == null) {
            str2 = "";
        }
        if (str.length() == 0) {
            if (str2.length() == 0) {
                TextView textViewO3 = i5Var.O3();
                if (textViewO3 == null) {
                    return;
                }
                textViewO3.setText("");
                return;
            }
        }
        TextView textViewO32 = i5Var.O3();
        if (textViewO32 == null) {
            return;
        }
        textViewO32.setText(str + ' ' + str2);
    }

    public final TextView O3() {
        return (TextView) F3(R.id.icr);
    }

    public final void P3(int i16) {
        TextView textViewO3 = O3();
        if (textViewO3 != null) {
            textViewO3.clearFocus();
        }
        TextView textView = (TextView) F3(R.id.f42028te3);
        if (textView != null) {
            textView.clearFocus();
        }
        View viewF3 = F3(R.id.f41294fg3);
        if (viewF3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostEditDescUIC", "showEdit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostEditDescUIC", "showEdit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderLiveDescEditView finderLiveDescEditView = (FinderLiveDescEditView) F3(R.id.fg6);
        if (finderLiveDescEditView != null) {
            boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ENABLE_DESC_EXTEND_BOOLEAN_SYNC, false);
            String str = (String) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444370q).getValue();
            String str2 = (String) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444371r).getValue();
            g5 g5Var = new g5(this, i16);
            h5 h5Var = new h5(this);
            int i17 = FinderLiveDescEditView.f111125o;
            finderLiveDescEditView.c(zO, str, str2, false, g5Var, h5Var, false);
        }
    }

    @Override // d72.e
    public boolean onBackPress() {
        boolean z16;
        FinderLiveDescEditView finderLiveDescEditView = (FinderLiveDescEditView) F3(R.id.fg6);
        if (finderLiveDescEditView == null) {
            return false;
        }
        if (finderLiveDescEditView.getVisibility() == 0) {
            finderLiveDescEditView.a();
            di5.a aVar = finderLiveDescEditView.f111129g;
            if (aVar != null) {
                aVar.invoke();
            }
            z16 = true;
        } else {
            z16 = false;
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        TextView textViewO3 = O3();
        if (textViewO3 != null) {
            textViewO3.setHint(md2.j4.f304079a.n());
        }
        TextView textView = (TextView) F3(R.id.f42028te3);
        if (textView != null) {
            textView.setHint(md2.j4.f304079a.n());
        }
        FinderLiveDescEditView finderLiveDescEditView = (FinderLiveDescEditView) F3(R.id.fg6);
        if (finderLiveDescEditView != null) {
            finderLiveDescEditView.setFromScene(1);
        }
        FinderLiveDescEditView finderLiveDescEditView2 = (FinderLiveDescEditView) F3(R.id.fg6);
        if (finderLiveDescEditView2 != null) {
            finderLiveDescEditView2.setBackgroundColor(B3().getResources().getColor(R.color.a9e));
        }
        TextView textViewO32 = O3();
        if (textViewO32 != null) {
            textViewO32.setShowSoftInputOnFocus(false);
        }
        TextView textViewO33 = O3();
        if (textViewO33 != null) {
            textViewO33.setOnClickListener(new x4(this));
        }
        TextView textView2 = (TextView) F3(R.id.f42028te3);
        if (textView2 != null) {
            textView2.setShowSoftInputOnFocus(false);
        }
        View viewF3 = F3(R.id.f42027te2);
        if (viewF3 != null) {
            viewF3.setOnClickListener(new y4(this));
        }
        ld2.u.p(this, null, null, new a5(this, null), 3, null);
        ld2.u.p(this, null, null, new c5(this, null), 3, null);
        ld2.u.p(this, null, null, new e5(this, null), 3, null);
    }
}
