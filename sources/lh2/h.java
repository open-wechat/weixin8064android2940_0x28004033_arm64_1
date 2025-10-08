package lh2;

import android.content.Context;
import android.text.TextUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.pv3;

/* loaded from: classes9.dex */
public final class h extends BaseAdapter {

    /* renamed from: d */
    public final Context f298139d;

    /* renamed from: e */
    public rw4.g f298140e;

    /* renamed from: f */
    public rw4.e f298141f;

    /* renamed from: g */
    public final /* synthetic */ NearbyPersonV1UIC f298142g;

    public h(NearbyPersonV1UIC nearbyPersonV1UIC, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f298142g = nearbyPersonV1UIC;
        this.f298139d = context;
        this.f298140e = new rw4.g(15, d.f298129a);
    }

    public final void a(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("NearbyPersonUIC", "setImgBmp url is empty", null);
            return;
        }
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        wu0.f fVar = new wu0.f();
        fVar.f417286g = py2.a.a();
        fVar.f417281b = true;
        fVar.f417298s = true;
        vu0.a.b().h(str, imageView, fVar.a());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f298142g.f115161p.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (pv3) ((LinkedList) this.f298142g.f115161p).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:442:0x036e  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r28, android.view.View r29, android.view.ViewGroup r30) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lh2.h.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
