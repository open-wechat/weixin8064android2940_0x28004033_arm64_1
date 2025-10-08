package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;

/* loaded from: classes6.dex */
public class k2 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ l2 f189666d;

    public k2(l2 l2Var, i2 i2Var) {
        this.f189666d = l2Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f189666d.f189702u;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (bu0.g0) this.f189666d.f189701t.f17833g.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        int i17;
        l2 l2Var = this.f189666d;
        ViewGroup viewGroup2 = view == null ? (ViewGroup) l2Var.f189695n.inflate(R.layout.dlj, viewGroup, false) : (ViewGroup) view;
        TextView textView = (TextView) viewGroup2.findViewById(R.id.rfj);
        ImageView imageView = (ImageView) viewGroup2.findViewById(R.id.rfi);
        imageView.setVisibility(8);
        bu0.g0 g0Var = (bu0.g0) l2Var.f189701t.f17833g.get(i16);
        viewGroup2.setTag(g0Var);
        boolean z16 = l2Var.f189689e.booleanValue() && l2Var.f189690f.equals(g0Var.f17830d) && l2Var.f189691g;
        Context context = l2Var.f189694m;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooterCustomSubmenu", "showRedDotTextView\uff1a%s", g0Var.f17830d);
            textView.setEllipsize(null);
            Drawable drawable = context.getResources().getDrawable(R.drawable.b8i);
            drawable.setBounds(0, 0, lk.a(context, 8), lk.a(context, 8));
            y45.n nVar = new y45.n(drawable, 1);
            SpannableString spannableString = new SpannableString("@");
            spannableString.setSpan(nVar, 0, 1, 33);
            StringBuilder sb6 = new StringBuilder();
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = g0Var.f17829c;
            ((w90.e) xVar).getClass();
            sb6.append((Object) com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
            sb6.append(" ");
            textView.setText(TextUtils.concat(sb6.toString(), spannableString));
        } else if (g0Var.f17837k != 0) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = g0Var.f17829c;
            ((w90.e) xVar2).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
            int i18 = g0Var.f17837k;
            switch (i18) {
                case 1:
                    i17 = R.raw.biz_link_regular;
                    break;
                case 2:
                    i17 = R.raw.biz_mini_program_circle_regular;
                    break;
                case 3:
                    i17 = R.raw.biz_subscriptions_regular;
                    break;
                case 4:
                    i17 = R.raw.biz_bubble_circle_regular;
                    break;
                case 5:
                    i17 = R.raw.biz_scan_regular;
                    break;
                case 6:
                case 7:
                    i17 = R.raw.ecs_regular;
                    break;
                case 8:
                default:
                    i17 = 0;
                    break;
                case 9:
                    i17 = R.raw.actionbar_particular_icon;
                    break;
            }
            if (i17 != 0) {
                imageView.setImageDrawable(gk.e(context, i17, context.getResources().getColor(R.color.FG_2)));
                imageView.setVisibility(0);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooterCustomSubmenu", "get empty res id, username: %s, icon show type: %d", g0Var.f17829c, Integer.valueOf(i18));
            }
        } else {
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            String str3 = g0Var.f17829c;
            ((w90.e) xVar3).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str3));
        }
        return viewGroup2;
    }
}
