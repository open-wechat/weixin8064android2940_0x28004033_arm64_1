package lp2;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import j42.q0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class b extends wo2.b {
    public b(int i16) {
        super(i16, 0);
    }

    @Override // wo2.b, po2.k, po2.i
    public void e(boolean z16) throws Resources.NotFoundException {
        int i16;
        int i17 = z16 ? R.color.a0c : R.color.f35705jj;
        if (z16) {
            if (this.f329214i == R.string.ery) {
                r("", true);
            }
            i16 = R.raw.icons_filled_channels_like_bold;
        } else {
            i16 = R.raw.icons_filled_channels_like_thick;
        }
        int i18 = i16;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        CharSequence charSequenceI = i(context);
        int dimension = (int) a3.f181960a.getResources().getDimension(R.dimen.f36511cs);
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        CharSequence charSequenceI2 = q0.i(charSequenceI, context2, '#', i18, i17, dimension, dimension);
        TextView textView = this.f329215j;
        if (textView != null) {
            textView.setText(charSequenceI2);
            k(z16);
            j(z16);
        }
    }

    @Override // wo2.b, po2.k
    public void f(ViewGroup tabView) throws JSONException {
        o.g(tabView, "tabView");
        super.f(tabView);
        m2.j("Finder.FinderWxNotifyTab", "onTabSelected real", null);
        if (this.f329214i == R.string.ery) {
            r("", true);
        }
    }

    @Override // wo2.b, po2.k
    public void g(ViewGroup tabView) {
        o.g(tabView, "tabView");
        m2.j("Finder.FinderWxNotifyTab", "onTabUnSelected real", null);
        r("", false);
    }

    @Override // wo2.b
    public void r(String str, boolean z16) {
        if (this.f394102l != null) {
            int i16 = this.f329214i;
            if (i16 == R.string.ery) {
                kr2 kr2VarG0 = ((w6) n0.c(w6.class)).ke().G0("WxMessageLike");
                q(str, z16, kr2VarG0 != null && kr2VarG0.f403372d == 2);
            } else if (i16 == R.string.erv) {
                kr2 kr2VarG02 = ((w6) n0.c(w6.class)).ke().G0("WxMessageComment");
                q(str, z16, kr2VarG02 != null && kr2VarG02.f403372d == 2);
            }
        }
    }
}
