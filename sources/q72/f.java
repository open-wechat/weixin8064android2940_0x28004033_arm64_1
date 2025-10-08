package q72;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bv4.m;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.LiveNeat7extView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.d0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.z;
import dz0.pa;
import java.util.List;
import kotlin.jvm.internal.o;
import ld2.t;
import md2.k4;
import o62.u;
import oh5.n;
import wq4.th1;
import x90.x;
import yd2.m0;

/* loaded from: classes3.dex */
public final class f extends r {
    @Override // c75.r
    public int e() {
        return R.layout.aov;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Exception {
        FinderContact finderContact;
        m0 item = (m0) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        u uVar = u.f316865a;
        if (uVar.j(holder, item, i16, i17, z16, list)) {
            return;
        }
        boolean zC = k4.f304092a.C(item);
        Context context = holder.f20431e;
        if (zC) {
            holder.n(R.id.awh).setBackground(context.getResources().getDrawable(R.drawable.a08));
        } else {
            holder.n(R.id.awh).setBackground(context.getResources().getDrawable(R.drawable.a1k));
        }
        LiveNeat7extView liveNeat7extView = (LiveNeat7extView) holder.n(R.id.awi);
        o.d(liveNeat7extView);
        uVar.q(liveNeat7extView);
        o.f(context, "getContext(...)");
        t tVar = t.f297797a;
        String strA = item.a();
        String strC = item.c();
        String strB = item.b();
        String str = z.f182616a;
        String strE = tVar.e(strA, strC, strB, false);
        m mVarC = n0.c(pa.class);
        o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        TextPaint paint = liveNeat7extView.getPaint();
        o.f(paint, "getPaint(...)");
        String string = pa.Ub(paVar, context, paint, strE, 0, 8, null).toString();
        String strA2 = item.a();
        String strF = item.f();
        th1 th1Var = (th1) item.f434884e.getCustom(0);
        String nickname = (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        String strE2 = tVar.e(strA2, strF, nickname, false);
        m mVarC2 = n0.c(pa.class);
        o.f(mVarC2, "getService(...)");
        pa paVar2 = (pa) mVarC2;
        TextPaint paint2 = liveNeat7extView.getPaint();
        o.f(paint2, "getPaint(...)");
        String string2 = context.getString(R.string.gc8, context.getString(R.string.efj, string, pa.Ub(paVar2, context, paint2, strE2, 0, 8, null).toString()));
        o.f(string2, "getString(...)");
        String str2 = item.f434938i;
        if (str2 == null) {
            o.o("msgContent");
            throw null;
        }
        String strC2 = uVar.c(string2, str2);
        ((w90.e) ((x) n0.c(x.class))).getClass();
        d0 d0Var = new d0(a0.j(context, strC2, 0.0f));
        d0Var.b((ForegroundColorSpan) ((n) u.f316867c).getValue(), 1, string2.length() + 1, 33);
        liveNeat7extView.b(d0Var);
        uVar.i(liveNeat7extView, item.c(), 0, 1, uVar.e(), d0Var);
        uVar.r(holder, item, null);
        View viewN = holder.n(R.id.awh);
        o.f(viewN, "getView(...)");
        uVar.o("ReplyCommentConvert", holder, false, item, viewN);
        uVar.p("ReplyCommentConvert", holder, item);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
