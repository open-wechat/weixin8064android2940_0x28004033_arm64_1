package ls;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f299395d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f299396e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, e eVar, Bitmap bitmap) {
        super(0);
        this.f299395d = str;
        this.f299396e = bitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        oh5.g gVar = gs.e.f255544m;
        HashMap map = (HashMap) ((oh5.n) gs.e.f255544m).getValue();
        String str = this.f299395d;
        HashSet hashSet = (HashSet) map.get(str);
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
                    imageView.setImageBitmap(this.f299396e);
                    imageView.setBackgroundDrawable(null);
                }
            }
            if (hashSet.isEmpty()) {
                oh5.g gVar2 = gs.e.f255544m;
                ((HashMap) ((oh5.n) gs.e.f255544m).getValue()).remove(str);
            }
        }
        return f0.f319900a;
    }
}
