package r30;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import o30.w;
import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f341765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f341766e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, k kVar, Bitmap bitmap) {
        super(0);
        this.f341765d = str;
        this.f341766e = bitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        HashMap mapA = w.f316269m.a();
        String str = this.f341765d;
        HashSet hashSet = (HashSet) mapA.get(str);
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                o.f(next, "next(...)");
                ImageView imageView = (ImageView) ((zs4.c) next).get();
                if (imageView == null) {
                    it.remove();
                } else if (o.b(imageView.getTag(R.id.h9z), str)) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int i16 = layoutParams != null ? layoutParams.width : 0;
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    int i17 = layoutParams2 != null ? layoutParams2.height : 0;
                    imageView.setImageBitmap(this.f341766e);
                    imageView.setBackgroundDrawable(null);
                    Object tag = imageView.getTag(R.id.thl);
                    if (tag != null) {
                        View view = tag instanceof View ? (View) tag : null;
                        if (view != null) {
                            view.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
                        }
                    }
                    Object tag2 = imageView.getTag(R.id.thm);
                    if (tag2 != null) {
                        View view2 = tag2 instanceof View ? (View) tag2 : null;
                        if (view2 != null) {
                            view2.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
                        }
                    }
                }
            }
            if (hashSet.isEmpty()) {
                w.f316269m.a().remove(str);
            }
        }
        return f0.f319900a;
    }
}
