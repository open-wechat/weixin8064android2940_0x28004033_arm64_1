package ep1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.WalletTextView;

/* loaded from: classes10.dex */
public class b3 {
    public TextView A;
    public CdnImageView B;
    public LinearLayout C;
    public CdnImageView D;
    public TextView E;
    public TextView F;
    public ImageView G;
    public RelativeLayout H;
    public RelativeLayout I;

    /* renamed from: J, reason: collision with root package name */
    public View f222678J;
    public View K;
    public WalletTextView L;
    public RecyclerView M;
    public x2 N;
    public LinearLayout O;
    public LinearLayout P;
    public WeImageView Q;
    public TextView R;
    public LinearLayout S;
    public Button T;
    public Button U;
    public RelativeLayout V;
    public LinearLayout W;
    public WeImageView X;
    public LinearLayout Y;
    public TextView Z;

    /* renamed from: a, reason: collision with root package name */
    public View f222679a;

    /* renamed from: a0, reason: collision with root package name */
    public LinearLayout f222680a0;

    /* renamed from: b, reason: collision with root package name */
    public RelativeLayout f222681b;

    /* renamed from: b0, reason: collision with root package name */
    public RelativeLayout f222682b0;

    /* renamed from: c, reason: collision with root package name */
    public RelativeLayout f222683c;

    /* renamed from: c0, reason: collision with root package name */
    public WeImageView f222684c0;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f222685d;

    /* renamed from: d0, reason: collision with root package name */
    public WeImageView f222686d0;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f222687e;

    /* renamed from: e0, reason: collision with root package name */
    public TextView f222688e0;

    /* renamed from: f, reason: collision with root package name */
    public TextView f222689f;

    /* renamed from: f0, reason: collision with root package name */
    public CdnImageView f222690f0;

    /* renamed from: g, reason: collision with root package name */
    public TextView f222691g;

    /* renamed from: g0, reason: collision with root package name */
    public TextView f222692g0;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f222693h;

    /* renamed from: h0, reason: collision with root package name */
    public WalletTextView f222694h0;

    /* renamed from: i, reason: collision with root package name */
    public RelativeLayout f222695i;

    /* renamed from: j, reason: collision with root package name */
    public RelativeLayout f222696j;

    /* renamed from: k, reason: collision with root package name */
    public View f222697k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f222698l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f222699m;

    /* renamed from: n, reason: collision with root package name */
    public RelativeLayout f222700n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f222701o;

    /* renamed from: p, reason: collision with root package name */
    public LinearLayout f222702p;

    /* renamed from: q, reason: collision with root package name */
    public WalletTextView f222703q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f222704r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f222705s;

    /* renamed from: t, reason: collision with root package name */
    public RelativeLayout f222706t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f222707u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f222708v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f222709w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f222710x;

    /* renamed from: y, reason: collision with root package name */
    public RelativeLayout f222711y;

    /* renamed from: z, reason: collision with root package name */
    public CdnImageView f222712z;

