package g25;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;
import k43.y;
import kotlin.jvm.internal.o;
import ph5.d0;

/* loaded from: classes3.dex */
public final class g extends k43.k implements o43.b, u43.a {

    /* renamed from: d, reason: collision with root package name */
    public o43.a f235319d;

    /* renamed from: e, reason: collision with root package name */
    public final l43.f f235320e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f235320e = new l43.f();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        if (getIntent().getBooleanExtra("view_only", true)) {
            super.onBeforeFinish(intent);
            return;
        }
        Intent intent2 = new Intent(intent);
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = this.f235320e.iterator();
        while (it.hasNext()) {
            String strF = ((l43.k) it.next()).f();
            if (strF != null) {
                arrayList.add(strF);
            }
        }
        intent2.putExtra("remark_image_path", new ArrayList(arrayList));
        getActivity().setResult(-1, intent2);
        super.onBeforeFinish(intent2);
    }

    @Override // o43.b
    public boolean x(Intent intent, o43.a listener) {
        o.g(intent, "intent");
        o.g(listener, "listener");
        this.f235319d = listener;
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("remark_image_path");
        int intExtra = intent.getIntExtra("selected_item", 0);
        if (stringArrayListExtra == null) {
            return false;
        }
        int size = stringArrayListExtra.size();
        if (intExtra >= size) {
            intExtra = Math.max(size - 1, 0);
        }
        String str = stringArrayListExtra.get(intExtra);
        ArrayList arrayList = new ArrayList(d0.q(stringArrayListExtra, 10));
        for (String str2 : stringArrayListExtra) {
            o.d(str2);
            arrayList.add(new k(str2));
        }
        l43.f fVar = this.f235320e;
        fVar.addAll(arrayList);
        o.d(str);
        y yVar = (y) listener;
        yVar.N3(str);
        yVar.M3(fVar, true);
        yVar.L3(intExtra);
        return true;
    }
}
