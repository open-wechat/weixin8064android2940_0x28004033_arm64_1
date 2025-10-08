package px4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import iw.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.s1;
import nt0.x1;
import p53.u0;
import ph5.d0;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class f {

    /* renamed from: a */
    public static final f f331801a = new f();

    public final Intent a(qx4.c exporter) {
        o.g(exporter, "exporter");
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setType("*/*");
        intent.putStringArrayListExtra("android.intent.extra.TEXT_LIST", exporter.a());
        intent.putExtra("android.intent.extra.SUBJECT", exporter.f340889k);
        String strA = exporter.f340888j;
        if (strA == null) {
            exporter.a();
            ArrayList arrayList = exporter.f340887i;
            ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((qx4.b) it.next()).f340876a);
            }
            strA = f2.a(arrayList2, "\n\n");
            exporter.f340888j = strA;
        }
        intent.putExtra("android.intent.extra.TEXT", strA);
        List listD = exporter.d();
        ArrayList arrayList3 = new ArrayList(d0.q(listD, 10));
        Iterator it5 = ((ArrayList) listD).iterator();
        while (it5.hasNext()) {
            Uri uri = ((qx4.a) it5.next()).f340874a;
            if (uri == null) {
                o.o("uri");
                throw null;
            }
            arrayList3.add(uri);
        }
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(arrayList3));
        intent.addFlags(1);
        intent.addFlags(268435456);
        return intent;
    }

    public final String b(Context context, d3 talker) {
        String strK2;
        o.g(context, "context");
        o.g(talker, "talker");
        if (!d3.E4(talker.h1())) {
            String string = context.getResources().getString(R.string.ii2);
            o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{talker.k2(), j1.u().d().l(4, null)}, 2));
            o.f(str, "format(...)");
            return str;
        }
        String str2 = "";
        if (((zn1.a) ((ao1.f) j1.s(ao1.f.class))).c(talker.h1())) {
            ((t0) t0.f344539d).B(e.f331800d);
            return "";
        }
        if (x8.K0(talker.S0())) {
            i iVar = (i) n0.c(i.class);
            String strH1 = talker.h1();
            ((hw.a) iVar).getClass();
            List<String> listM = s1.m(strH1);
            if (listM == null || listM.isEmpty()) {
                strK2 = a3.f181960a.getString(R.string.b5v);
            } else {
                for (String str3 : listM) {
                    ((o53.a) ((u0) n0.c(u0.class))).getClass();
                    str2 = str2 + x1.c(str3) + ", ";
                }
                strK2 = str2.substring(0, str2.length() - 2);
                o.f(strK2, "substring(...)");
            }
        } else {
            strK2 = talker.k2();
        }
        String string2 = context.getResources().getString(R.string.ii3);
        o.f(string2, "getString(...)");
        String str4 = String.format(string2, Arrays.copyOf(new Object[]{strK2}, 1));
        o.f(str4, "format(...)");
        return str4;
    }
}
