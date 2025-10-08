package ca1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class n1 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f21192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f21193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SpannableString f21194f;

    public n1(o1 o1Var, WeakReference weakReference, WeakReference weakReference2, SpannableString spannableString) {
        this.f21192d = weakReference;
        this.f21193e = weakReference2;
        this.f21194f = spannableString;
    }

    @Override // wt0.u
    public void b() {
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return o1.class.getSimpleName();
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        NeatTextView neatTextView = (NeatTextView) this.f21192d.get();
        Context context = (Context) this.f21193e.get();
        if (context == null || neatTextView == null) {
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, zc1.m0.a(16), zc1.m0.a(16));
        pe1.b bVar = new pe1.b(bitmapDrawable, 1);
        SpannableString spannableString = new SpannableString("@ ");
        spannableString.setSpan(bVar, 0, 1, 33);
        neatTextView.b(TextUtils.concat(spannableString, this.f21194f));
        neatTextView.invalidate();
    }
}
