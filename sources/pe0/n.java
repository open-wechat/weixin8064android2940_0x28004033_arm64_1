package pe0;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f326725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f326726e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, o oVar, Bitmap bitmap) {
        super(0);
        this.f326725d = str;
        this.f326726e = bitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        n0.O0.getClass();
        HashMap map = (HashMap) ((oh5.n) m0.f326724b).getValue();
        String str = this.f326725d;
        HashSet hashSet = (HashSet) map.get(str);
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                ImageView imageView = (ImageView) ((zs4.c) next).get();
                if (imageView == null) {
                    it.remove();
                } else if (kotlin.jvm.internal.o.b(imageView.getTag(R.id.h9z), str)) {
                    imageView.setImageBitmap(this.f326726e);
                }
            }
            if (hashSet.isEmpty()) {
                n0.O0.getClass();
                ((HashMap) ((oh5.n) m0.f326724b).getValue()).remove(str);
            }
        }
        return oh5.f0.f319900a;
    }
}
