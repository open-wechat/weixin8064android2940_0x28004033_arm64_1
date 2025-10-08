package qu3;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public class e2 {

    /* renamed from: a */
    public final Context f340292a;

    /* renamed from: b */
    public final RoundedCornerFrameLayout f340293b;

    /* renamed from: c */
    public final ImageView f340294c;

    /* renamed from: d */
    public final ImageView f340295d;

    /* renamed from: e */
    public final TextView f340296e;

    /* renamed from: f */
    public uq3.y0 f340297f;

    /* renamed from: g */
    public final au3.n f340298g;

    /* renamed from: h */
    public SnsInfo f340299h;

    public e2(Context context, int i16, mt3.a1 a1Var, RoundedCornerFrameLayout roundedCornerFrameLayout, au3.l lVar) {
        d2 d2Var = new d2(this);
        this.f340292a = context;
        this.f340293b = roundedCornerFrameLayout;
        this.f340294c = (ImageView) roundedCornerFrameLayout.findViewById(R.id.n5w);
        this.f340295d = (ImageView) roundedCornerFrameLayout.findViewById(R.id.n5y);
        this.f340296e = (TextView) roundedCornerFrameLayout.findViewById(R.id.n5z);
        roundedCornerFrameLayout.setOnClickListener(d2Var);
        this.f340298g = new au3.n(context, i16, a1Var, null, lVar);
    }
}
