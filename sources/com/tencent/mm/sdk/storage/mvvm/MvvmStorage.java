package com.tencent.mm.sdk.storage.mvvm;

import android.content.ContentValues;
import androidx.exifinterface.media.ExifInterface;
import ci5.a;
import ht4.a1;
import ht4.f0;
import ht4.i0;
import it4.d;
import it4.e;
import java.util.Set;
import jt4.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kt4.c;
import lt4.d0;
import lt4.m0;
import lt4.u;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0005\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Lht4/f0;", ExifInterface.GPS_DIRECTION_TRUE, "Lht4/a1;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public abstract class MvvmStorage<T extends f0> extends a1<T> {

    /* renamed from: g */
    public final b f182664g;

    public MvvmStorage(b dbProvider) {
        o.g(dbProvider, "dbProvider");
        this.f182664g = dbProvider;
    }

    public static /* synthetic */ int F3(MvvmStorage mvvmStorage, f0 f0Var, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        return mvvmStorage.E3(f0Var, z16, z17);
    }

    public static boolean I3(MvvmStorage mvvmStorage, f0 item, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insert");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        boolean z19 = (i16 & 8) != 0 ? false : z18;
        mvvmStorage.getClass();
        o.g(item, "item");
        c cVar = new c(kt4.b.f294020c, String.valueOf(item.getPrimaryKeyValue()), mvvmStorage.getF366429h());
        cVar.f294028d = item;
        String f366429h = z17 ? mvvmStorage.getF366429h() : null;
        return (z16 ? new it4.c(item, z19, cVar, mvvmStorage.C3(), f366429h) : new it4.c(item, z19, null, null, f366429h)).a(mvvmStorage.f182664g.L2()) > 0;
    }

    public static long J3(MvvmStorage mvvmStorage, f0 item, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replace");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        mvvmStorage.getClass();
        o.g(item, "item");
        c cVar = new c(kt4.b.f294021d, String.valueOf(item.getPrimaryKeyValue()), mvvmStorage.getF366429h());
        cVar.f294028d = item;
        String f366429h = z17 ? mvvmStorage.getF366429h() : null;
        return (z16 ? new d(item, cVar, mvvmStorage.C3(), f366429h) : new d(item, null, null, f366429h)).a(mvvmStorage.f182664g.L2());
    }

    public static int K3(MvvmStorage mvvmStorage, f0 item, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        mvvmStorage.getClass();
        o.g(item, "item");
        c cVar = new c(kt4.b.f294021d, String.valueOf(item.getPrimaryKeyValue()), mvvmStorage.getF366429h());
        cVar.f294028d = item;
        String f366429h = z17 ? mvvmStorage.getF366429h() : null;
        return (z16 ? new e(item, cVar, mvvmStorage.C3(), f366429h) : new e(item, null, null, f366429h)).a(mvvmStorage.f182664g.L2());
    }

    @Override // ht4.a1
    /* renamed from: B3 */
    public String getF366429h() {
        return "MicroMsg.Mvvm.MMLiveStorage";
    }

    public int E3(f0 item, boolean z16, boolean z17) {
        o.g(item, "item");
        kt4.b bVar = kt4.b.f294019b;
        c cVar = new c(kt4.b.f294022e, String.valueOf(item.getPrimaryKeyValue()), getF366429h());
        cVar.f294028d = item;
        String f366429h = z17 ? getF366429h() : null;
        return (z16 ? new it4.b(item, cVar, C3(), f366429h) : new it4.b(item, null, null, f366429h)).a(this.f182664g.L2());
    }

    public f0 G3(ContentValues cv5, ki5.d clazz) {
        o.g(cv5, "cv");
        o.g(clazz, "clazz");
        i0 i0VarL2 = this.f182664g.L2();
        u uVar = null;
        if (i0VarL2 == null) {
            return null;
        }
        Set<String> setKeySet = cv5.keySet();
        o.f(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            Object obj = cv5.get(str);
            if (obj != null) {
                if (uVar != null) {
                    o.d(str);
                    uVar.f(new m0(str, obj.toString()));
                } else {
                    o.d(str);
                    uVar = new u(new m0(str, obj.toString()));
                }
            }
        }
        d0 d0VarI = ((f0) a.b(clazz).newInstance()).getTable().i();
        String tag = getF366429h();
        o.g(tag, "tag");
        d0VarI.f300464c = tag;
        d0VarI.f300465d = uVar;
        d0VarI.c(1, 0);
        return d0VarI.a().o(i0VarL2, a.b(clazz));
    }
}
