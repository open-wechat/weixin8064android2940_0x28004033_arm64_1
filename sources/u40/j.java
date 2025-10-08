package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import java.util.Map;
import ph5.c1;

/* loaded from: classes3.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369788d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369789e;

    /* renamed from: f */
    public final /* synthetic */ int f369790f;

    /* renamed from: g */
    public final /* synthetic */ int f369791g;

    /* renamed from: h */
    public final /* synthetic */ int f369792h;

    /* renamed from: i */
    public final /* synthetic */ Map f369793i;

    public j(s sVar, i8 i8Var, int i16, int i17, int i18, Map map) {
        this.f369788d = sVar;
        this.f369789e = i8Var;
        this.f369790f = i16;
        this.f369791g = i17;
        this.f369792h = i18;
        this.f369793i = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369788d;
        i8 i8Var = this.f369789e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("view_type", Integer.valueOf(this.f369790f));
        lVarArr[1] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[2] = new oh5.l("pic_video_open_type", Integer.valueOf(this.f369791g));
        lVarArr[3] = new oh5.l("pic_video_exit_type", Integer.valueOf(this.f369792h));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        mapH.putAll(this.f369793i);
        ((kq1.a) vVar).yc("ChatPicVideoItemPage", "view_unexp", mapH, 32337);
    }
}
