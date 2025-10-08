package tm4;

import ah0.v;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.ui.component.UIComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes9.dex */
public class p extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f365918d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f365919e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f365920f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f365918d = new HashMap();
        this.f365919e = new HashMap();
        this.f365920f = new HashMap();
    }

    public static /* synthetic */ void F3(p pVar, n nVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerReport");
        }
        if ((i16 & 2) != 0) {
            str = "";
        }
        pVar.E3(nVar, str);
    }

    public final void B3(String key, um4.a options) {
        de5.b bVar;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(options, "options");
        HashMap map = this.f365919e;
        um4.a aVar = (um4.a) map.get(key);
        if (aVar != null) {
            WeakReference weakReference = (WeakReference) this.f365920f.get(aVar.f374394e.toString());
            if (weakReference != null && (bVar = (de5.b) weakReference.get()) != null) {
                bVar.c(false);
            }
        }
        map.put(key, options);
    }

    public final void C3(n reportEvent, um4.a options) {
        kotlin.jvm.internal.o.g(reportEvent, "reportEvent");
        kotlin.jvm.internal.o.g(options, "options");
        HashMap map = this.f365918d;
        ArrayList arrayList = (ArrayList) map.get(reportEvent);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(reportEvent, arrayList);
        }
        arrayList.add(options);
    }

    public final void D3(String key) {
        de5.b bVar;
        kotlin.jvm.internal.o.g(key, "key");
        WeakReference weakReference = (WeakReference) this.f365920f.remove(key);
        if (weakReference == null || (bVar = (de5.b) weakReference.get()) == null) {
            return;
        }
        bVar.c(false);
    }

    public final void E3(n event, String str) {
        kotlin.jvm.internal.o.g(event, "event");
        switch (event.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                ArrayList arrayList = (ArrayList) this.f365918d.get(event);
                if (arrayList != null) {
                    v.a0(arrayList, new o(event, this));
                    break;
                }
                break;
            case 6:
                if (str != null) {
                    HashMap map = this.f365919e;
                    um4.a aVar = (um4.a) map.get(str);
                    if (aVar != null) {
                        ((hc0.i) ((jc0.i) n0.c(jc0.i.class))).aa(aVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        F3(this, n.f365912d, null, 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        HashMap map = this.f365920f;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            de5.b bVar = (de5.b) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (bVar != null) {
                bVar.c(false);
            }
        }
        map.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        HashMap map = this.f365920f;
        for (Map.Entry entry : map.entrySet()) {
            Objects.toString(((WeakReference) entry.getValue()).get());
            de5.b bVar = (de5.b) ((WeakReference) entry.getValue()).get();
            if (bVar != null) {
                bVar.c(false);
            }
        }
        map.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        F3(this, n.f365914f, null, 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        F3(this, n.f365913e, null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f365918d = new HashMap();
        this.f365919e = new HashMap();
        this.f365920f = new HashMap();
    }
}