    public void a(View view, Context context, int i16) {
        this.f222679a = view;
        this.f222681b = (RelativeLayout) view.findViewById(R.id.c5r);
        this.f222683c = (RelativeLayout) view.findViewById(R.id.c5q);
        this.f222689f = (TextView) view.findViewById(R.id.c5v);
        this.f222691g = (TextView) view.findViewById(R.id.c5t);
        this.f222693h = (ImageView) view.findViewById(R.id.put);
        this.f222685d = (WeImageView) view.findViewById(R.id.c5s);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.c5u);
        this.f222687e = weImageView;
        weImageView.setRotation(270.0f);
        this.f222683c.setBackgroundResource(R.drawable.f38107pz);
        this.f222681b.setBackgroundResource(R.drawable.f38105px);
        if (i16 == 2) {
            this.f222689f.setText(context.getString(R.string.b_r));
            this.f222685d.setImageResource(R.raw.icon_outlined_collect_mch);
        } else {
            this.f222689f.setText(context.getString(R.string.b_t));
            this.f222685d.setImageResource(R.raw.icon_outlined_collect_personal);
        }
        this.f222696j = (RelativeLayout) view.findViewById(R.id.c2i);
        this.f222695i = (RelativeLayout) view.findViewById(R.id.c2j);
        this.f222697k = view.findViewById(R.id.c4k);
        TextView textView = (TextView) view.findViewById(R.id.c5p);
        this.f222698l = textView;
        com.tencent.mm.wallet_core.ui.r1.d(textView);
        this.f222699m = (LinearLayout) view.findViewById(R.id.q0j);
        this.f222700n = (RelativeLayout) view.findViewById(R.id.q0g);
        this.f222701o = (TextView) view.findViewById(R.id.q0k);
        ((WeImageView) view.findViewById(R.id.q0h)).setRotation(90.0f);
        this.f222706t = (RelativeLayout) view.findViewById(R.id.c4u);
        ImageView imageView = (ImageView) view.findViewById(R.id.c4t);
        this.f222707u = imageView;
        if (i16 == 2) {
            imageView.setContentDescription(context.getString(R.string.b_q));
        } else {
            imageView.setContentDescription(context.getString(R.string.b_s));
        }
        ViewGroup.LayoutParams layoutParams = this.f222706t.getLayoutParams();
        layoutParams.width = is4.a.b(context, 206);
        layoutParams.height = is4.a.b(context, 206);
        this.f222706t.setLayoutParams(layoutParams);
        this.f222702p = (LinearLayout) view.findViewById(R.id.c2s);
        this.f222703q = (WalletTextView) view.findViewById(R.id.c2q);
        this.f222704r = (TextView) view.findViewById(R.id.c2o);
        this.f222705s = (TextView) view.findViewById(R.id.c2p);
        this.f222708v = (TextView) view.findViewById(R.id.c5g);
        this.f222709w = (TextView) view.findViewById(R.id.c5o);
        this.f222710x = (TextView) view.findViewById(R.id.c4n);
        this.f222711y = (RelativeLayout) view.findViewById(R.id.sll);
        this.f222712z = (CdnImageView) view.findViewById(R.id.slm);
        this.A = (TextView) view.findViewById(R.id.sln);
        this.B = (CdnImageView) view.findViewById(R.id.slk);
        this.C = (LinearLayout) view.findViewById(R.id.c28);
        this.D = (CdnImageView) view.findViewById(R.id.c27);
        this.E = (TextView) view.findViewById(R.id.c2g);
        this.F = (TextView) view.findViewById(R.id.c2h);
        this.G = (ImageView) view.findViewById(R.id.c2f);
        this.H = (RelativeLayout) view.findViewById(R.id.c2e);
        this.I = (RelativeLayout) view.findViewById(R.id.c2d);
        this.f222678J = view.findViewById(R.id.c2c);
        this.K = view.findViewById(R.id.c2b);
        this.L = (WalletTextView) view.findViewById(R.id.c2_);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.c29);
        this.M = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        this.O = (LinearLayout) view.findViewById(R.id.c49);
        this.P = (LinearLayout) view.findViewById(R.id.pus);
        this.Q = (WeImageView) view.findViewById(R.id.c4a);
        this.R = (TextView) view.findViewById(R.id.c4c);
        this.S = (LinearLayout) view.findViewById(R.id.f40464rg5);
        this.T = (Button) view.findViewById(R.id.c4_);
        this.U = (Button) view.findViewById(R.id.c4b);
        this.V = (RelativeLayout) view.findViewById(R.id.c2x);
        this.W = (LinearLayout) view.findViewById(R.id.f40452c30);
        this.X = (WeImageView) view.findViewById(R.id.c2z);
        this.Y = (LinearLayout) view.findViewById(R.id.c2w);
        this.Z = (TextView) view.findViewById(R.id.c2y);
        this.f222680a0 = (LinearLayout) view.findViewById(R.id.f40466c51);
        this.f222682b0 = (RelativeLayout) view.findViewById(R.id.c4w);
        this.f222688e0 = (TextView) view.findViewById(R.id.c4z);
        this.f222684c0 = (WeImageView) view.findViewById(R.id.c4x);
        WeImageView weImageView2 = (WeImageView) view.findViewById(R.id.c4y);
        this.f222686d0 = weImageView2;
        weImageView2.setRotation(270.0f);
        if (i16 == 2) {
            this.f222688e0.setText(context.getString(R.string.b_r));
            this.f222684c0.setImageResource(R.raw.icon_outlined_collect_mch);
        } else {
            this.f222688e0.setText(context.getString(R.string.b_t));
            this.f222684c0.setImageResource(R.raw.icon_outlined_collect_personal);
        }
        this.f222690f0 = (CdnImageView) view.findViewById(R.id.c4v);
        this.f222692g0 = (TextView) view.findViewById(R.id.f40467c52);
        this.f222694h0 = (WalletTextView) view.findViewById(R.id.f40465c50);
    }
}
