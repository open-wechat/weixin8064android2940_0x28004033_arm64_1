package t42;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.sj;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ny3;
import wq4.w26;

/* loaded from: classes2.dex */
public class l4 extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final String f361065v = "Finder.FeedJumperLivingStatusObserver";

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? hj2.a.f262118h : super.i(info);
    }

    @Override // b52.h
    public String j() {
        return this.f361065v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        LinkedList<w26> style;
        Object next;
        ny3 ny3Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        if (finderJumpInfo == null || (style = finderJumpInfo.getStyle()) == null) {
            return;
        }
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((w26) next).getInteger(2) == 16) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (ny3Var = (ny3) w26Var.getCustom(23)) == null) {
            return;
        }
        if (!n(holder, finderJumpInfo)) {
            C(8);
            com.tencent.mm.sdk.platformtools.m2.j(this.f361065v, "[onBindView] priority not ok", null);
            return;
        }
        if (infoEx.f429616f == null) {
            return;
        }
        View viewFindViewById = jumpView.findViewById(R.id.i_q);
        TextView textView = (TextView) jumpView.findViewById(R.id.ihp);
        TextView textView2 = (TextView) jumpView.findViewById(R.id.ihn);
        Context context = holder.f20431e;
        textView.setMaxWidth((int) (context.getResources().getDisplayMetrics().widthPixels * 0.5d));
        textView2.setMaxWidth((int) (context.getResources().getDisplayMetrics().widthPixels * 0.5d));
        textView2.setTextSize(0, context.getResources().getDimension(R.dimen.f36443b3));
        String string = ny3Var.getString(0);
        if (string == null || string.length() == 0) {
            textView2.setVisibility(8);
        } else {
            String string2 = ny3Var.getString(0);
            if (string2 == null) {
                string2 = "";
            }
            textView2.setText(j42.k.d(string2));
            textView2.setVisibility(0);
        }
        String string3 = ny3Var.getString(1);
        if (string3 == null || string3.length() == 0) {
            textView.setText(context.getString(R.string.cvy));
        } else {
            String string4 = ny3Var.getString(1);
            textView.setText(j42.k.d(string4 != null ? string4 : ""));
        }
        if (textView2.getVisibility() == 0) {
            if (kotlin.jvm.internal.o.b(source, "timeline")) {
                textView.setTextSize(0, context.getResources().getDimension(R.dimen.f36600f9) * is4.a.q(context));
            } else {
                textView.setTextSize(0, context.getResources().getDimension(R.dimen.f36600f9));
            }
            textView.setTextColor(context.getResources().getColor(R.color.f36081u4));
            sj.c(textView);
        } else {
            if (kotlin.jvm.internal.o.b(source, "timeline")) {
                textView.setTextSize(0, context.getResources().getDimension(R.dimen.f36443b3) * is4.a.q(context));
            } else {
                textView.setTextSize(0, context.getResources().getDimension(R.dimen.f36443b3));
            }
            textView.setTextColor(context.getResources().getColor(R.color.f36083u6));
            sj.a(textView);
        }
        if (kotlin.jvm.internal.o.b(source, "timeline")) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.width = is4.a.b(viewFindViewById.getContext(), 16);
            layoutParams.height = is4.a.b(viewFindViewById.getContext(), 16);
        }
        if (this.f12661m == 39) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            sf2.m2.f355463f.a().g(this.f12657f, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m, sf2.f2.f355344f);
        }
        hj2.c.f262138a.e(holder, jumpView, i(finderJumpInfo), false);
    }
}
