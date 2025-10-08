package tt1;

import aw0.m2;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import gb0.e1;
import hb0.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import pp2.q;
import wq4.v72;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final a f366935a;

    public e(a aVar) {
        this.f366935a = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r10, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tt1.e.a(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object b(FinderMedia finderMedia, Continuation continuation) {
        v72 v72Var;
        Object next;
        String strB = q7.b("emoji-editor");
        if (!w6.k(strB)) {
            w6.v(strB);
        }
        String str = strB + '/' + z2.a(finderMedia.getUrl());
        if (w6.k(str)) {
            return str;
        }
        LinkedList<v72> spec = finderMedia.getSpec();
        o.f(spec, "getSpec(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = spec.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            if ((((v72) next2).getInteger(2) * 8) * 1024 < 1000000) {
                arrayList.add(next2);
            }
        }
        if (arrayList.isEmpty()) {
            LinkedList<v72> spec2 = finderMedia.getSpec();
            o.f(spec2, "getSpec(...)");
            Iterator<T> it5 = spec2.iterator();
            if (it5.hasNext()) {
                next = it5.next();
                if (it5.hasNext()) {
                    int integer = ((v72) next).getInteger(2);
                    do {
                        Object next3 = it5.next();
                        int integer2 = ((v72) next3).getInteger(2);
                        if (integer > integer2) {
                            next = next3;
                            integer = integer2;
                        }
                    } while (it5.hasNext());
                }
            } else {
                next = null;
            }
            v72Var = (v72) next;
        } else {
            Iterator it6 = arrayList.iterator();
            if (!it6.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next4 = it6.next();
            if (it6.hasNext()) {
                int integer3 = ((v72) next4).getInteger(2);
                do {
                    Object next5 = it6.next();
                    int integer4 = ((v72) next5).getInteger(2);
                    if (integer3 < integer4) {
                        next4 = next5;
                        integer3 = integer4;
                    }
                } while (it6.hasNext());
            }
            v72Var = (v72) next4;
        }
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        String str2 = str + ".tmp";
        w6.e(str2);
        String strA = z2.a("emoji_editor-finder-" + finderMedia.getUrl());
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_VideoPreloadWorker";
        nVar.field_mediaId = z2.a(finderMedia.getUrl());
        nVar.D1 = finderMedia.getUrl() + finderMedia.getUrl_token();
        nVar.field_fullpath = str2;
        nVar.P1 = finderMedia.getDecodeKey();
        nVar.f214960q = finderMedia.getHot_flag() == 1;
        nVar.V = 0;
        nVar.f214980y1 = 0;
        nVar.W = 8;
        nVar.M1 = 100;
        nVar.U = 0L;
        nVar.Z = q.f329547a;
        nVar.Y = 1;
        nVar.field_fileType = CdnLogic.kMediaTypeAppVideo;
        nVar.field_requestVideoFormat = 0;
        nVar.Q1 = true;
        nVar.R1 = true;
        if (v72Var != null) {
            nVar.O1 = v72Var.getString(0);
        }
        nVar.T1 = new d(this, str2, str, rVar);
        ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
        m2.ga().d(nVar, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmoticonCustomCreateDownloadLogic", "start downloading, path: " + str + ", url: " + finderMedia.getUrl() + finderMedia.getUrl_token(), null);
        rVar.l(new c(strA, str2));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
