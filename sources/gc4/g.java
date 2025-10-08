package gc4;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FinderPageExposeStruct;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.n;
import org.json.JSONObject;
import ui3.y;
import wk5.i0;

/* loaded from: classes13.dex */
public class g extends k {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f237260e;

    /* renamed from: f, reason: collision with root package name */
    public String f237261f;

    /* renamed from: g, reason: collision with root package name */
    public String f237262g;

    /* renamed from: h, reason: collision with root package name */
    public String f237263h;

    /* renamed from: i, reason: collision with root package name */
    public int f237264i;

    /* renamed from: m, reason: collision with root package name */
    public long f237265m;

    /* renamed from: n, reason: collision with root package name */
    public String f237266n;

    public g(BasePluginLayout pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
        this.f237260e = oh5.h.a(f.f237259d);
        this.f237261f = "";
        this.f237262g = "";
        this.f237263h = "";
        this.f237264i = -1;
        new JSONObject();
        this.f237266n = "";
    }

    @Override // gc4.k
    public void a(Intent intent) {
        o.g(intent, "intent");
        String stringExtra = intent.getStringExtra("key_finder_context_id");
        if (stringExtra == null && (stringExtra = intent.getStringExtra("key_context_id")) == null) {
            stringExtra = "";
        }
        this.f237261f = stringExtra;
        String stringExtra2 = intent.getStringExtra("key_jump_id");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f237262g = stringExtra2;
        String stringExtra3 = intent.getStringExtra("key_click_tab_context_id");
        this.f237263h = stringExtra3 != null ? stringExtra3 : "";
        this.f237264i = intent.getIntExtra("key_from_comment_scene", 0);
    }

    @Override // gc4.k
    public void b() {
        if (this.f237265m <= 0) {
            return;
        }
        FinderPageExposeStruct finderPageExposeStruct = new FinderPageExposeStruct();
        finderPageExposeStruct.w((String) ((n) this.f237260e).getValue());
        finderPageExposeStruct.s(this.f237261f);
        finderPageExposeStruct.p(this.f237263h);
        finderPageExposeStruct.t(((k00.f) ((l00.e) n0.c(l00.e.class))).Ca());
        finderPageExposeStruct.q("101");
        finderPageExposeStruct.v(String.valueOf(this.f237264i));
        finderPageExposeStruct.f54628g = 1;
        finderPageExposeStruct.r(String.valueOf(kc.c()));
        finderPageExposeStruct.f54634m = kc.c() - this.f237265m;
        finderPageExposeStruct.x(this.f237266n);
        finderPageExposeStruct.u(i0.t(this.f237262g, ",", ";", false, 4, null));
        finderPageExposeStruct.k();
    }

    @Override // gc4.k
    public void c() {
        this.f237265m = kc.c();
        new JSONObject();
    }

    @Override // gc4.k
    public String f() {
        return "21874";
    }

    @Override // ui3.z
    public void l(y status, Bundle bundle) {
        o.g(status, "status");
    }
}
