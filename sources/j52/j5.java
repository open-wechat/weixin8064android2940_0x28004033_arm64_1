package j52;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.na;
import dz0.pa;
import org.json.JSONException;
import wq4.x05;

/* loaded from: classes.dex */
public final class j5 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ m5 f277061d;

    public j5(m5 m5Var) {
        this.f277061d = m5Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderJumpInfo finderJumpInfo = null;
        if (i16 - ((c75.n0) adapter).X() < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSelfLotteryHistoryResultUIC", "onItemClick: click header position = " + i16, null);
        } else {
            sf2.x2 x2Var = (sf2.x2) holder.f20435i;
            int integer = x2Var.f355651d.getInteger(0);
            Context context = holder.f20431e;
            x05 x05Var = x2Var.f355651d;
            if (integer != 2) {
                com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
                m5 m5Var = this.f277061d;
                String strB3 = m5.B3(m5Var);
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                z3Var.b(strB3, fx1.b.c(), "lottery_page_list", "");
                Intent intent = new Intent();
                bv4.m mVarC = bv4.n0.c(pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                pa.t5((pa) mVarC, context, intent, 0L, null, 0, 0, false, 124, null);
                long j16 = x05Var.getLong(8);
                long j17 = x05Var.getLong(5);
                String string = x05Var.getString(4);
                intent.putExtra("FROM_SCENE", 3);
                intent.putExtra("KEY_LOTTERY_HISTORY_LIVE_ID", j16);
                intent.putExtra("KEY_LOTTERY_HISTORY_SOURCE", 2);
                intent.putExtra("KEY_FROM_COMMENT_SCENE", m5.B3(m5Var));
                intent.putExtra("KEY_LOTTERY_HISTORY_OBJECT_ID", j17);
                intent.putExtra("KEY_LOTTERY_ID", string);
                ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).dd((Activity) context, intent);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLotteryHistoryContract.Presenter", "onItemClick: click gift", null);
            FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
            com.tencent.mm.protobuf.g byteString = x05Var.getByteString(7);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    finderJumpInfo2.parseFrom(bArrG);
                    finderJumpInfo = finderJumpInfo2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (finderJumpInfo != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                y42.t2 t2Var = y42.t2.f429717a;
                y42.l0 l0Var = new y42.l0(finderJumpInfo);
                l0Var.f429624n = 0;
                y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
            }
        }
    }
}
