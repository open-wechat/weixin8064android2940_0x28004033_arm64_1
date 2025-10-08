package kq3;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f293623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f293624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f293625f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f293626g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f293627h;

    public a(ImageView imageView, String str, int i16, String str2, int i17) {
        this.f293623d = imageView;
        this.f293624e = str;
        this.f293625f = i16;
        this.f293626g = str2;
        this.f293627h = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView = this.f293623d;
        Drawable drawable = imageView.getDrawable();
        String str = this.f293624e;
        d dVar = (drawable == null || !(drawable instanceof d)) ? new d(imageView, str, this.f293625f) : (d) drawable;
        String str2 = dVar.f293634e;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f293626g;
        if (str2.equals(str3)) {
            m2.j("MicroMsg.ShakeAvatarDrawable", "same: %s", str3);
        } else {
            m2.j("MicroMsg.ShakeAvatarDrawable", "not same refresh :%s, old: %s", str3, dVar.f293634e);
            imageView.setImageDrawable(null);
            dVar.f293633d = this.f293627h;
            dVar.f293634e = str3;
            dVar.f293635f = str;
        }
        imageView.setImageDrawable(dVar);
    }
}
