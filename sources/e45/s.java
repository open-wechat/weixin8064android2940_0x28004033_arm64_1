package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.ui.widget.dialog.r3;
import dv0.o1;
import dv0.t1;
import dv0.u1;
import dv0.v1;

/* loaded from: classes7.dex */
public final class s extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new iy4.a();
    }

    @Override // i10.i
    public String K3() {
        String xml;
        tn4.b bVarK = ((iy4.a) O3()).k();
        return (bVarK == null || (xml = bVarK.toXml()) == null) ? "" : xml;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        tn4.a aVarK;
        kotlin.jvm.internal.o.g(action, "action");
        i8 i8VarQ3 = Q3();
        int i16 = action.f428831b;
        if (i8VarQ3 != null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((d1) d05.z.f207384a.a(activity).a(d1.class)).I3(Q3(), dc.d(i16));
            return true;
        }
        tn4.b bVarK = ((iy4.a) O3()).k();
        if (bVarK == null || (aVarK = bVarK.k()) == null) {
            return false;
        }
        AppCompatActivity activity2 = getActivity();
        String strW = aVarK.w();
        String strO = aVarK.o();
        Double dValueOf = Double.valueOf(aVarK.z());
        Double dValueOf2 = Double.valueOf(aVarK.y());
        Double dValueOf3 = Double.valueOf(aVarK.x());
        r3 r3Var = dc.f188468a;
        dc.p(activity2, strW, strO, dValueOf.doubleValue(), dValueOf2.doubleValue(), dValueOf3.doubleValue(), dc.d(i16));
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        if (v1.a(toUser)) {
            t1 t1VarB = u1.b(toUser, null, 2, null);
            t1VarB.h(toUser);
            t1VarB.e(P3());
            t1VarB.i(48);
            t1VarB.c(new r(toUser));
            return;
        }
        t1 t1VarB2 = u1.b(toUser, null, 2, null);
        t1VarB2.h(toUser);
        t1VarB2.e(P3());
        t1VarB2.i(48);
        t1VarB2.f216435f = 0;
        t1VarB2.f216438i = 4;
        o1 o1VarA = t1VarB2.a();
        o1VarA.a();
        MsgRetransmitUI.F6(o1VarA);
    }
}
