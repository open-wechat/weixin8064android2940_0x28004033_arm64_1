package m8;

import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.wcdb.core.Database;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final List f303298a;

    /* renamed from: b, reason: collision with root package name */
    public final g8.o[] f303299b;

    public y(List list) {
        this.f303298a = list;
        this.f303299b = new g8.o[list.size()];
    }

    public void a(g8.g gVar, g0 g0Var) {
        int i16 = 0;
        while (true) {
            g8.o[] oVarArr = this.f303299b;
            if (i16 >= oVarArr.length) {
                return;
            }
            g0Var.a();
            g0Var.b();
            g8.o oVarK = gVar.k(g0Var.f303147d, 3);
            Format format = (Format) this.f303298a.get(i16);
            String str = format.f25709i;
            j9.a.b(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            String str2 = format.f25704d;
            if (str2 == null) {
                g0Var.b();
                str2 = g0Var.f303148e;
            }
            oVarK.a(Format.i(str2, str, null, -1, format.D, format.E, format.F, null, Database.DictDefaultMatchValue, Collections.emptyList()));
            oVarArr[i16] = oVarK;
            i16++;
        }
    }
}
