package tj2;

import android.app.Activity;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.k1;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class d implements k1 {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f364994d;

    /* renamed from: e, reason: collision with root package name */
    public MMEditText f364995e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f364996f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f364997g;

    /* renamed from: h, reason: collision with root package name */
    public int f364998h;

    /* renamed from: i, reason: collision with root package name */
    public final int f364999i;

    public d(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f364994d = activity;
        this.f364999i = 3000;
    }

    public final void a() {
        Activity context = this.f364994d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        l lVar = (l) zVar.a((AppCompatActivity) context).a(l.class);
        d dVar = lVar.f365023i;
        if (!(dVar != null && dVar.f364997g)) {
            lVar.D3().setEnabled(false);
        } else if (lVar.f365022h != null) {
            lVar.D3().setEnabled(true);
        } else {
            lVar.D3().setEnabled(false);
        }
    }

    public final MMEditText b() {
        MMEditText mMEditText = this.f364995e;
        if (mMEditText != null) {
            return mMEditText;
        }
        kotlin.jvm.internal.o.o("descTv");
        throw null;
    }

    public final TextView c() {
        TextView textView = this.f364996f;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("textCountTv");
        throw null;
    }
}
