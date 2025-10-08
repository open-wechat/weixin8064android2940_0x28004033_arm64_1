package ib2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f269164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ImageView imageView) {
        super(1);
        this.f269164d = imageView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.f269164d.setImageDrawable(new BitmapDrawable(a3.f181960a.getResources(), bitmap));
        }
        return f0.f319900a;
    }
}
