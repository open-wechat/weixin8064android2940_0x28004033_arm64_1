package im2;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedList;
import wq4.e30;
import wq4.z20;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld0 f270976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BitmapFactory.Options f270977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f270978f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f270979g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f270980h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f270981i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.r f270982m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ld0 ld0Var, BitmapFactory.Options options, String str, l lVar, com.tencent.mm.protobuf.g gVar, int i16, di5.r rVar) {
        super(3);
        this.f270976d = ld0Var;
        this.f270977e = options;
        this.f270978f = str;
        this.f270979g = lVar;
        this.f270980h = gVar;
        this.f270981i = i16;
        this.f270982m = rVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        LinkedList list;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String action = (String) obj2;
        dm.g gVar = (dm.g) obj3;
        kotlin.jvm.internal.o.g(action, "action");
        ld0 ld0Var = this.f270976d;
        String str = this.f270978f;
        l lVar = this.f270979g;
        BitmapFactory.Options options = this.f270977e;
        if (zBooleanValue) {
            ld0Var.field_state = 1;
            z20 z20VarE0 = ld0Var.E0();
            e30 e30Var = (z20VarE0 == null || (list = z20VarE0.getList(1)) == null) ? null : (e30) ph5.n0.X(list);
            if (e30Var != null) {
                e30Var.set(0, gVar != null ? gVar.field_fileUrl : null);
                e30Var.set(7, gVar != null ? gVar.field_thumbUrl : null);
                e30Var.set(5, Integer.valueOf(gVar != null ? (int) gVar.field_fileLength : 0));
            }
            l lVar2 = l.f270995d;
            StringBuilder sb6 = new StringBuilder("uploadImage success: outWidth ");
            sb6.append(options.outWidth);
            sb6.append(" outWidth ");
            sb6.append(options.outWidth);
            sb6.append(" width ");
            sb6.append(e30Var != null ? Integer.valueOf(e30Var.getInteger(2)) : null);
            sb6.append(" height ");
            sb6.append(e30Var != null ? Integer.valueOf(e30Var.getInteger(3)) : null);
            sb6.append(" thumb_url ");
            sb6.append(e30Var != null ? e30Var.getString(7) : null);
            sb6.append(" url ");
            sb6.append(e30Var != null ? e30Var.getString(0) : null);
            sb6.append(" imagePath ");
            sb6.append(str);
            m2.j("Finder.FinderActionManager", sb6.toString(), null);
            i iVar = new i(ld0Var, this.f270980h, this.f270981i, this.f270982m);
            ((w6) bv4.n0.c(w6.class)).qc().S0(ld0Var.field_localCommentId, ld0Var, false);
            ((w6) bv4.n0.c(w6.class)).qc().O0(ld0Var.field_feedId, ld0Var.y0(), ld0Var.field_localCommentId, kd0.V, ld0Var);
            lVar.d(iVar);
        } else {
            l lVar3 = l.f270995d;
            m2.j("Finder.FinderActionManager", "uploadImage failed: outWidth " + options.outWidth + " outWidth " + options.outWidth + " imagePath " + str, null);
            lVar.c(ld0Var, action);
        }
        lVar.f270997b.remove(Long.valueOf(ld0Var.field_localCommentId));
        return oh5.f0.f319900a;
    }
}
