package e24;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import gl.va;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import ht4.o0;
import ht4.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public final class g extends l0 implements o0 {

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f218038i = {l0.getCreateSQLs(f.W, "StoryExtItem")};

    /* renamed from: m, reason: collision with root package name */
    public static final String f218039m = "select *, rowid from StoryExtItem ";

    /* renamed from: n, reason: collision with root package name */
    public static final String f218040n = "select * from StoryExtItem";

    /* renamed from: d, reason: collision with root package name */
    public final i0 f218041d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f218042e;

    /* renamed from: f, reason: collision with root package name */
    public final mn0.i f218043f;

    /* renamed from: g, reason: collision with root package name */
    public final mn0.i f218044g;

    /* renamed from: h, reason: collision with root package name */
    public final i0 f218045h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i0 vdb) {
        super(vdb, f.W, "StoryExtItem", va.f253195z);
        kotlin.jvm.internal.o.g(vdb, "vdb");
        e0 e0Var = f.W;
        this.f218041d = vdb;
        this.f218042e = new ArrayList();
        this.f218043f = new mn0.i(1000);
        this.f218044g = new mn0.i(1000);
        this.f218045h = vdb;
    }

    public final List G0() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f218045h.a(f218040n, null, 2);
        cursorA.moveToFirst();
        do {
            f fVar = new f();
            fVar.convertFrom(cursorA);
            arrayList.add(fVar);
        } while (cursorA.moveToNext());
        cursorA.close();
        return arrayList;
    }

    public final List O0() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f218045h.a(f218039m, null, 2);
        cursorA.moveToFirst();
        do {
            f fVar = new f();
            fVar.convertFrom(cursorA);
            arrayList.add(fVar);
        } while (cursorA.moveToNext());
        cursorA.close();
        return arrayList;
    }

    public final f R0(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        if (username.length() == 0) {
            return null;
        }
        f fVar = (f) this.f218043f.get(username);
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = (f) this.f218044g.get(username);
        if (fVar2 != null) {
            return fVar2;
        }
        f fVarS0 = S0(username);
        r1(fVarS0);
        return fVarS0;
    }

    public final f S0(String str) {
        f fVar = new f();
        fVar.field_userName = str;
        super.get(fVar, getPrimaryKey());
        return fVar;
    }

    public final f d1(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        f fVar = (f) this.f218044g.get(username);
        if (fVar != null) {
            return fVar;
        }
        f fVarS0 = S0(username);
        r1(fVarS0);
        return fVarS0;
    }

    public final int e1(String userName, String md52) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(md52, "md5");
        f fVarS0 = S0(userName);
        fVarS0.field_md5 = md52;
        super.replace(fVarS0);
        return 0;
    }

    public final boolean g1(f info) {
        kotlin.jvm.internal.o.g(info, "info");
        r1(info);
        return super.replace(info);
    }

    public final int m1(long j16, f extinfo) {
        kotlin.jvm.internal.o.g(extinfo, "extinfo");
        ContentValues contentValuesConvertTo = extinfo.convertTo();
        contentValuesConvertTo.remove("rowid");
        r1(extinfo);
        return this.f218045h.e("StoryExtItem", contentValuesConvertTo, "rowid=?", new String[]{"" + j16});
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (str == null || u0Var == null) {
            return;
        }
        boolean zB = kotlin.jvm.internal.o.b(str, "notify_story_read");
        ArrayList arrayList = this.f218042e;
        v14.h hVar = v14.h.f377852d;
        if (zB) {
            Object obj = u0Var.f264845d;
            if (obj instanceof f) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryExtInfo");
                ((f) obj).getUserName();
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    s.e.a(it.next());
                    throw null;
                }
                List list = v14.i.f377854a;
                ot4.d.b(hVar, "FavourUserChecker_StoryStateChecker");
                return;
            }
        }
        if (kotlin.jvm.internal.o.b(str, "notify_story_unread")) {
            Object obj2 = u0Var.f264845d;
            if (obj2 instanceof f) {
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryExtInfo");
                ((f) obj2).getUserName();
                Iterator it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    s.e.a(it5.next());
                    throw null;
                }
                List list2 = v14.i.f377854a;
                ot4.d.b(hVar, "FavourUserChecker_StoryStateChecker");
                return;
            }
        }
        if (kotlin.jvm.internal.o.b(str, "notify_story_invalid")) {
            Object obj3 = u0Var.f264845d;
            if (obj3 instanceof f) {
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryExtInfo");
                ((f) obj3).getUserName();
                Iterator it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    s.e.a(it6.next());
                    throw null;
                }
                List list3 = v14.i.f377854a;
                ot4.d.b(hVar, "FavourUserChecker_StoryStateChecker");
                return;
            }
        }
        if (kotlin.jvm.internal.o.b(str, "notify_story_valid")) {
            Object obj4 = u0Var.f264845d;
            if (obj4 instanceof f) {
                kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryExtInfo");
                ((f) obj4).getUserName();
                Iterator it7 = arrayList.iterator();
                if (it7.hasNext()) {
                    s.e.a(it7.next());
                    throw null;
                }
                List list4 = v14.i.f377854a;
                ot4.d.b(hVar, "FavourUserChecker_StoryStateChecker");
            }
        }
    }

    public final void r1(f fVar) {
        if (fVar != null) {
            if (fVar.getUserName().length() == 0) {
                return;
            }
            boolean zH = ((u1) ((i3) j1.s(i3.class))).fa().h(fVar.getUserName());
            mn0.i iVar = this.f218044g;
            mn0.i iVar2 = this.f218043f;
            if (zH) {
                iVar2.put(fVar.getUserName(), fVar);
                iVar.remove(fVar.getUserName());
            } else {
                iVar2.remove(fVar.getUserName());
                iVar.put(fVar.getUserName(), fVar);
            }
        }
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        f item = (f) f0Var;
        kotlin.jvm.internal.o.g(item, "item");
        boolean zReplace = super.replace(item);
        r1(item);
        return zReplace;
    }

    public final f x0(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        f fVarR0 = R0(userName);
        return fVarR0 != null ? fVarR0 : S0(userName);
    }
}
