package vk2;

import android.content.Context;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import tw4.g4;
import tw4.h4;
import tw4.o4;
import wq4.cu2;
import wq4.yj3;

/* loaded from: classes3.dex */
public final class c1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f383726e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f383727f;

    public c1(l1 l1Var, boolean z16, qd2.m0 m0Var) {
        this.f383725d = l1Var;
        this.f383726e = z16;
        this.f383727f = m0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        String string;
        cu2 cu2Var;
        yj3 yj3Var;
        l1 l1Var = this.f383725d;
        g4Var.g(1, l1Var.f383824h.getString(R.string.nmv), R.raw.bottomsheet_icon_transmit);
        Context context = l1Var.f383824h;
        List list = g4Var.f367632d;
        Context context2 = g4Var.f367634f;
        if (this.f383726e) {
            String string2 = context.getString(R.string.nmy);
            int color = context.getColor(R.color.BW_0_Alpha_0_9);
            String string3 = context.getString(R.string.nmw);
            h4 h4Var = new h4(context2, 2, 0);
            h4Var.f367656i = string2;
            h4Var.f367657m = color;
            h4Var.f367660p = string3;
            h4Var.f367661q = R.color.BW_0_Alpha_0_5;
            h4Var.f367662r = false;
            ((ArrayList) list).add(h4Var);
            return;
        }
        String string4 = context.getString(R.string.nmy);
        int color2 = context.getColor(R.color.BW_0_Alpha_0_5);
        qd2.m0 m0Var = this.f383727f;
        if (m0Var == null || (cu2Var = m0Var.f335606v) == null || (yj3Var = (yj3) cu2Var.getCustom(70)) == null || (string = yj3Var.getString(2)) == null) {
            string = context.getString(R.string.nmx);
        }
        h4 h4Var2 = new h4(context2, 2, 0);
        h4Var2.f367656i = string4;
        h4Var2.f367657m = color2;
        h4Var2.f367660p = string;
        h4Var2.f367661q = R.color.BW_0_Alpha_0_3;
        h4Var2.f367662r = true;
        ((ArrayList) list).add(h4Var2);
    }
}
