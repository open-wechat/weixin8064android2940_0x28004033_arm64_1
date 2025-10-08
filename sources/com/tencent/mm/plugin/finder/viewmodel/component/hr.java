package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class hr extends UIComponent {

    /* renamed from: d */
    public final int f126583d;

    /* renamed from: e */
    public int f126584e;

    /* renamed from: f */
    public int f126585f;

    /* renamed from: g */
    public g32.w3 f126586g;

    /* renamed from: h */
    public g32.d4 f126587h;

    /* renamed from: i */
    public String f126588i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126583d = 1;
        this.f126584e = 1;
    }

    public static final void B3(hr hrVar, int i16) {
        switch (i16) {
            case -8003:
                tw4.e1.i(hrVar.getActivity(), R.string.f45, 0);
                break;
            case -8002:
                tw4.e1.i(hrVar.getActivity(), R.string.cwu, 0);
                break;
            case -8001:
                tw4.e1.i(hrVar.getActivity(), R.string.cv_, 0);
                break;
            default:
                hrVar.getClass();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:680:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x0873  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void C3(com.tencent.mm.plugin.finder.viewmodel.component.hr r26, boolean r27, com.tencent.mm.protocal.protobuf.FinderObject r28, long r29) {
        /*
            Method dump skipped, instructions count: 2175
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.hr.C3(com.tencent.mm.plugin.finder.viewmodel.component.hr, boolean, com.tencent.mm.protocal.protobuf.FinderObject, long):void");
    }

    public final void D3(gl.dd ddVar) {
        int i16 = this.f126583d == 1 ? 7 : 5;
        if (FinderNotifyContract.f116081a.b(ddVar, getContext())) {
            return;
        }
        long j16 = ddVar.field_objectId;
        String str = ddVar.field_objectNonceId;
        int i17 = this.f126583d;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        g32.w3 w3Var = new g32.w3(j16, str, i16, i17, "", true, null, null, 0L, null, false, false, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
        this.f126586g = w3Var;
        w3Var.j().s(new gr(this, ddVar, i16));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String strE;
        String str = "";
        if (this.f126583d == 1 && (strE = np2.c.e(getContext())) != null) {
            str = strE;
        }
        this.f126588i = str;
    }
}
