package rc2;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.gk;
import wq4.jx1;
import wq4.w12;

/* loaded from: classes.dex */
public final class o1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f344267d;

    public o1(y1 y1Var) {
        this.f344267d = y1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        byte[] bArrG;
        jx1 jx1Var = (jx1) obj;
        y1 y1Var = this.f344267d;
        String str = y1Var.f344336f;
        StringBuilder sb6 = new StringBuilder("receive info = ");
        sb6.append(jx1Var != null ? ah0.b0.g(jx1Var) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        ImageView imageView = (ImageView) ((oh5.n) y1Var.f344337g).getValue();
        ViewGroup viewGroup = y1Var.f344334d;
        imageView.setImageDrawable(gk.e(viewGroup.getContext(), R.raw.link_filled, 0));
        Integer numValueOf = jx1Var != null ? Integer.valueOf(jx1Var.getInteger(1)) : null;
        w62.c cVar = w62.c.f389175a;
        if (numValueOf != null && numValueOf.intValue() == 4) {
            kotlin.jvm.internal.o.d(jx1Var);
            w12 w12Var = new w12();
            com.tencent.mm.protobuf.g byteString = jx1Var.getByteString(2);
            bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    w12Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            w62.c.c(cVar, y1Var.l(), 1, 4, ah0.v.t(w12Var.getLong(0)), 0, null, 0, 2, null, 0, j61.w0.CTRL_INDEX, null);
            viewGroup.setOnClickListener(new s1(y1Var, w12Var, jx1Var));
        } else {
            if (((numValueOf != null && numValueOf.intValue() == 999) || (numValueOf != null && numValueOf.intValue() == 15)) || (numValueOf != null && numValueOf.intValue() == 18)) {
                kotlin.jvm.internal.o.d(jx1Var);
                FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                com.tencent.mm.protobuf.g byteString2 = jx1Var.getByteString(2);
                bArrG = byteString2 != null ? byteString2.g() : null;
                if (bArrG != null) {
                    try {
                        finderJumpInfo.parseFrom(bArrG);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                    }
                }
                qd2.b0 b0Var = new qd2.b0(finderJumpInfo, jx1Var.getInteger(1));
                b0Var.f335635s = jx1Var.getByteString(5);
                b0Var.f335636t = jx1Var.getByteString(6);
                String string = jx1Var.getString(4);
                if (string == null) {
                    string = "";
                }
                b0Var.f335625f = string;
                Integer numG = b0Var.g();
                if (numG != null) {
                    int iIntValue = numG.intValue();
                    tb2.e eVarL = y1Var.l();
                    String jump_id = b0Var.f335569v.getJump_id();
                    w62.c.c(cVar, eVarL, 1, iIntValue, jump_id == null ? "" : jump_id, 0, null, 0, 2, null, 0, j61.w0.CTRL_INDEX, null);
                }
                viewGroup.setOnClickListener(new w1(b0Var, y1Var, jx1Var));
            } else {
                viewGroup.setVisibility(8);
                viewGroup.setOnClickListener(null);
            }
        }
        e72.d0 d0Var = (e72.d0) y1Var.f344335e.T0(e72.d0.class);
        if (d0Var != null) {
            d0Var.P3("promoteEntranceInfo", false);
        }
    }
}
