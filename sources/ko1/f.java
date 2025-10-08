package ko1;

import android.database.Cursor;
import java.util.HashSet;

/* loaded from: classes10.dex */
public final class f extends xl1.g {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashSet f291975e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f291976f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xl1.h f291977g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Cursor cursor, HashSet hashSet, int[] iArr, xl1.h hVar) {
        super(cursor);
        this.f291975e = hashSet;
        this.f291976f = iArr;
        this.f291977g = hVar;
    }

    @Override // xl1.g
    public Object j(Cursor cursor) {
        kotlin.jvm.internal.o.g(cursor, "cursor");
        xl1.h hVar = new xl1.h();
        hVar.convertFrom(cursor);
        hVar.field_username = xl1.d.b(hVar.field_username);
        if ((hVar.field_flags & 1) != 0) {
            this.f291975e.add(Long.valueOf(hVar.field_msgId));
        }
        return xl1.h.F0(this.f291976f, hVar.field_msgSubType) ? hVar : this.f291977g;
    }
}
