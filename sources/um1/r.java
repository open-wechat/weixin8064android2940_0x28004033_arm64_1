package um1;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import tw4.e1;

/* loaded from: classes13.dex */
public abstract class r {
    public static void a(MMActivity mMActivity, q qVar) {
        e1.J(mMActivity, true, mMActivity.getString(R.string.arq), "", mMActivity.getString(R.string.x1), mMActivity.getString(R.string.sg), new i(qVar), new j());
    }

    public static void b(MMActivity mMActivity, String str, String str2, q qVar) {
        if (TextUtils.isEmpty(str2)) {
            str2 = mMActivity.getString(R.string.t2);
        }
        e1.J(mMActivity, true, str2, mMActivity.getString(R.string.yv), mMActivity.getString(R.string.x1), mMActivity.getString(R.string.sg), new g(qVar, str), new h());
    }

    public static void c(MMActivity mMActivity, String str) {
        if (TextUtils.isEmpty(str)) {
            str = mMActivity.getString(R.string.aw9);
        }
        e(mMActivity, str, false);
    }

    public static void d(MMActivity mMActivity, String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            str = "errcode = " + i16;
        }
        e(mMActivity, str, false);
    }

    public static void e(MMActivity mMActivity, String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            str = mMActivity.getString(R.string.aw9);
        }
        e1.F(mMActivity, str, null, false, new k(z16, mMActivity));
    }

    public static void f(Context context, int i16, int i17, String str) throws Resources.NotFoundException {
        com.tencent.mm.ui.widget.dialog.g0 g0VarQ;
        if (i16 == -1) {
            return;
        }
        if (i16 == R.layout.ra) {
            String string = context.getResources().getString(i17);
            String string2 = context.getResources().getString(R.string.at8);
            n nVar = new n();
            View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i16, (ViewGroup) null);
            if (i16 == R.layout.r_) {
                ((TextView) viewInflate.findViewById(R.id.bc2)).setText(context.getResources().getString(R.string.arf, TextUtils.isEmpty(str) ? context.getResources().getString(R.string.as3) : str));
            } else if (i16 == R.layout.r9) {
                ((TextView) viewInflate.findViewById(R.id.bc2)).setText(context.getResources().getString(R.string.are, TextUtils.isEmpty(str) ? context.getResources().getString(R.string.as3) : str));
            }
            g0VarQ = e1.v(context, string, string2, viewInflate, nVar);
        } else {
            String string3 = context.getResources().getString(i17);
            String string4 = context.getResources().getString(R.string.ati);
            String string5 = context.getResources().getString(R.string.at8);
            o oVar = new o(context);
            f fVar = new f();
            View viewInflate2 = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i16, (ViewGroup) null);
            if (i16 == R.layout.r_) {
                ((TextView) viewInflate2.findViewById(R.id.bc2)).setText(context.getResources().getString(R.string.arf, TextUtils.isEmpty(str) ? context.getResources().getString(R.string.as3) : str));
            } else if (i16 == R.layout.r9) {
                ((TextView) viewInflate2.findViewById(R.id.bc2)).setText(context.getResources().getString(R.string.are, TextUtils.isEmpty(str) ? context.getResources().getString(R.string.as3) : str));
            }
            g0VarQ = e1.q(context, string3, viewInflate2, string4, string5, oVar, fVar);
        }
        if (g0VarQ != null) {
            g0VarQ.show();
        }
    }
}
