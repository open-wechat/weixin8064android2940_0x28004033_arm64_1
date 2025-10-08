package ly4;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.a3;
import s83.i;

/* loaded from: classes6.dex */
public class a extends i {

    /* renamed from: q, reason: collision with root package name */
    public boolean f301415q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f301416r;

    /* renamed from: s, reason: collision with root package name */
    public String f301417s;

    public a(Activity activity) {
        super(activity);
        this.f301415q = false;
        this.f301416r = false;
    }

    @Override // s83.i, s83.c
    public Bitmap getBitmap() {
        if (s93.a.f354095a.a(4)) {
            return null;
        }
        if (!this.f301415q) {
            if (this.f301416r) {
                return super.getBitmap();
            }
            return null;
        }
        return s93.b.f354099a.a(a3.f181960a.getExternalCacheDir().getAbsolutePath() + "//" + this.f301417s, null);
    }

    @Override // s83.i, s83.c
    public View getContentView() {
        View contentView = super.getContentView();
        if (contentView != null) {
            return contentView;
        }
        ViewGroup viewGroupA = a();
        int width = 1;
        View view = null;
        int height = 1;
        for (int i16 = 0; i16 < viewGroupA.getChildCount(); i16++) {
            View childAt = viewGroupA.getChildAt(i16);
            if (childAt != null && childAt.getHeight() * childAt.getWidth() > width * height) {
                width = childAt.getWidth();
                height = childAt.getHeight();
                view = childAt;
            }
        }
        return view;
    }

    @Override // s83.i, s83.c
    public View getMaskView() {
        ViewGroup viewGroupA = a();
        int width = 1;
        View view = null;
        int height = 1;
        for (int i16 = 0; i16 < viewGroupA.getChildCount(); i16++) {
            View childAt = viewGroupA.getChildAt(i16);
            if (childAt != null && childAt.getHeight() * childAt.getWidth() > width * height) {
                width = childAt.getWidth();
                height = childAt.getHeight();
                view = childAt;
            }
        }
        return view;
    }
}
