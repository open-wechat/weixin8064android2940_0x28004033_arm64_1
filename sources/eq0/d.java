package eq0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x0;
import oh5.l;
import ph5.c0;
import qr0.k;
import wq4.a41;

/* loaded from: classes12.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f223077d;

    public d(i iVar) {
        this.f223077d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f223077d;
        iVar.getClass();
        if (!k.a()) {
            String str = z.f182616a;
        }
        int length = iVar.f223097h.length();
        a41 a41Var = iVar.f223100k;
        if (length >= 3) {
            String str2 = iVar.f223097h;
            String other = iVar.f223096g;
            o.g(str2, "<this>");
            o.g(other, "other");
            int iMin = Math.min(str2.length(), other.length());
            ArrayList arrayList = new ArrayList(iMin);
            int i16 = 0;
            for (int i17 = 0; i17 < iMin; i17++) {
                arrayList.add(new l(Character.valueOf(str2.charAt(i17)), Character.valueOf(other.charAt(i17))));
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    l lVar = (l) it.next();
                    if ((((Character) lVar.f319907d).charValue() != ((Character) lVar.f319908e).charValue()) && (i18 = i18 + 1) < 0) {
                        c0.o();
                        throw null;
                    }
                }
                i16 = i18;
            }
            if (i16 + Math.abs(str2.length() - other.length()) >= a41Var.getInteger(2)) {
                m2.j("RecommendTitleService", "tryRequestText: currentText " + iVar.f223097h + " lastText " + iVar.f223096g + ' ', null);
                iVar.b();
                iVar.f223096g = iVar.f223097h;
                iVar.f223095f = iVar.f223095f + 1;
                x0 x0Var = iVar.f223098i;
                iVar.f223099j = x0Var != null ? kotlinx.coroutines.l.d(x0Var, new w0("RecommendTitleService_request_" + iVar.f223095f + '}'), null, new f(iVar, null), 2, null) : null;
            }
        }
        iVar.f223101l.postDelayed(new d(iVar), a41Var.getLong(1));
    }
}
