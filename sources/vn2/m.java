package vn2;

import android.graphics.Bitmap;
import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritAnounceView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class m implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ LivePkCritAnounceView f385055a;

    /* renamed from: b */
    public final /* synthetic */ TextView f385056b;

    /* renamed from: c */
    public final /* synthetic */ SpannableString f385057c;

    /* renamed from: d */
    public final /* synthetic */ int f385058d;

    /* renamed from: e */
    public final /* synthetic */ int f385059e;

    public m(LivePkCritAnounceView livePkCritAnounceView, TextView textView, SpannableString spannableString, int i16, int i17) {
        this.f385055a = livePkCritAnounceView;
        this.f385056b = textView;
        this.f385057c = spannableString;
        this.f385058d = i16;
        this.f385059e = i17;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new l(this.f385056b, bitmap, this.f385055a, this.f385057c, this.f385058d, this.f385059e));
        } else {
            m2.j(this.f385055a.f123959d, "resource is null!", null);
        }
    }
}
