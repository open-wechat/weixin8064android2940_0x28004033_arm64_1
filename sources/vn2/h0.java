package vn2;

import android.graphics.Bitmap;
import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class h0 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ LivePkCritDoingView f385036a;

    /* renamed from: b */
    public final /* synthetic */ SpannableString f385037b;

    /* renamed from: c */
    public final /* synthetic */ int f385038c;

    /* renamed from: d */
    public final /* synthetic */ int f385039d;

    /* renamed from: e */
    public final /* synthetic */ TextView f385040e;

    public h0(LivePkCritDoingView livePkCritDoingView, SpannableString spannableString, int i16, int i17, TextView textView) {
        this.f385036a = livePkCritDoingView;
        this.f385037b = spannableString;
        this.f385038c = i16;
        this.f385039d = i17;
        this.f385040e = textView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new g0(this.f385036a, bitmap, this.f385037b, this.f385038c, this.f385039d, this.f385040e));
        } else {
            m2.j(this.f385036a.f123981d, "onBindComboLiveRewardMsg resource is null!", null);
        }
    }
}
