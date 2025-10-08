package ct2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import br.u;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.ok;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import vj.w7;

/* loaded from: classes6.dex */
public final class j implements f {

    /* renamed from: a, reason: collision with root package name */
    public final Context f205884a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f205885b;

    /* renamed from: c, reason: collision with root package name */
    public final WeImageView f205886c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f205887d;

    /* renamed from: e, reason: collision with root package name */
    public View.OnClickListener f205888e;

    public j(ViewGroup parent) {
        o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.e8a, parent, true);
        Context context = parent.getContext();
        o.f(context, "getContext(...)");
        this.f205884a = context;
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.to5);
        this.f205885b = viewGroup2;
        if (viewGroup2 != null) {
            viewGroup2.setBackground(null);
        }
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.toa);
        this.f205886c = weImageView;
        if (weImageView != null) {
            weImageView.setEnableColorFilter(false);
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.tob);
        this.f205887d = textView;
        if (textView != null) {
            ok.i(textView.getPaint());
        }
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(new i(this));
        }
        w7 w7Var = (w7) n0.c(w7.class);
        o.e(viewGroup2, "null cannot be cast to non-null type android.view.View");
        ((u) w7Var).aa(viewGroup2);
    }

    @Override // ct2.f
    public void a(int i16) {
        WeImageView weImageView = this.f205886c;
        o.d(weImageView);
        TextView textView = this.f205887d;
        if (i16 == 2) {
            weImageView.setImageResource(R.raw.radio_off_white);
        } else {
            if (i16 == 0 || i16 == 1) {
                if (textView != null) {
                    textView.setAlpha(1.0f);
                }
                weImageView.setImageResource(R.raw.checkbox_selected_small);
            } else if (i16 == 3) {
                if (textView != null) {
                    textView.setAlpha(0.3f);
                }
                weImageView.setImageResource(R.raw.checkbox_selected_small);
            }
        }
        ViewGroup viewGroup = this.f205885b;
        if (viewGroup != null) {
            viewGroup.setClickable(true);
        }
        boolean z16 = (i16 == 2 || i16 == 0) || i16 == 1;
        Context context = this.f205884a;
        if (z16) {
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            if (viewGroup != null) {
                viewGroup.setBackground(is4.a.i(context, R.drawable.d1a));
            }
            if (viewGroup != null) {
                viewGroup.setEnabled(true);
            }
        } else if (i16 == 3) {
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            if (viewGroup != null) {
                viewGroup.setBackground(is4.a.i(context, R.drawable.d1_));
            }
            if (viewGroup != null) {
                viewGroup.setEnabled(false);
            }
            if (viewGroup != null) {
                viewGroup.setClickable(false);
            }
        }
        if ((i16 == 2 || i16 == 0) || i16 == 1) {
            if (textView != null) {
                textView.setTextColor(is4.a.d(context, R.color.f35393an));
            }
        } else {
            if (i16 != 3 || textView == null) {
                return;
            }
            textView.setTextColor(is4.a.d(context, R.color.abx));
        }
    }

    public void b(View.OnClickListener l16) {
        o.g(l16, "l");
        this.f205888e = l16;
    }

    @Override // ct2.f
    public void reset() {
        ViewGroup viewGroup = this.f205885b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
