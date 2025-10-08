package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import hl.g1;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class a0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f196113d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f196114e;

    /* renamed from: f, reason: collision with root package name */
    public int f196115f;

    /* renamed from: g, reason: collision with root package name */
    public g1 f196116g;

    /* renamed from: h, reason: collision with root package name */
    public final String f196117h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f196118i;

    /* renamed from: m, reason: collision with root package name */
    public String f196119m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f196117h = getContext().getString(R.string.iex);
        new LinkedList();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I3(x25.l0 r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.mvvm.uic.conversation.recent.a0.I3(x25.l0, boolean):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        ft4.f fVarD3;
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || intent == null) {
            return;
        }
        switch (i16) {
            case 74517:
                ft4.f fVarD32 = D3();
                if (fVarD32 != null && (stringExtra = intent.getStringExtra("Select_Conv_User")) != null) {
                    fVarD32.v(new x25.a0(ph5.b0.c(stringExtra), -1));
                    break;
                }
                break;
            case 74518:
                String stringExtra2 = intent.getStringExtra("Select_Conv_User");
                List listB0 = stringExtra2 != null ? wk5.n0.b0(stringExtra2, new String[]{","}, false, 0, 6, null) : null;
                boolean z16 = false;
                if (listB0 != null && (!listB0.isEmpty())) {
                    z16 = true;
                }
                List list = z16 ? listB0 : null;
                if (list != null && (fVarD3 = D3()) != null) {
                    fVarD3.v(new x25.k0(list, -1));
                    break;
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        G3(new s(this));
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_IS_ONLY_MULTI_SELECT_MODE", false);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new t(this, booleanExtra));
    }
}
