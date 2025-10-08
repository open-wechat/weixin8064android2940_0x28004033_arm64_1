package f25;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k43.k;
import k43.y;
import kotlin.jvm.internal.o;
import l43.f;
import l43.t;
import vz1.d2;
import vz1.g4;
import vz1.o1;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes3.dex */
public final class b extends k implements o43.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public final List K3(tl0 tl0Var, String str) {
        List listK3;
        if ((tl0Var != null ? tl0Var.f410838f : null) != null) {
            Iterator it = tl0Var.f410838f.iterator();
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                if (o.b(zk0Var.T, str)) {
                    return tl0Var.f410838f;
                }
                if (o1.c0(zk0Var.I) && (listK3 = K3(zk0Var.f416102p2, str)) != null) {
                    return listK3;
                }
            }
        }
        return null;
    }

    @Override // o43.b
    public boolean x(Intent intent, o43.a listener) {
        o.g(intent, "intent");
        o.g(listener, "listener");
        long longExtra = intent.getLongExtra("key_detail_info_id", -1L);
        String stringExtra = intent.getStringExtra("key_detail_data_id");
        if (stringExtra == null) {
            m2.j(d05.o.TAG, "data id none", null);
        }
        boolean booleanExtra = intent.getBooleanExtra("fav_open_from_wnnote", false);
        String stringExtra2 = intent.getStringExtra("fav_note_xml");
        new ArrayList();
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().v(longExtra);
        Object[] objArr = new Object[2];
        objArr[0] = Long.valueOf(longExtra);
        objArr[1] = Boolean.valueOf(d2VarV != null);
        m2.j(d05.o.TAG, "show one fav info, local id is %d, get from db ok ? %B", objArr);
        if (booleanExtra && !x8.K0(stringExtra2)) {
            d2VarV = o1.A(stringExtra2, 18);
        }
        List<zk0> listK3 = K3(d2VarV.field_favProto, stringExtra);
        if (listK3 == null) {
            listK3 = d2VarV.field_favProto.f410838f;
        }
        if (listK3 == null || listK3.isEmpty()) {
            m2.j(d05.o.TAG, "data list in layer null", null);
            return false;
        }
        f fVar = new f();
        String id6 = "";
        int size = 0;
        for (zk0 zk0Var : listK3) {
            c cVar = new c(zk0Var);
            if (cVar.getType() != t.f295716d) {
                fVar.add(cVar);
            }
            if (stringExtra != null && o.b(stringExtra, zk0Var.T)) {
                size = fVar.size() - 1;
                id6 = cVar.getId();
            }
        }
        y yVar = (y) listener;
        yVar.N3(id6);
        yVar.M3(fVar, false);
        yVar.L3(size);
        return true;
    }
}
