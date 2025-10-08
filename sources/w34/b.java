package w34;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import tw4.d5;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: a */
    public final d5 f388815a;

    /* renamed from: b */
    public final Context f388816b;

    /* renamed from: c */
    public final View f388817c;

    /* renamed from: d */
    public final View f388818d;

    /* renamed from: e */
    public final View f388819e;

    /* renamed from: f */
    public final View f388820f;

    public b(Context context) {
        new a(this);
        this.f388816b = context;
        com.tencent.mm.sdk.platformtools.j.d(context, 180.0f);
        d5 d5Var = new d5(((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.d4k, (ViewGroup) null), -1, -2);
        this.f388815a = d5Var;
        this.f388817c = d5Var.getContentView().findViewById(R.id.p6p);
        this.f388818d = d5Var.getContentView().findViewById(R.id.p6s);
        this.f388819e = d5Var.getContentView().findViewById(R.id.p6t);
        this.f388820f = d5Var.getContentView().findViewById(R.id.p6u);
    }
}
