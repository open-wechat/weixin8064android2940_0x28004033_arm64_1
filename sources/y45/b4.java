package y45;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public class b4 {

    /* renamed from: c */
    public c4 f429782c;

    /* renamed from: d */
    public final Context f429783d;

    /* renamed from: e */
    public CharSequence f429784e;

    /* renamed from: f */
    public CharSequence f429785f;

    /* renamed from: g */
    public int f429786g;

    /* renamed from: h */
    public int f429787h;

    /* renamed from: j */
    public com.tencent.mm.ui.widget.snackbar.h f429789j;

    /* renamed from: a */
    public final z3 f429780a = new z3();

    /* renamed from: b */
    public int f429781b = 3;

    /* renamed from: i */
    public int f429788i = 2000;

    /* renamed from: k */
    public int f429790k = 0;

    /* renamed from: l */
    public boolean f429791l = false;

    public b4(Context context) {
        this.f429783d = context;
    }

    public b4 a(CharSequence charSequence) {
        this.f429780a.f429975a = charSequence;
        if (!TextUtils.isEmpty(charSequence)) {
            this.f429790k |= 4;
        } else {
            this.f429790k &= -5;
        }
        return this;
    }

    public b4 b(boolean z16) {
        if (z16) {
            this.f429790k |= 8;
        } else {
            this.f429790k &= -9;
        }
        return this;
    }

    public b4 c(int i16) {
        this.f429786g = i16;
        if (i16 > 0) {
            this.f429790k |= 2;
        } else {
            this.f429790k &= -3;
        }
        return this;
    }

    public b4 d(boolean z16) {
        if (z16) {
            this.f429790k |= 16;
        } else {
            this.f429790k &= -17;
        }
        return this;
    }

    public c4 e() {
        Context context = this.f429783d;
        if (!(context instanceof Activity)) {
            return null;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return null;
        }
        if (this.f429782c == null) {
            c4 c4Var = new c4(context, R.style.n3, this.f429790k);
            this.f429782c = c4Var;
            f();
            this.f429782c = c4Var;
        }
        this.f429782c.show();
        if (!((this.f429782c.f429809o & 16) != 0)) {
            new Handler().postDelayed(new a4(this), this.f429788i);
        }
        return this.f429782c;
    }

    public c4 f() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        c4 c4Var = this.f429782c;
        if (c4Var != null) {
            c4Var.f429809o = this.f429790k;
            CharSequence charSequence = this.f429784e;
            if (this.f429791l) {
                c4Var.d(c4Var.f429802e, charSequence, false);
            } else if (!TextUtils.isEmpty(charSequence) && (textView3 = c4Var.f429802e) != null) {
                textView3.setText(charSequence);
            }
            int i16 = this.f429781b;
            TextView textView4 = c4Var.f429802e;
            if (textView4 != null && i16 > 0) {
                textView4.setMaxLines(i16);
            }
            CharSequence charSequence2 = this.f429785f;
            if (charSequence2 != null && charSequence2.length() > 0) {
                CharSequence charSequence3 = this.f429785f;
                if (this.f429791l) {
                    c4Var.d(c4Var.f429803f, charSequence3, true);
                } else if (!TextUtils.isEmpty(charSequence3) && (textView2 = c4Var.f429803f) != null) {
                    textView2.setVisibility(0);
                    c4Var.f429803f.setText(charSequence3);
                }
            }
            int i17 = this.f429786g;
            WeImageView weImageView = c4Var.f429805h;
            if (weImageView != null) {
                weImageView.setImageResource(i17);
            }
            c4Var.setCanceledOnTouchOutside(false);
            c4Var.f429801d = this;
            z3 z3Var = this.f429780a;
            if (z3Var != null) {
                CharSequence charSequence4 = z3Var.f429975a;
                if (!TextUtils.isEmpty(charSequence4)) {
                    if (((c4Var.f429809o & 4) != 0) && (textView = c4Var.f429804g) != null) {
                        textView.setText(charSequence4);
                    }
                }
                com.tencent.mm.ui.widget.snackbar.g gVar = z3Var.f429976b;
                ViewGroup viewGroup = c4Var.f429808n;
                if (viewGroup != null) {
                    viewGroup.setOnClickListener(new y3(c4Var, gVar));
                }
            }
            com.tencent.mm.ui.widget.snackbar.h hVar = this.f429789j;
            if (hVar != null) {
                c4Var.f429813s = hVar;
            }
            c4Var.f429811q = this.f429787h;
            c4Var.g();
            c4Var.e();
            if (!((c4Var.f429809o & 2) != 0)) {
                c4Var.b(c4Var.f429802e);
                c4Var.b(c4Var.f429803f);
            }
            if (!((this.f429782c.f429809o & 16) != 0)) {
                new Handler().postDelayed(new a4(this), this.f429788i);
            }
        }
        return c4Var;
    }
}
