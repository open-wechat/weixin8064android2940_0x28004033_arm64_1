package rd1;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.AppBrandActionBarCustomImageView;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f344396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f344397e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f344398f;

    public d(b bVar, Bitmap bitmap, View.OnClickListener onClickListener) {
        this.f344398f = bVar;
        this.f344396d = bitmap;
        this.f344397e = onClickListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f344398f;
        if (bVar.getParent() == null) {
            return;
        }
        if (bVar.G == null) {
            ViewStub viewStub = (ViewStub) bVar.findViewById(R.id.f40634cp1);
            if (viewStub == null) {
                return;
            } else {
                bVar.G = (AppBrandActionBarCustomImageView) viewStub.inflate();
            }
        }
        bVar.G.setVisibility(0);
        bVar.G.setImageBitmap(this.f344396d);
        bVar.G.setClickable(true);
        bVar.G.setOnClickListener(this.f344397e);
    }
}
