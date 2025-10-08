package vz4;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingVideoMvvmView;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class c3 extends com.tencent.mm.ui.chatting.viewitems.g0 {

    /* renamed from: m, reason: collision with root package name */
    public static final SparseArray f387618m = new SparseArray();

    /* renamed from: n, reason: collision with root package name */
    public static final Map f387619n = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public ChattingVideoMvvmView f387620b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f387621c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f387622d;

    /* renamed from: e, reason: collision with root package name */
    public MMPinProgressBtn f387623e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f387624f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f387625g;

    /* renamed from: h, reason: collision with root package name */
    public View f387626h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f387627i;

    /* renamed from: j, reason: collision with root package name */
    public LinearLayout f387628j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f387629k;

    /* renamed from: l, reason: collision with root package name */
    public WeImageView f387630l;

    public static boolean b() {
        return ((gb0.c1) ((dp4.o) bv4.n0.c(dp4.o.class))).aa();
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x039b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.tencent.mm.ui.chatting.viewitems.a0 r25, vz4.c3 r26, com.tencent.mm.storage.i8 r27, boolean r28, com.tencent.mm.ui.chatting.adapter.q r29, nx4.c r30, int r31, android.view.View.OnLongClickListener r32) {
        /*
            Method dump skipped, instructions count: 2038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.c3.c(com.tencent.mm.ui.chatting.viewitems.a0, vz4.c3, com.tencent.mm.storage.i8, boolean, com.tencent.mm.ui.chatting.adapter.q, nx4.c, int, android.view.View$OnLongClickListener):void");
    }

    public static void d(nx4.c cVar, c3 c3Var, boolean z16) {
        com.tencent.mm.pluginsdk.ui.i0 i0Var = ((com.tencent.mm.ui.chatting.component.l2) ((hx4.f) cVar.f315255c.a(hx4.f.class))).f187701m;
        if (i0Var == null || !i0Var.f180421e) {
            c3Var.f387626h.setBackgroundResource(R.drawable.f38046o8);
            c3Var.f387624f.setTextColor(is4.a.d(cVar.g(), R.color.BW_0_Alpha_0_3));
        } else {
            c3Var.f387626h.setBackgroundResource(R.drawable.f38047o9);
            c3Var.f387624f.setTextColor(is4.a.d(cVar.g(), R.color.BW_0_Alpha_0_5));
        }
        c3Var.f387626h.getViewTreeObserver().addOnPreDrawListener(new b3(c3Var, z16));
    }

    public com.tencent.mm.ui.chatting.viewitems.g0 a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f387621c = (ImageView) view.findViewById(R.id.bkq);
        this.f387622d = (ImageView) view.findViewById(R.id.f40374br0);
        this.f387623e = (MMPinProgressBtn) view.findViewById(R.id.bku);
        this.f387624f = (TextView) view.findViewById(R.id.brj);
        this.f387625g = (ImageView) view.findViewById(R.id.bri);
        this.f387626h = view.findViewById(R.id.brh);
        this.f387627i = (LinearLayout) view.findViewById(R.id.oy_);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f387628j = (LinearLayout) view.findViewById(R.id.sk7);
        this.f387629k = (TextView) view.findViewById(R.id.sk9);
        this.f387630l = (WeImageView) view.findViewById(R.id.sk8);
        this.f387620b = (ChattingVideoMvvmView) view.findViewById(R.id.skt);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.otv);
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
        in.a0 a0Var = new in.a0();
        uy4.b bVar = a0Var.f271127b;
        a0Var.f271127b = null;
        a0Var.c(bVar, null);
        View viewA = a0Var.a(view.getContext());
        viewGroup.addView(viewA);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewA.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        viewA.setLayoutParams(layoutParams);
        if (z16) {
            layoutParams.gravity = 3;
        } else {
            layoutParams.gravity = 5;
        }
        zz4.g.a(viewA, true, z16);
        setQuoteView(a0Var);
        return this;
    }
}
