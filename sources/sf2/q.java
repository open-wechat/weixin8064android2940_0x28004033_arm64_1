package sf2;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class q extends c75.w implements com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f355526d;

    /* renamed from: e, reason: collision with root package name */
    public int f355527e;

    /* renamed from: f, reason: collision with root package name */
    public int f355528f;

    /* renamed from: g, reason: collision with root package name */
    public Object f355529g;

    /* renamed from: h, reason: collision with root package name */
    public int f355530h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f355531i;

    public q(CharSequence tipStr, int i16, int i17, Object obj, int i18, kotlin.jvm.internal.i iVar) throws Resources.NotFoundException {
        if ((i18 & 1) != 0) {
            tipStr = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f8x);
            kotlin.jvm.internal.o.f(tipStr, "getString(...)");
        }
        i16 = (i18 & 2) != 0 ? 0 : i16;
        i17 = (i18 & 4) != 0 ? 0 : i17;
        obj = (i18 & 8) != 0 ? null : obj;
        kotlin.jvm.internal.o.g(tipStr, "tipStr");
        this.f355526d = tipStr;
        this.f355527e = i16;
        this.f355528f = i17;
        this.f355529g = obj;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return -1;
    }
}
