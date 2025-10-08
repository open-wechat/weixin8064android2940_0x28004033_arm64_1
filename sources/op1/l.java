package op1;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public abstract class l extends a {

    /* renamed from: x */
    public static final int f321301x;

    /* renamed from: y */
    public static final int f321302y;

    /* renamed from: e */
    public qp1.a f321303e;

    /* renamed from: f */
    public final ImageView f321304f;

    /* renamed from: g */
    public final WXRTEditText f321305g;

    /* renamed from: h */
    public final WXRTEditText f321306h;

    /* renamed from: i */
    public final LinearLayout f321307i;

    /* renamed from: m */
    public final TextView f321308m;

    /* renamed from: n */
    public final TextView f321309n;

    /* renamed from: o */
    public final ImageView f321310o;

    /* renamed from: p */
    public final View f321311p;

    /* renamed from: q */
    public final LinearLayout f321312q;

    /* renamed from: r */
    public final LinearLayout f321313r;

    /* renamed from: s */
    public final LinearLayout f321314s;

    /* renamed from: t */
    public final LinearLayout f321315t;

    /* renamed from: u */
    public final LinearLayout f321316u;

    /* renamed from: v */
    public final LinearLayout f321317v;

    /* renamed from: w */
    public final View.OnClickListener f321318w;

    static {
        float f16 = Resources.getSystem().getDisplayMetrics().density;
        f321301x = Resources.getSystem().getDisplayMetrics().widthPixels;
        f321302y = (int) ((f16 * 40.0f) + 0.5f);
    }

    public l(View view, vp1.z zVar) {
        super(view, zVar);
        this.f321318w = new k(this);
        this.f321304f = (ImageView) view.findViewById(R.id.d67);
        this.f321311p = view.findViewById(R.id.oy4);
        this.f321307i = (LinearLayout) view.findViewById(R.id.kea);
        this.f321312q = (LinearLayout) view.findViewById(R.id.kf3);
        TextView textView = (TextView) view.findViewById(R.id.keb);
        this.f321308m = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.ke9);
        this.f321309n = textView2;
        this.f321310o = (ImageView) view.findViewById(R.id.ke_);
        textView.setTextSize(16.0f);
        textView2.setTextSize(12.0f);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.kf1);
        this.f321313r = linearLayout;
        linearLayout.setVisibility(8);
        ((LinearLayout) view.findViewById(R.id.keu)).setVisibility(8);
        ((LinearLayout) view.findViewById(R.id.ke8)).setVisibility(8);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.kmx);
        this.f321315t = linearLayout2;
        linearLayout2.setBackgroundColor(1347529272);
        linearLayout2.setVisibility(8);
        linearLayout2.setOnClickListener(new h(this));
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.kn7);
        this.f321316u = linearLayout3;
        linearLayout3.setBackgroundColor(1347529272);
        linearLayout3.setVisibility(4);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.kn1);
        this.f321317v = linearLayout4;
        linearLayout4.setBackgroundColor(1347529272);
        linearLayout4.setVisibility(4);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.d77);
        this.f321314s = linearLayout5;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout5.getLayoutParams();
        layoutParams.width = f321301x - f321302y;
        layoutParams.height = -2;
        linearLayout5.setLayoutParams(layoutParams);
        WXRTEditText wXRTEditText = (WXRTEditText) view.findViewById(R.id.azq);
        this.f321306h = wXRTEditText;
        WXRTEditText wXRTEditText2 = (WXRTEditText) view.findViewById(R.id.azt);
        this.f321305g = wXRTEditText2;
        ((LinearLayout) view.findViewById(R.id.azr)).setOnClickListener(new i(this));
        ((LinearLayout) view.findViewById(R.id.azu)).setOnClickListener(new j(this));
        wXRTEditText.setEditTextType(2);
        wXRTEditText2.setEditTextType(1);
        wXRTEditText2.F = this;
        wXRTEditText.F = this;
        this.f321291d.f(wXRTEditText2);
        this.f321291d.f(wXRTEditText);
    }

    @Override // op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        m2.j("MicroMsg.EditorOtherItemHolder", "ImageItemHolder position is %d, editable:%b", Integer.valueOf(getLayoutPosition()), Boolean.valueOf(this.f321291d.f385364d));
        this.f321303e = aVar;
        WXRTEditText wXRTEditText = this.f321305g;
        wXRTEditText.setPosInDataList(i16);
        WXRTEditText wXRTEditText2 = this.f321306h;
        wXRTEditText2.setPosInDataList(i16);
        if (wp1.s.K) {
            wp1.s.h().D(this.f321315t, this.f321316u, this.f321317v, i16);
        }
        aVar.f338700d = wXRTEditText;
        aVar.f338701e = wXRTEditText2;
        aVar.f338702f = null;
        if (!aVar.f338698b) {
            if (wXRTEditText.hasFocus()) {
                wXRTEditText.clearFocus();
            }
            if (wXRTEditText2.hasFocus()) {
                wXRTEditText2.clearFocus();
            }
        } else if (aVar.f338703g) {
            wXRTEditText.requestFocus();
        } else {
            wXRTEditText2.requestFocus();
        }
        LinearLayout linearLayout = this.f321307i;
        if (linearLayout.getVisibility() == 0) {
            if (aVar.f338704h) {
                linearLayout.setBackgroundResource(R.drawable.rq);
            } else {
                linearLayout.setBackgroundResource(R.drawable.rp);
            }
        }
    }
}
