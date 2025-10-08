package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes.dex */
public final class s8 extends UIComponent implements pp2.t7 {

    /* renamed from: d, reason: collision with root package name */
    public RelativeLayout f110950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3() {
        String string;
        TextView textView = (TextView) getActivity().findViewById(R.id.f42037qg0);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC;
        boolean z16 = (r2VarD.t(y2Var, 0L) & 16) != 0;
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        if ((z16 || (((rg0.j1.u().d().t(y2Var, 0L) & 32) > 0L ? 1 : ((rg0.j1.u().d().t(y2Var, 0L) & 32) == 0L ? 0 : -1)) != 0)) ? false : true) {
            string = getActivity().getString(R.string.njf);
            kotlin.jvm.internal.o.d(string);
        } else if (z16) {
            string = getActivity().getString(R.string.njb);
            kotlin.jvm.internal.o.d(string);
        } else {
            string = getActivity().getString(R.string.njd);
            kotlin.jvm.internal.o.d(string);
        }
        textView.setText(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r27) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.s8.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        B3();
    }
}
