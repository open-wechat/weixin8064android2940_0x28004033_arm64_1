package j43;

import android.content.res.Resources;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.q4;
import com.tencent.mm.pluginsdk.ui.chat.v4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.List;
import nt0.n8;
import tw4.u7;

/* loaded from: classes7.dex */
public class u implements v4 {

    /* renamed from: a, reason: collision with root package name */
    public final MassSendMsgUI f276767a;

    /* renamed from: b, reason: collision with root package name */
    public final ChatFooter f276768b;

    /* renamed from: c, reason: collision with root package name */
    public final t f276769c;

    /* renamed from: e, reason: collision with root package name */
    public final Vibrator f276771e;

    /* renamed from: g, reason: collision with root package name */
    public final String f276773g;

    /* renamed from: h, reason: collision with root package name */
    public final List f276774h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f276775i;

    /* renamed from: k, reason: collision with root package name */
    public final com.tencent.mm.modelbase.e1 f276777k;

    /* renamed from: l, reason: collision with root package name */
    public final com.tencent.mm.modelbase.f1 f276778l;

    /* renamed from: m, reason: collision with root package name */
    public final e4 f276779m;

    /* renamed from: d, reason: collision with root package name */
    public long f276770d = -1;

    /* renamed from: f, reason: collision with root package name */
    public r3 f276772f = null;

    /* renamed from: j, reason: collision with root package name */
    public final e4 f276776j = new e4(new j(this), true);

    public u(MassSendMsgUI massSendMsgUI, ChatFooter chatFooter, String str, List list, boolean z16) {
        k kVar = new k(this);
        this.f276777k = kVar;
        l lVar = new l(this);
        this.f276778l = lVar;
        this.f276779m = new e4(new m(this), true);
        this.f276767a = massSendMsgUI;
        this.f276768b = chatFooter;
        this.f276773g = str;
        this.f276774h = list;
        this.f276775i = z16;
        t tVar = new t(this, massSendMsgUI);
        this.f276769c = tVar;
        tVar.f392611q = kVar;
        tVar.f392610p = lVar;
        this.f276771e = (Vibrator) massSendMsgUI.getSystemService("vibrator");
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public String a() {
        t tVar = this.f276769c;
        return tVar != null ? tVar.f276761w : "";
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void b(View view) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public long c() {
        t tVar = this.f276769c;
        if (tVar != null) {
            return tVar.c();
        }
        return 0L;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean d(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        this.f276768b.setLastText(str);
        this.f276767a.T6(new p(this, str));
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean e() {
        this.f276776j.d();
        this.f276779m.d();
        this.f276770d = -1L;
        this.f276768b.E0(q4.Cancel);
        t tVar = this.f276769c;
        tVar.stop();
        dw0.x0.e(null, tVar.f276761w);
        ((com.tencent.mm.booter.b) n8.c()).b();
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean f() {
        this.f276776j.d();
        this.f276779m.d();
        this.f276770d = -1L;
        this.f276769c.stop();
        this.f276768b.E0(q4.StopRecord);
        ((com.tencent.mm.booter.b) n8.c()).b();
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean g() {
        this.f276776j.d();
        this.f276779m.d();
        this.f276770d = -1L;
        boolean zStop = this.f276769c.stop();
        ChatFooter chatFooter = this.f276768b;
        if (zStop) {
            com.tencent.mm.plugin.transvoice.model.g.f165402J.b(0);
            this.f276767a.T6(new o(this));
            chatFooter.E0(q4.SendVoice);
        } else {
            chatFooter.M0();
        }
        ((com.tencent.mm.booter.b) n8.c()).b();
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void h(String str) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void i(View view, MotionEvent motionEvent) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean j(String str) {
        return dw0.x0.e(null, str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void k(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void l() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean m() throws Resources.NotFoundException {
        boolean zF = n8.b().F();
        MassSendMsgUI massSendMsgUI = this.f276767a;
        if (!zF) {
            u7.k(massSendMsgUI, null);
            return false;
        }
        gp.b.s(massSendMsgUI);
        this.f276771e.vibrate(50L);
        com.tencent.mm.plugin.transvoice.model.g gVar = com.tencent.mm.plugin.transvoice.model.g.f165402J;
        com.tencent.mm.plugin.transvoice.model.g.f165402J.f165403a = true;
        this.f276776j.c(100L, 100L);
        this.f276779m.c(200L, 200L);
        int i16 = massSendMsgUI.getResources().getDisplayMetrics().heightPixels;
        ChatFooter chatFooter = this.f276768b;
        chatFooter.U0(i16 - chatFooter.getHeight());
        t tVar = this.f276769c;
        tVar.g("_USER_FOR_THROWBOTTLE_", tVar.f392600f);
        tVar.f392610p = this.f276778l;
        tVar.f392611q = this.f276777k;
        ((com.tencent.mm.booter.b) n8.c()).a();
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void n() {
        this.f276768b.E0(q4.Cancel);
        t tVar = this.f276769c;
        tVar.stop();
        dw0.x0.e(null, tVar.f276761w);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean o(String str, int i16, i8 i8Var) {
        this.f276767a.T6(new o(this));
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void onPause() {
        this.f276776j.d();
        this.f276779m.d();
        this.f276770d = -1L;
        t tVar = this.f276769c;
        if (!(uv4.a.f376280b && kotlin.jvm.internal.o.b(uv4.a.f376279a, tVar.f276761w))) {
            if (!(uv4.a.f376282d && kotlin.jvm.internal.o.b(uv4.a.f376281c, tVar.f276761w))) {
                tVar.stop();
            }
        }
        ((com.tencent.mm.booter.b) n8.c()).b();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void onResume() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void p(View view) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void release() {
    }
}
