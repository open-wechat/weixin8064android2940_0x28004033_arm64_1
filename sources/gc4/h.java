package gc4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.mmdata.rpt.FinderShowInWXProfileStruct;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.vlog.model.v0;
import kotlin.jvm.internal.o;
import nt0.kc;
import ui3.y;
import wk5.i0;

/* loaded from: classes13.dex */
public class h extends k {

    /* renamed from: e, reason: collision with root package name */
    public final BasePluginLayout f237267e;

    /* renamed from: f, reason: collision with root package name */
    public String f237268f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f237269g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f237270h;

    public h(BasePluginLayout pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
        this.f237267e = pluginLayout;
        this.f237268f = "";
    }

    @Override // gc4.k
    public void a(Intent intent) {
        o.g(intent, "intent");
        FinderShowInWXProfileStruct finderShowInWXProfileStruct = new FinderShowInWXProfileStruct();
        this.f237277d = finderShowInWXProfileStruct;
        finderShowInWXProfileStruct.p("101");
    }

    @Override // gc4.k
    public String f() {
        return "21875";
    }

    public final void i(boolean z16) {
        ql3.a aVar = this.f237277d;
        FinderShowInWXProfileStruct finderShowInWXProfileStruct = (FinderShowInWXProfileStruct) aVar;
        if (finderShowInWXProfileStruct != null) {
            finderShowInWXProfileStruct.f54990g = 1;
        }
        FinderShowInWXProfileStruct finderShowInWXProfileStruct2 = (FinderShowInWXProfileStruct) aVar;
        if (finderShowInWXProfileStruct2 != null) {
            finderShowInWXProfileStruct2.r(String.valueOf(kc.c()));
        }
        FinderShowInWXProfileStruct finderShowInWXProfileStruct3 = (FinderShowInWXProfileStruct) this.f237277d;
        if (finderShowInWXProfileStruct3 != null) {
            finderShowInWXProfileStruct3.q("like_fav_feed_music");
        }
        FinderShowInWXProfileStruct finderShowInWXProfileStruct4 = (FinderShowInWXProfileStruct) this.f237277d;
        if (finderShowInWXProfileStruct4 != null) {
            lf0.g gVar = new lf0.g();
            gVar.o("if_show_reddot", z16 ? 1 : 0);
            String string = gVar.h("editId", this.f237268f).toString();
            o.f(string, "toString(...)");
            finderShowInWXProfileStruct4.t(i0.r(string, ",", ";", false));
        }
        e();
    }

    public final void j(boolean z16) {
        ql3.a aVar = this.f237277d;
        FinderShowInWXProfileStruct finderShowInWXProfileStruct = (FinderShowInWXProfileStruct) aVar;
        if (finderShowInWXProfileStruct != null) {
            finderShowInWXProfileStruct.f54990g = 0;
        }
        FinderShowInWXProfileStruct finderShowInWXProfileStruct2 = (FinderShowInWXProfileStruct) aVar;
        if (finderShowInWXProfileStruct2 != null) {
            finderShowInWXProfileStruct2.r(String.valueOf(kc.c()));
        }
        FinderShowInWXProfileStruct finderShowInWXProfileStruct3 = (FinderShowInWXProfileStruct) this.f237277d;
        if (finderShowInWXProfileStruct3 != null) {
            finderShowInWXProfileStruct3.q("like_fav_feed_music");
        }
        FinderShowInWXProfileStruct finderShowInWXProfileStruct4 = (FinderShowInWXProfileStruct) this.f237277d;
        if (finderShowInWXProfileStruct4 != null) {
            lf0.g gVar = new lf0.g();
            gVar.o("if_show_reddot", z16 ? 1 : 0);
            String string = gVar.h("editId", this.f237268f).toString();
            o.f(string, "toString(...)");
            finderShowInWXProfileStruct4.t(i0.r(string, ",", ";", false));
        }
        e();
    }

