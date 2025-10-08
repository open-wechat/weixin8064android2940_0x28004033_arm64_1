package to3;

import android.content.ContentValues;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lto3/d;", "Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Lto3/b;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "plugin-sec-data_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class d extends MvvmStorage<b> {

    /* renamed from: h, reason: collision with root package name */
    public final String f366429h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(jt4.b dbProvider) {
        super(dbProvider);
        o.g(dbProvider, "dbProvider");
        this.f366429h = "MicroMsg.SecData.SecReportDataInfoStorage";
    }

    @Override // com.tencent.mm.sdk.storage.mvvm.MvvmStorage, ht4.a1
    /* renamed from: B3, reason: from getter */
    public String getF366429h() {
        return this.f366429h;
    }

    public final b L3(String id6) {
        o.g(id6, "id");
        ContentValues contentValues = new ContentValues();
        contentValues.put(d4.COL_ID, id6);
        return (b) G3(contentValues, i0.a(b.class));
    }
}
