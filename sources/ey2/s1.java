package ey2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPaySelectCardTypeUI;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.gl3;

/* loaded from: classes4.dex */
public class s1 {

    /* renamed from: a */
    public WeImageView f224581a;

    /* renamed from: b */
    public TextView f224582b;

    /* renamed from: c */
    public TextView f224583c;

    /* renamed from: d */
    public CdnImageView f224584d;

    /* renamed from: e */
    public TextView f224585e;

    /* renamed from: f */
    public ImageView f224586f;

    /* renamed from: g */
    public final /* synthetic */ HoneyPaySelectCardTypeUI f224587g;

    public s1(HoneyPaySelectCardTypeUI honeyPaySelectCardTypeUI, o1 o1Var) {
        this.f224587g = honeyPaySelectCardTypeUI;
    }

    public final void a(View view, gl3 gl3Var) {
        this.f224581a = (WeImageView) view.findViewById(R.id.h55);
        this.f224582b = (TextView) view.findViewById(R.id.h57);
        this.f224583c = (TextView) view.findViewById(R.id.h56);
        this.f224586f = (ImageView) view.findViewById(R.id.h54);
        this.f224581a.setImageResource(dy2.h.c(gl3Var.f400023h));
        boolean z16 = gl3Var.f400022g;
        HoneyPaySelectCardTypeUI honeyPaySelectCardTypeUI = this.f224587g;
        if (z16) {
            this.f224581a.setIconColor(honeyPaySelectCardTypeUI.getContext().getResources().getColor(R.color.FG_2));
        } else {
            this.f224581a.setIconColor(honeyPaySelectCardTypeUI.getContext().getResources().getColor(R.color.ao));
        }
        this.f224582b.setText(gl3Var.f400019d);
        this.f224583c.setText(gl3Var.f400020e);
        if (!gl3Var.f400022g) {
            view.setOnClickListener(new r1(this, gl3Var));
            return;
        }
        m2.j("MicroMsg.HoneyPaySelectCardTypeUI", "disable this card", null);
        view.setEnabled(false);
        this.f224586f.setVisibility(8);
        this.f224582b.setTextColor(honeyPaySelectCardTypeUI.getContext().getResources().getColor(R.color.FG_2));
        this.f224583c.setTextColor(honeyPaySelectCardTypeUI.getContext().getResources().getColor(R.color.FG_2));
    }
}
