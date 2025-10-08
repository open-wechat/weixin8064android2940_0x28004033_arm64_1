package vi2;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.d5;

/* loaded from: classes2.dex */
public final class k0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f382291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f382292e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f382293f;

    public k0(u0 u0Var, String str, int i16) {
        this.f382291d = u0Var;
        this.f382292e = str;
        this.f382293f = i16;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
        u0 u0Var = this.f382291d;
        if (u0Var.U3()) {
            String strB = q52.v.f333301a.b(u0Var.getActivity(), String.valueOf(editable), this.f382292e);
            boolean z16 = true;
            if (strB.length() == 0) {
                d5 d5Var = u0Var.f382412x;
                if (d5Var != null) {
                    d5Var.dismiss();
                }
                u0Var.f382412x = null;
            } else {
                u0Var.b4(strB);
                z16 = false;
            }
            u0Var.f382408t = z16;
            int length = editable != null ? editable.length() : 0;
            if (length == 0) {
                ImageView imageView = u0Var.f382404p;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("shortTitleTipsIv");
                    throw null;
                }
                imageView.setVisibility(0);
            } else {
                ImageView imageView2 = u0Var.f382404p;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("shortTitleTipsIv");
                    throw null;
                }
                imageView2.setVisibility(8);
            }
            int i16 = this.f382293f;
            if (length / i16 >= 0.95d) {
                TextView textView = u0Var.f382403o;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("shortTitleCountTv");
                    throw null;
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(length);
                sb6.append('/');
                sb6.append(i16);
                textView.setText(sb6.toString());
                if (length > i16) {
                    TextView textView2 = u0Var.f382403o;
                    if (textView2 == null) {
                        kotlin.jvm.internal.o.o("shortTitleCountTv");
                        throw null;
                    }
                    textView2.setTextColor(u0Var.getResources().getColor(R.color.Red_100));
                    u0Var.f382408t = false;
                } else {
                    TextView textView3 = u0Var.f382403o;
                    if (textView3 == null) {
                        kotlin.jvm.internal.o.o("shortTitleCountTv");
                        throw null;
                    }
                    textView3.setTextColor(u0Var.getResources().getColor(R.color.FG_1));
                }
                TextView textView4 = u0Var.f382403o;
                if (textView4 == null) {
                    kotlin.jvm.internal.o.o("shortTitleCountTv");
                    throw null;
                }
                textView4.setVisibility(0);
            } else {
                TextView textView5 = u0Var.f382403o;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("shortTitleCountTv");
                    throw null;
                }
                textView5.setText("");
                TextView textView6 = u0Var.f382403o;
                if (textView6 == null) {
                    kotlin.jvm.internal.o.o("shortTitleCountTv");
                    throw null;
                }
                textView6.setVisibility(8);
            }
            u0Var.C3();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
