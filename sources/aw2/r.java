package aw2;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f10126d;

    /* renamed from: e */
    public final /* synthetic */ s f10127e;

    public r(s sVar, Bitmap bitmap) {
        this.f10127e = sVar;
        this.f10126d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f10127e;
        sVar.f10128a.setImageBitmap(this.f10126d);
        ViewGroup.LayoutParams layoutParams = sVar.f10128a.getLayoutParams();
        int i16 = sVar.f10131d;
        layoutParams.width = i16;
        layoutParams.height = (int) ((sVar.f10129b / sVar.f10130c) * i16);
        sVar.f10128a.setLayoutParams(layoutParams);
        sVar.f10128a.setScaleType(ImageView.ScaleType.FIT_XY);
    }
}
