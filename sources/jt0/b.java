package jt0;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.q7;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f284114e = {l0.getCreateSQLs(a.Y, "MMPlayerMediaInfoDbCache")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f284115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i0 db6) {
        super(db6, a.Y, "MMPlayerMediaInfoDbCache", q7.A);
        o.g(db6, "db");
        e0 e0Var = a.Y;
        this.f284115d = db6;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(a item) {
        o.g(item, "item");
        return super.insert(item);
    }

    public final boolean O0(String mediaId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(mediaId, "mediaId");
        Cursor cursorJ = this.f284115d.j("select *, rowid from MMPlayerMediaInfoDbCache  where mediaId = '" + mediaId + "' ", null);
        if (cursorJ != null) {
            try {
                z = cursorJ.getCount() > 0;
                ai5.b.a(cursorJ, null);
            } finally {
            }
        }
        return z;
    }

    public final boolean R0(a item) {
        o.g(item, "item");
        ContentValues contentValuesConvertTo = item.convertTo();
        contentValuesConvertTo.remove("rowid");
        String tableName = getTableName();
        String[] strArr = new String[1];
        String asString = contentValuesConvertTo.getAsString("mediaId");
        boolean z16 = x8.f182599a;
        if (asString == null) {
            asString = "";
        }
        strArr[0] = asString;
        boolean z17 = this.f284115d.e(tableName, contentValuesConvertTo, "mediaId = ?", strArr) > 0;
        if (z17) {
            doNotify();
        } else {
            m2.e("Finder.FinderMediaCacheStorage", "[update] failure. " + item.field_mediaId, null);
        }
        return z17;
    }

    public final a x0(String mediaId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        f0 f0Var;
        o.g(mediaId, "mediaId");
        a aVar = new a();
        aVar.field_mediaId = mediaId;
        Cursor cursorJ = this.f284115d.j("select *, rowid from MMPlayerMediaInfoDbCache  where mediaId = '" + mediaId + "' ", null);
        if (cursorJ != null) {
            try {
                if (cursorJ.moveToFirst()) {
                    aVar.convertFrom(cursorJ);
                }
                ai5.b.a(cursorJ, null);
                f0Var = f0.f319900a;
            } finally {
            }
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("Finder.FinderMediaCacheStorage", "getByMediaId mediaId:" + mediaId + ", cursor is null.", null);
        }
        return aVar;
    }
}
