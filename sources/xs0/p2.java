package xs0;

import org.json.JSONException;

/* loaded from: classes4.dex */
public final class p2 implements com.tencent.mm.mj_template.sns.compose.widget.t0 {

    /* renamed from: a, reason: collision with root package name */
    public int f427436a;

    /* renamed from: b, reason: collision with root package name */
    public String f427437b = "";

    @Override // com.tencent.mm.mj_template.sns.compose.widget.t0
    public void a() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.TemplateControlUIC", "onPanelShow: ", null);
        lp1.f.o(lp1.g.f299044a, "SnsTemplate", "editdetail", "musicSearchFlag", 1, null, false, null, null, 240, null);
        this.f427437b = "";
        this.f427436a = 0;
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.t0
    public void b(String keyword) throws JSONException {
        kotlin.jvm.internal.o.g(keyword, "keyword");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.TemplateControlUIC", "onSearch: ", null);
        if (this.f427437b.length() > 0) {
            lp1.f.o(lp1.g.f299044a, "SnsTemplate", "editdetail", "musicSearchClk", String.valueOf(this.f427436a), jp1.u.f281697e, false, null, null, 224, null);
        }
        this.f427436a = 0;
        this.f427437b = keyword;
        lp1.f.o(lp1.g.f299044a, "SnsTemplate", "editdetail", "musicSearchKw", keyword, jp1.u.f281697e, false, null, null, 224, null);
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.t0
    public void c() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.TemplateControlUIC", "onPanelClose: ", null);
        if (this.f427437b.length() > 0) {
            lp1.f.o(lp1.g.f299044a, "SnsTemplate", "editdetail", "musicSearchClk", String.valueOf(this.f427436a), jp1.u.f281697e, false, null, null, 224, null);
        }
        this.f427437b = "";
        this.f427436a = 0;
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.t0
    public void d(String musicId) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.TemplateControlUIC", "onMusicSelected: ", null);
        this.f427436a++;
    }
}
