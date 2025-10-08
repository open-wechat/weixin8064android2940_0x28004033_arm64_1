package ea2;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.widget.TextView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.tavkit.component.TAVPlayer;
import dz0.d2;
import dz0.pa;
import java.util.List;
import md2.j4;
import ud2.c1;
import ud2.g2;
import wq4.j35;
import wq4.th1;

/* loaded from: classes.dex */
public final class s extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.ds6;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ga2.n item = (ga2.n) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.kb_);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.rtq);
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.s0x);
        kotlin.jvm.internal.o.d(textView3);
        j42.n.b(textView3, false);
        ((TextView) holder.itemView.findViewById(R.id.hc6)).setText(String.valueOf(i16 + 1));
        j35 j35Var = item.f236973d;
        th1 th1Var = (th1) j35Var.getCustom(1);
        if (th1Var != null) {
            FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
            if (finderContact != null) {
                pa paVar = (pa) n0.c(pa.class);
                Context context = textView.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                TextPaint paint = textView.getPaint();
                kotlin.jvm.internal.o.f(paint, "getPaint(...)");
                j4 j4Var = j4.f304079a;
                String username = finderContact.getUsername();
                if (username == null) {
                    username = "";
                }
                String nickname = finderContact.getNickname();
                textView.setText(new SpannableString(((d2) paVar).Ia(context, paint, j4Var.p(username, nickname != null ? nickname : "", false), 20)));
            }
            c1 c1Var = c1.f372194a;
            Context context2 = textView2.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            textView2.setText((CharSequence) c1.c(c1Var, textView2, context2, " ", th1Var.getList(11), new int[]{2, 4, 18, 12}, g2.f372234i, null, 0, null, null, TAVPlayer.VIDEO_PLAYER_HEIGHT, null).f319907d);
        }
        textView3.setText(String.valueOf(j35Var.getInteger(2)));
    }
}
