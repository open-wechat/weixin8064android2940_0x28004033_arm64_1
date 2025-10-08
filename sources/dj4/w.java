package dj4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes13.dex */
public class w extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f212023h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f212024i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f212025j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float[] f212026k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f212027l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c0 f212028m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(c0 c0Var, long j16, Boolean bool, View view, int i16, int i17, float[] fArr, int i18) {
        super(j16, bool);
        this.f212028m = c0Var;
        this.f212023h = view;
        this.f212024i = i16;
        this.f212025j = i17;
        this.f212026k = fArr;
        this.f212027l = i18;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        return Boolean.valueOf(this.f212028m.a(this.f212023h, this.f212024i, this.f212025j, this.f212026k, this.f212027l));
    }
}
