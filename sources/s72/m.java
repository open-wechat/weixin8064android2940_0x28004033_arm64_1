package s72;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class m implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f353117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f353118b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f353119c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f353120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ us4.n f353121e;

    public m(ArrayList arrayList, ArrayList arrayList2, int i16, List list, us4.n nVar) {
        this.f353117a = arrayList;
        this.f353118b = arrayList2;
        this.f353119c = i16;
        this.f353120d = list;
        this.f353121e = nVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ArrayList arrayList = this.f353117a;
            ArrayList arrayList2 = this.f353118b;
            int i16 = this.f353119c;
            List list = this.f353120d;
            us4.n nVar2 = this.f353121e;
            synchronized (arrayList) {
                int i17 = xi0.i.f423960a;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i17, i17, true);
                kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                arrayList.add(bitmapCreateScaledBitmap);
                arrayList2.add(Integer.valueOf(i16));
                if (arrayList.size() == list.size()) {
                    nVar2.a(new oh5.l(arrayList, arrayList2));
                }
            }
        }
    }
}
