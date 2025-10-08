package w02;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.a96;
import wq4.hl0;
import wq4.jl0;
import wq4.kl0;
import wq4.lm0;
import wq4.tl0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class v0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f388233f;

    public v0(fa faVar) {
        super(faVar);
        this.f388233f = is4.a.h(faVar.f95260a, R.dimen.f36587ew);
    }

    @Override // w02.c
    public Integer c(zk0 zk0Var) {
        return (zk0Var == null || zk0Var.I == 33) ? Integer.valueOf(R.raw.fav_type_music) : Integer.valueOf(R.raw.icons_outlined_subscriptions);
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Throwable {
        View view2;
        u0 u0Var;
        int i16;
        hl0 hl0Var;
        jl0 jl0Var;
        a96 a96Var;
        if (d2Var.field_favProto == null) {
            m2.s("MicroMsg.FavUrlListItem", "getView: err favProto null", null);
            d2Var.field_favProto = new tl0();
        }
        Context context = viewGroup.getContext();
        if (view == null) {
            u0 u0Var2 = new u0();
            View viewInflate = View.inflate(context, R.layout.abb, null);
            a(viewInflate, u0Var2, d2Var);
            u0Var2.f388226k = (ImageView) viewInflate.findViewById(R.id.dum);
            u0Var2.f388227l = (ImageView) viewInflate.findViewById(R.id.dur);
            u0Var2.f388228m = (TextView) viewInflate.findViewById(R.id.dwp);
            u0Var2.f388229n = (TextView) viewInflate.findViewById(R.id.f40899du0);
            u0Var2.f388228m.setMaxLines(2);
            TextView textView = (TextView) viewInflate.findViewById(R.id.f40899du0);
            u0Var2.f388229n = textView;
            textView.setMaxLines(2);
            u0Var = u0Var2;
            view2 = viewInflate;
        } else {
            view2 = view;
            u0Var = (u0) view.getTag();
        }
        f(u0Var, d2Var);
        zk0 zk0VarG = o1.G(d2Var);
        lm0 lm0Var = d2Var.field_favProto.f410842m;
        if (lm0Var == null) {
            m2.s("MicroMsg.FavUrlListItem", "getView: urlItem null, type=%d, id=%d, sourceType=%d", Integer.valueOf(d2Var.field_type), Integer.valueOf(d2Var.field_id), Integer.valueOf(d2Var.field_sourceType));
        }
        TextView textView2 = u0Var.f388228m;
        zk0 zk0VarG2 = o1.G(d2Var);
        String str = lm0Var != null ? lm0Var.f404218d : "";
        if (x8.K0(str) && zk0VarG2 != null) {
            str = zk0VarG2.f416077d;
        }
        if (x8.K0(str)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(str);
            textView2.setVisibility(0);
        }
        int i17 = d2Var.field_type;
        if (i17 == 33) {
            if (zk0VarG != null && (a96Var = zk0VarG.A1.G) != null) {
                int i18 = a96Var.f394557d;
                x74.d dVar = x74.d.f421293a;
                boolean z16 = i18 == 4;
                boolean zQ = x74.d.q(i18);
                boolean zT = true ^ x74.d.f421293a.t(a96Var.f394557d);
                String strN = x74.d.n(viewGroup.getContext(), a96Var);
                if (z16) {
                    u0Var.f388167c.setText("");
                    u0Var.f388229n.setText(strN);
                } else if (zQ || zT) {
                    u0Var.f388167c.setText(x74.d.g(x74.d.u(a96Var.f394558e)));
                    if (zT) {
                        u0Var.f388229n.setText(is4.a.r(context, R.string.c_6));
                    } else {
                        u0Var.f388229n.setText(is4.a.r(context, R.string.c_5));
                    }
                } else {
                    if (x8.K0(strN)) {
                        strN = zk0VarG.f416081f;
                    }
                    u0Var.f388167c.setText(strN);
                }
            }
        } else if (i17 == 24) {
            tl0 tl0Var = d2Var.field_favProto;
            hl0 hl0Var2 = tl0Var != null ? tl0Var.P : null;
            int i19 = d2Var.field_subType;
            if (hl0Var2 != null) {
                if (i19 == 0 && (i16 = hl0Var2.f400865e) != 0) {
                    i19 = i16;
                }
                u0Var.f388228m.setVisibility(0);
                u0Var.f388229n.setVisibility(0);
                String str2 = hl0Var2.f400870m;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = hl0Var2.f400869i;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = hl0Var2.f400867g;
                if (str4 == null) {
                    str4 = "";
                }
                u0Var.f388229n.setText(str2);
                u0Var.f388228m.setText(str3);
                u0Var.f388167c.setText(str4);
                u0Var.f388166b.setVisibility(0);
                if (i19 == 1) {
                    u0Var.f388166b.s(R.raw.favorites_ask_logo, R.color.FG_2);
                } else if (i19 == 2) {
                    u0Var.f388166b.s(R.raw.search_filled, R.color.FG_2);
                }
            }
        }
        int iA = qo4.w.a(zk0VarG.K);
        fa faVar = this.f388128c;
        ImageView imageView = u0Var.f388226k;
        if (iA == R.raw.app_attach_file_icon_unknow) {
            iA = R.drawable.f38283bi5;
        }
        int i26 = this.f388233f;
        faVar.c(imageView, zk0VarG, d2Var, iA, i26, i26);
        tl0 tl0Var2 = d2Var.field_favProto;
        if ((tl0Var2 == null || (jl0Var = tl0Var2.K) == null || jl0Var.f402503d != 16) && (lm0Var == null || x8.K0(lm0Var.f404232u))) {
            u0Var.f388227l.setVisibility(8);
        } else {
            u0Var.f388227l.setImageResource(R.raw.shortvideo_play_btn);
            u0Var.f388227l.setVisibility(0);
        }
        if (d2Var.field_type == 24) {
            tl0 tl0Var3 = d2Var.field_favProto;
            if (tl0Var3 == null || (hl0Var = tl0Var3.P) == null || hl0Var.f400868h != 2) {
                u0Var.f388227l.setVisibility(8);
            } else {
                u0Var.f388227l.setImageResource(R.raw.shortvideo_play_btn);
                u0Var.f388227l.setVisibility(0);
            }
        }
        ImageView imageView2 = u0Var.f388227l;
        if (imageView2 != null) {
            imageView2.setContentDescription("");
        }
        if (zk0VarG.I == 33) {
            c.h(u0Var.f388226k, 33);
        } else {
            c.h(u0Var.f388226k, 5);
        }
        return view2;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        jl0 jl0Var;
        u0 u0Var = (u0) view.getTag();
        Context context = view.getContext();
        ImageView imageView = u0Var.f388226k;
        d2 d2Var = u0Var.f388165a;
        tl0 tl0Var = d2Var.field_favProto;
        if (tl0Var != null && (jl0Var = tl0Var.K) != null && jl0Var.f402503d >= 0) {
            int[] iArr = new int[2];
            if (imageView != null) {
                int width = imageView.getWidth();
                int height = imageView.getHeight();
                imageView.getLocationInWindow(iArr);
                jl0 jl0Var2 = d2Var.field_favProto.K;
                kl0 kl0Var = new kl0();
                jl0Var2.f402513q = kl0Var;
                kl0Var.f403219d = iArr[0];
                kl0Var.f403220e = iArr[1];
                kl0Var.f403221f = width;
                kl0Var.f403222g = height;
            }
        }
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, u0Var.f388165a, vl0Var);
    }

    @Override // w02.c
    public void g(g gVar) {
        lm0 lm0Var;
        try {
            tl0 tl0Var = gVar.f388165a.field_favProto;
            if (tl0Var != null) {
                lm0Var = tl0Var.f410842m;
            } else {
                m2.e("MicroMsg.FavUrlListItem", "renderNameArea: favProto error ", null);
                lm0Var = null;
            }
            if (lm0Var != null && !x8.K0(lm0Var.f404232u)) {
                gVar.f388167c.setText(R.string.k1i);
            } else {
                if (gVar.f388165a.field_type == 33) {
                    return;
                }
                super.g(gVar);
            }
        } catch (Exception unused) {
        }
    }
}
