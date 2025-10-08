package ta0;

import android.graphics.Bitmap;
import android.view.View;
import wq4.th4;

/* loaded from: classes4.dex */
public final class u implements qa0.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f362792a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ th4 f362793b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f362794c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f362795d;

    public u(w wVar, th4 th4Var, String str, View view) {
        this.f362792a = wVar;
        this.f362793b = th4Var;
        this.f362794c = str;
        this.f362795d = view;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        if (!z16 || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f362792a.da(this.f362793b, this.f362794c, this.f362795d, bitmap);
    }
}
