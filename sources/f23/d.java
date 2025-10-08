package f23;

import android.database.Cursor;
import gl.n7;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.List;
import wq4.r16;

/* loaded from: classes8.dex */
public final class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f225729e = {l0.getCreateSQLs(c.B, "LocalStoryDetail")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f225730d;

    public d(i0 i0Var) {
        super(i0Var, c.B, "LocalStoryDetail", n7.f251219p);
        this.f225730d = i0Var;
    }

    public List x0(String str) {
        Cursor cursorJ = this.f225730d.j(String.format("SELECT * from %s where %s=?", "LocalStoryDetail", "packet_id"), new String[]{str});
        ArrayList arrayList = new ArrayList();
        while (cursorJ.moveToNext()) {
            c cVar = new c();
            cVar.convertFrom(cursorJ);
            r16 r16Var = new r16();
            r16Var.f408648g = cVar.field_height;
            r16Var.f408649h = cVar.field_width;
            r16Var.f408645d = cVar.field_media_type;
            r16Var.f408646e = cVar.field_media_url;
            r16Var.f408647f = cVar.field_media_md5;
            r16Var.f408650i = cVar.field_media_fuzzy_thumbnail_url;
            r16Var.f408651m = cVar.field_media_fuzzy_thumbnail_md5;
            arrayList.add(r16Var);
        }
        cursorJ.close();
        return arrayList;
    }
}
