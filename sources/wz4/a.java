package wz4;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import pe0.n0;

/* loaded from: classes7.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f418566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f418567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pe0.k f418568f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f418569g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, String str, pe0.k kVar, String str2) {
        super(1);
        this.f418566d = context;
        this.f418567e = str;
        this.f418568f = kVar;
        this.f418569g = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        ku0.c it = (ku0.c) obj;
        o.g(it, "it");
        int color = this.f418566d.getResources().getColor(R.color.a9e);
        WeImageView weImageView = it.f294053b;
        weImageView.setIconColor(color);
        ((qy2.g) ((n0) bv4.n0.c(n0.class))).aa(weImageView, this.f418567e, this.f418568f);
        it.f294054c.setText(this.f418569g);
        return f0.f319900a;
    }
}
