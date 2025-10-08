package u40;

import java.util.Map;
import ph5.c1;

/* loaded from: classes3.dex */
public final class h implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ s f369781a;

    public h(s sVar) {
        this.f369781a = sVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        s sVar = this.f369781a;
        lVarArr[0] = new oh5.l("view_type", Integer.valueOf(sVar.f369845g));
        lVarArr[1] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) s.aa(sVar, sVar.f369844f).f319908e).booleanValue() ? 1 : 2));
        lVarArr[2] = new oh5.l("pic_video_open_type", Integer.valueOf(sVar.f369847i));
        lVarArr[3] = new oh5.l("pic_video_exit_type", Integer.valueOf(sVar.f369846h));
        return c1.l(c1.j(lVarArr), sVar.ma(sVar.f369844f));
    }
}
