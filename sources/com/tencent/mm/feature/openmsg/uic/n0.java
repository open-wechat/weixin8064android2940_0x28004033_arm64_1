package com.tencent.mm.feature.openmsg.uic;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.nb;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class n0 extends ob3.a {

    /* renamed from: h */
    public static final oh5.g f63412h = oh5.h.a(b0.f63378d);

    /* renamed from: i */
    public static final String f63413i = "ohter_entrance";

    /* renamed from: d */
    public final oh5.g f63414d;

    /* renamed from: e */
    public i8 f63415e;

    /* renamed from: f */
    public String f63416f;

    /* renamed from: g */
    public r60.j f63417g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f63414d = oh5.h.a(new m0(this));
        this.f63416f = "";
    }

    public static final boolean I3(n0 n0Var, i8 i8Var, NetworkDeviceInfo networkDeviceInfo) {
        LinkedList linkedList;
        n0Var.getClass();
        if (i8Var == null) {
            return false;
        }
        String str = networkDeviceInfo.f62747h;
        boolean z16 = networkDeviceInfo.f62751o;
        if (!z16 && str == null) {
            return false;
        }
        if (z16 && ((linkedList = networkDeviceInfo.f62753q) == null || linkedList.isEmpty())) {
            return false;
        }
        return nb.f189799a.b(i8Var.getType(), i8Var, i8Var.j(), networkDeviceInfo);
    }

    public static final void J3(n0 n0Var, ViewGroup viewGroup, int i16) {
        n0Var.getClass();
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginEnd(i16);
        viewGroup.setLayoutParams(marginLayoutParams);
    }

    public final hl.a K3() {
        return (hl.a) ((oh5.n) this.f63414d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new l0(this));
        }
    }
}
