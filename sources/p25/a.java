package p25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f323963d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f323964e;

    public a(AppCompatActivity activity) {
        o.g(activity, "activity");
        this.f323963d = activity;
        this.f323964e = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f0  */
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kotlinx.coroutines.flow.j a(us4.i r23, qb3.c r24) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p25.a.a(us4.i, qb3.c):kotlinx.coroutines.flow.j");
    }

    @Override // qb3.f
    public int getPriority() {
        return 1;
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayList = this.f323964e;
        arrayList.clear();
        List listO1 = x8.O1(this.f323963d.getIntent().getStringExtra("custom_contact"), ",");
        if (listO1 != null) {
            Iterator it = listO1.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        }
    }
}
