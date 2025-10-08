package u40;

import android.text.SpannableStringBuilder;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369762d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369763e;

    /* renamed from: f */
    public final /* synthetic */ int f369764f;

    /* renamed from: g */
    public final /* synthetic */ int f369765g;

    /* renamed from: h */
    public final /* synthetic */ int f369766h;

    /* renamed from: i */
    public final /* synthetic */ ArrayList f369767i;

    public d(s sVar, i8 i8Var, int i16, int i17, int i18, ArrayList arrayList) {
        this.f369762d = sVar;
        this.f369763e = i8Var;
        this.f369764f = i16;
        this.f369765g = i17;
        this.f369766h = i18;
        this.f369767i = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        s sVar = this.f369762d;
        i8 i8Var = this.f369763e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("pic_video_menu_open_type", Integer.valueOf(this.f369764f));
        lVarArr[1] = new oh5.l("pic_video_open_type", Integer.valueOf(this.f369765g));
        lVarArr[2] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[3] = new oh5.l("view_type", Integer.valueOf(this.f369766h));
        ArrayList arrayList = this.f369767i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ph5.n0.d0(arrayList, spannableStringBuilder, "#", null, null, 0, null, null, 124, null);
        lVarArr[4] = new oh5.l("pic_video_menu_btn", spannableStringBuilder);
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc("chat_pic_video_menu_btn", "view_exp", mapH, 32337);
    }
}
