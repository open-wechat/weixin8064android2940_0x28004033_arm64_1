package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class l {

    /* renamed from: a */
    public final h f5045a;

    /* renamed from: b */
    public final int f5046b;

    public l(Context context) {
        int iW = m.w(context, 0);
        this.f5045a = new h(new ContextThemeWrapper(context, m.w(context, iW)));
        this.f5046b = iW;
    }

    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    public m a() {
        k kVar;
        ListAdapter jVar;
        boolean z16;
        ?? r152;
        h hVar = this.f5045a;
        m mVar = new m(hVar.f4981a, this.f5046b);
        k kVar2 = mVar.f5048f;
        View view = hVar.f4985e;
        if (view != null) {
            kVar2.C = view;
        } else {
            CharSequence charSequence = hVar.f4984d;
            if (charSequence != null) {
                kVar2.f5015e = charSequence;
                TextView textView = kVar2.A;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = hVar.f4983c;
            if (drawable != null) {
                kVar2.f5035y = drawable;
                kVar2.f5034x = 0;
                ImageView imageView = kVar2.f5036z;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    kVar2.f5036z.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = hVar.f4986f;
        if (charSequence2 != null) {
            kVar2.f5016f = charSequence2;
            TextView textView2 = kVar2.B;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = hVar.f4987g;
        if (charSequence3 != null) {
            kVar2.d(-1, charSequence3, hVar.f4988h, null, null);
        }
        CharSequence charSequence4 = hVar.f4989i;
        if (charSequence4 != null) {
            kVar2.d(-2, charSequence4, hVar.f4990j, null, null);
        }
        if (hVar.f4993m == null && hVar.f4994n == null) {
            r152 = 0;
            kVar = kVar2;
        } else {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) hVar.f4982b.inflate(kVar2.G, (ViewGroup) null);
            if (hVar.f4998r) {
                z16 = false;
                kVar = kVar2;
                jVar = new e(hVar, hVar.f4981a, kVar2.H, R.id.text1, hVar.f4993m, alertController$RecycleListView);
            } else {
                boolean z17 = false;
                kVar = kVar2;
                int i16 = hVar.f4999s ? kVar.I : kVar.f5010J;
                jVar = hVar.f4994n;
                z16 = z17;
                if (jVar == null) {
                    jVar = new j(hVar.f4981a, i16, R.id.text1, hVar.f4993m);
                    z16 = z17;
                }
            }
            kVar.D = jVar;
            kVar.E = hVar.f5000t;
            if (hVar.f4995o != null) {
                alertController$RecycleListView.setOnItemClickListener(new f(hVar, kVar));
            } else if (hVar.f5001u != null) {
                alertController$RecycleListView.setOnItemClickListener(new g(hVar, alertController$RecycleListView, kVar));
            }
            if (hVar.f4999s) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (hVar.f4998r) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            kVar.f5017g = alertController$RecycleListView;
            r152 = z16;
        }
        View view2 = hVar.f4996p;
        if (view2 != null) {
            kVar.f5018h = view2;
            kVar.f5019i = r152;
            kVar.f5020j = r152;
        }
        mVar.setCancelable(hVar.f4991k);
        if (hVar.f4991k) {
            mVar.setCanceledOnTouchOutside(true);
        }
        mVar.setOnCancelListener(null);
        mVar.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = hVar.f4992l;
        if (onKeyListener != null) {
            mVar.setOnKeyListener(onKeyListener);
        }
        return mVar;
    }
}
