package vo3;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.f0;
import ph5.n0;
import qo3.g;
import qo3.n;
import wq4.t30;
import wq4.u30;
import wq4.v30;

/* loaded from: classes4.dex */
public final class a extends UIComponent {

    /* renamed from: d */
    public final String f385278d;

    /* renamed from: e */
    public final u30 f385279e;

    /* renamed from: f */
    public final HashMap f385280f;

    /* renamed from: g */
    public final HashMap f385281g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f385278d = "MicroMsg.SecData.SecDataUIC";
        this.f385279e = new u30();
        this.f385280f = new HashMap();
        this.f385281g = new HashMap();
    }

    public final n B3(int i16) {
        Object obj = this.f385281g.get(Integer.valueOf(i16));
        if (obj instanceof n) {
            return (n) obj;
        }
        return null;
    }

    public final f C3(int i16, int i17, Class clazz) {
        t30 t30Var;
        LinkedList linkedList;
        Object next;
        o.g(clazz, "clazz");
        LinkedList linkedList2 = this.f385279e.f411272d;
        if (!(linkedList2.size() > i16)) {
            linkedList2 = null;
        }
        if (linkedList2 != null && (t30Var = (t30) linkedList2.get(i16)) != null && (linkedList = t30Var.f410437i) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((v30) next).f412202d == i17) {
                    break;
                }
            }
            v30 v30Var = (v30) next;
            if (v30Var != null) {
                f fVar = (f) clazz.newInstance();
                fVar.parseFrom(v30Var.f412203e.g());
                return fVar;
            }
        }
        return null;
    }

    public final qo3.o D3(int i16) {
        return (qo3.o) this.f385280f.get(Integer.valueOf(i16));
    }

    public final void E3(Intent intent) {
        f0 f0Var;
        this.f385280f.clear();
        this.f385281g.clear();
        u30 u30Var = this.f385279e;
        u30Var.f411272d.clear();
        try {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ReportKey.CommonReportObjKey");
            if (byteArrayExtra != null) {
                u30Var.parseFrom(byteArrayExtra);
            }
        } catch (Exception unused) {
        }
        t30 t30Var = new t30();
        t30Var.f410432d = getActivity().getClass().getSimpleName();
        t30Var.f410434f = kc.c();
        LinkedList List = u30Var.f411272d;
        o.f(List, "List");
        t30 t30Var2 = (t30) n0.X(List);
        String str = this.f385278d;
        if (t30Var2 != null) {
            t30Var.f410433e = t30Var2.f410433e;
            t30Var.f410435g = t30Var2.f410435g;
            t30Var.f410436h = 0;
            m2.j(str, "fromPage:" + t30Var2.f410432d + " contextId:" + t30Var2.f410433e + " currentPage:" + t30Var.f410432d, null);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            t30Var.f410433e = UUID.randomUUID().toString();
            t30Var.f410435g = 0;
            t30Var.f410436h = 1;
            m2.j(str, "firstPage:" + t30Var.f410432d + " contextId:" + t30Var.f410433e, null);
        }
        u30Var.f411272d.addFirst(t30Var);
        if (u30Var.f411272d.size() > 5) {
            u30Var.f411272d.removeLast();
        }
    }

    public final void F3(n secData) {
        o.g(secData, "secData");
        this.f385281g.put(Integer.valueOf(((g) secData).f338441a), secData);
    }

    public final void G3(qo3.o secData) {
        o.g(secData, "secData");
        this.f385280f.put(Integer.valueOf(secData.getType()), secData);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        E3(getIntent());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        m2.j(this.f385278d, "onNewIntent " + intent, null);
        if (intent != null) {
            if (!intent.getBooleanExtra("ReportKey.CommonReportNewIntentClearKey", false)) {
                intent = null;
            }
            if (intent != null) {
                E3(intent);
                return;
            }
        }
        Intent intent2 = getIntent();
        Intent intent3 = intent2.getBooleanExtra("ReportKey.CommonReportNewIntentClearKey", false) ? intent2 : null;
        if (intent3 != null) {
            E3(intent3);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
        u30 u30Var;
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        String str = this.f385278d;
        try {
            HashSet hashSet = new HashSet();
            HashMap map = this.f385280f;
            Collection collectionValues = map.values();
            o.f(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                u30Var = this.f385279e;
                if (!zHasNext) {
                    break;
                }
                qo3.o oVar = (qo3.o) it.next();
                if (oVar.b(intent)) {
                    v30 v30Var = new v30();
                    v30Var.f412202d = oVar.getType();
                    v30Var.f412203e = new com.tencent.mm.protobuf.g(oVar.c().toByteArray());
                    LinkedList List = u30Var.f411272d;
                    o.f(List, "List");
                    t30 t30Var = (t30) n0.X(List);
                    if (t30Var != null && (linkedList3 = t30Var.f410437i) != null) {
                        linkedList3.add(v30Var);
                    }
                    if (!oVar.a()) {
                        hashSet.add(Integer.valueOf(oVar.getType()));
                    }
                }
            }
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                map.remove(Integer.valueOf(((Number) it5.next()).intValue()));
            }
            byte[] byteArray = u30Var.toByteArray();
            StringBuilder sb6 = new StringBuilder();
            sb6.append("onStartActivityForResult SubObjList.size:");
            LinkedList List2 = u30Var.f411272d;
            o.f(List2, "List");
            t30 t30Var2 = (t30) n0.X(List2);
            sb6.append((t30Var2 == null || (linkedList2 = t30Var2.f410437i) == null) ? null : Integer.valueOf(linkedList2.size()));
            sb6.append(", requestCode:");
            sb6.append(i16);
            sb6.append(" options:");
            sb6.append(bundle);
            sb6.append(" byteSize:");
            sb6.append(byteArray.length);
            m2.j(str, sb6.toString(), null);
            if (byteArray.length > 262144) {
                int length = byteArray.length;
                LinkedList List3 = u30Var.f411272d;
                o.f(List3, "List");
                t30 t30Var3 = (t30) n0.X(List3);
                if (t30Var3 != null) {
                    List3.clear();
                    List3.add(t30Var3);
                }
                byteArray = u30Var.toByteArray();
                m2.j(str, "data size large than 256KB origin:" + x8.f0(length, 2.0d) + " current:" + x8.f0(byteArray.length, 2.0d), null);
            }
            if (byteArray.length >= 262144) {
                m2.s(str, "data size two large", null);
            } else if (intent != null) {
                intent.putExtra("ReportKey.CommonReportObjKey", byteArray);
            }
            LinkedList List4 = u30Var.f411272d;
            o.f(List4, "List");
            t30 t30Var4 = (t30) n0.X(List4);
            if (t30Var4 == null || (linkedList = t30Var4.f410437i) == null) {
                return;
            }
            linkedList.clear();
        } catch (Exception unused) {
        }
    }
}