    @Override // ui3.z
    public void l(y status, Bundle bundle) {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        BasePluginLayout basePluginLayout = this.f237267e;
        if (iOrdinal != 48) {
            if (iOrdinal == 50) {
                qb4.k kVar = (qb4.k) basePluginLayout.j(qb4.k.class);
                if (kVar == null || !kVar.A().isShowFinderSelectPanel()) {
                    return;
                }
                i(kVar.A().getF146742y0());
                return;
            }
            if (iOrdinal == 69 || iOrdinal == 161) {
                if (status == y.f373258x1) {
                    this.f237269g = true;
                    this.f237270h = true;
                }
                qb4.k kVar2 = (qb4.k) basePluginLayout.j(qb4.k.class);
                if (kVar2 != null) {
                    int i16 = kVar2.f335320q.getVisibility() != 0 ? 0 : 1;
                    if (this.f237269g) {
                        this.f237269g = false;
                        return;
                    }
                    FinderShowInWXProfileStruct finderShowInWXProfileStruct = (FinderShowInWXProfileStruct) this.f237277d;
                    if (finderShowInWXProfileStruct != null) {
                        finderShowInWXProfileStruct.f54990g = 0;
                    }
                    if (finderShowInWXProfileStruct != null) {
                        finderShowInWXProfileStruct.r(String.valueOf(kc.c()));
                    }
                    FinderShowInWXProfileStruct finderShowInWXProfileStruct2 = (FinderShowInWXProfileStruct) this.f237277d;
                    if (finderShowInWXProfileStruct2 != null) {
                        finderShowInWXProfileStruct2.q("music_use");
                    }
                    FinderShowInWXProfileStruct finderShowInWXProfileStruct3 = (FinderShowInWXProfileStruct) this.f237277d;
                    if (finderShowInWXProfileStruct3 != null) {
                        lf0.g gVar = new lf0.g();
                        gVar.o("tips", i16);
                        String string = gVar.h("editId", this.f237268f).toString();
                        o.f(string, "toString(...)");
                        finderShowInWXProfileStruct3.t(i0.r(string, ",", ";", false));
                    }
                    e();
                    return;
                }
                return;
            }
            if (iOrdinal != 94 && iOrdinal != 95) {
                return;
            }
        }
        qb4.k kVar3 = (qb4.k) basePluginLayout.j(qb4.k.class);
        if (kVar3 != null) {
            if (status == y.S) {
                boolean z16 = kVar3.f335328y;
                if (this.f237270h) {
                    this.f237270h = false;
                } else {
                    FinderShowInWXProfileStruct finderShowInWXProfileStruct4 = (FinderShowInWXProfileStruct) this.f237277d;
                    if (finderShowInWXProfileStruct4 != null) {
                        finderShowInWXProfileStruct4.f54990g = 1;
                    }
                    if (finderShowInWXProfileStruct4 != null) {
                        finderShowInWXProfileStruct4.r(String.valueOf(kc.c()));
                    }
                    FinderShowInWXProfileStruct finderShowInWXProfileStruct5 = (FinderShowInWXProfileStruct) this.f237277d;
                    if (finderShowInWXProfileStruct5 != null) {
                        finderShowInWXProfileStruct5.q("music_use");
                    }
                    FinderShowInWXProfileStruct finderShowInWXProfileStruct6 = (FinderShowInWXProfileStruct) this.f237277d;
                    if (finderShowInWXProfileStruct6 != null) {
                        lf0.g gVar2 = new lf0.g();
                        gVar2.o("tips", z16 ? 1 : 0);
                        String string2 = gVar2.h("editId", this.f237268f).toString();
                        o.f(string2, "toString(...)");
                        finderShowInWXProfileStruct6.t(i0.r(string2, ",", ";", false));
                    }
                    e();
                }
            }
            if (v0.a()) {
                j(kVar3.A().isShowFinderRedDot());
            }
        }
    }
}
