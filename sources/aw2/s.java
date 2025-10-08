package aw2;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public class s implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f10128a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10129b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10130c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10131d;

    public s(y yVar, ImageView imageView, int i16, int i17, int i18) {
        this.f10128a = imageView;
        this.f10129b = i16;
        this.f10130c = i17;
        this.f10131d = i18;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        x3.h(new r(this, bitmap));
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}
