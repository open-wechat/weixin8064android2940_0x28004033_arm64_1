package cl3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgResendUI;
import com.tencent.mm.storage.i8;

/* loaded from: classes.dex */
public final class c3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgResendUI f24780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f24781e;

    public c3(RepairerMsgResendUI repairerMsgResendUI, i8 i8Var) {
        this.f24780d = repairerMsgResendUI;
        this.f24781e = i8Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        this.f24780d.getContext();
        a3[] a3VarArr = a3.f24749d;
        boolean z16 = false;
        g4Var.l(0, "\u968f\u673aSvrId", R.raw.icons_filled_refresh, false);
        a3[] a3VarArr2 = a3.f24749d;
        g4Var.l(1, "\u5237\u65b0\u6d88\u606f\u65f6\u95f4", R.raw.icons_filled_refresh, false);
        a3[] a3VarArr3 = a3.f24749d;
        g4Var.l(2, "\u63a8\u9001", R.raw.icons_filled_share, false);
        a3[] a3VarArr4 = a3.f24749d;
        i8 i8Var = this.f24781e;
        if (i8Var != null && i8Var.getType() == 43) {
            z16 = true;
        }
        g4Var.l(3, "\u89c6\u9891\u8fc7\u671f", R.raw.icons_filled_delete, !z16);
    }
}
