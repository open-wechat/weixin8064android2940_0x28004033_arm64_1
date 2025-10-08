package w64;

import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.y0;
import t64.u;
import y64.f0;

/* loaded from: classes4.dex */
public final class p implements ITPPlayerListener.IOnPreparedListener, r {

    /* renamed from: d */
    public final Context f389442d;

    /* renamed from: e */
    public g f389443e;

    /* renamed from: f */
    public Surface f389444f;

    /* renamed from: g */
    public boolean f389445g;

    /* renamed from: h */
    public boolean f389446h;

    /* renamed from: i */
    public int f389447i;

    /* renamed from: m */
    public String f389448m;

    /* renamed from: n */
    public String f389449n;

    /* renamed from: o */
    public String f389450o;

    /* renamed from: p */
    public u f389451p;

    /* renamed from: q */
    public boolean f389452q;

    public p(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f389442d = context;
        this.f389446h = true;
        this.f389448m = "";
        this.f389450o = "";
        this.f389452q = true;
    }

    @Override // w64.r
    public void a(Surface surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        f("onSurfaceDestroyed");
    }

    @Override // w64.r
    public void b(Surface surface, int i16, int i17, int i18) {
        Surface surface2;
        kotlin.jvm.internal.o.g(surface, "surface");
        if (!kotlin.jvm.internal.o.b(this.f389444f, surface) && (surface2 = this.f389444f) != null) {
            surface2.release();
        }
        this.f389444f = surface;
        g gVar = this.f389443e;
        if (gVar != null) {
            gVar.setOutputMute(this.f389445g);
        }
        g gVar2 = this.f389443e;
        if (gVar2 != null) {
            int i19 = this.f389447i;
            if (d()) {
                gVar2.f432417l = surface;
                gVar2.f432418m = i19;
            }
            gVar2.switchHdrModeWithSurface(surface, i19);
        }
        f("onSurfaceAvailable width:" + i16 + " height:" + i17 + " surfaceType:" + i18);
    }

    public final String c() {
        if (!TextUtils.isEmpty(this.f389450o)) {
            return this.f389450o;
        }
        u uVar = this.f389451p;
        if (uVar != null) {
            return ((t64.k) uVar).n();
        }
        return null;
    }

    public final boolean d() {
        Object next;
        l lVar = l.f389427a;
        g gVar = this.f389443e;
        if (gVar == null) {
            return false;
        }
        Set setEntrySet = l.f389430d.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        Iterator it = setEntrySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((oh5.l) ((Map.Entry) next).getValue()).f319908e, gVar)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        return entry == null || kotlin.jvm.internal.o.b(((oh5.l) entry.getValue()).f319907d, this);
    }

    public final void e(String str) {
        m2.e("MicroMsg.Flexible@" + hashCode(), "[" + this.f389448m + ']' + str, null);
    }

    public final void f(String str) {
        m2.j("MicroMsg.Flexible@" + hashCode(), "[" + this.f389448m + ']' + str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object g(boolean r11, com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w64.p.g(boolean, com.tencent.thumbplayer.api.ITPPlayerListener$IOnInfoListener, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void h(y64.c cVar, u uVar) {
        t64.k kVar = (t64.k) uVar;
        f0 f0Var = (f0) cVar;
        f0Var.setVideoInfo(new TPVideoInfo.Builder().fileId(kVar.f()).downloadParam(new TPDownloadParamData(11)).build());
        f0Var.enableTPAssetResourceLoader(new t64.l(kVar));
        String strF = kVar.f();
        kotlin.jvm.internal.o.d(strF);
        f0Var.d(strF, this.f389449n);
        f0Var.setDataSource("http://127.0.0.1:1234/mock_url");
    }

    public final boolean i(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            e("invalid media id");
            return false;
        }
        if (TextUtils.isEmpty(this.f389448m)) {
            this.f389448m = str;
            this.f389449n = str2;
            return true;
        }
        e("repeat set media id,id:" + this.f389448m + " to " + str);
        return false;
    }

    public final void j(Boolean bool, Boolean bool2, Integer num) {
        if (bool != null) {
            this.f389445g = bool.booleanValue();
            g gVar = this.f389443e;
            if (gVar != null) {
                gVar.setOutputMute(bool.booleanValue());
            }
        }
        if (bool2 != null) {
            this.f389446h = bool2.booleanValue();
            g gVar2 = this.f389443e;
            if (gVar2 != null) {
                gVar2.setLoopback(bool2.booleanValue());
            }
        }
        if (num == null || this.f389447i == num.intValue()) {
            return;
        }
        this.f389447i = num.intValue();
        g gVar3 = this.f389443e;
        if (gVar3 != null) {
            Surface surface = this.f389444f;
            int iIntValue = num.intValue();
            if (d()) {
                gVar3.f432417l = surface;
                gVar3.f432418m = iIntValue;
            }
            gVar3.switchHdrModeWithSurface(surface, iIntValue);
        }
        f("[" + this.f389448m + "]updateConfig mute:" + bool + " playMode:" + num);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer iTPPlayer) {
        f("onPrepared and trigger start1");
        kotlinx.coroutines.l.d(y0.b(), null, null, new n(this, iTPPlayer, null), 3, null);
    }
}
