package ol4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.zl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import ml4.n0;
import vz1.d2;
import vz1.o1;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public abstract class h {

    /* renamed from: s */
    public static final HashMap f320555s = new HashMap();

    /* renamed from: t */
    public static boolean f320556t = false;

    /* renamed from: e */
    public d2 f320558e;

    /* renamed from: d */
    public pl4.m f320557d = null;

    /* renamed from: f */
    public final HashMap f320559f = new HashMap();

    /* renamed from: g */
    public final HashMap f320560g = new HashMap();

    /* renamed from: h */
    public final Map f320561h = new LinkedHashMap();

    /* renamed from: i */
    public final i f320562i = new i();

    /* renamed from: m */
    public String f320563m = "WeNote_0";

    /* renamed from: n */
    public boolean f320564n = false;

    /* renamed from: o */
    public tl0 f320565o = new tl0();

    /* renamed from: p */
    public String f320566p = "";

    /* renamed from: q */
    public int f320567q = 0;

    /* renamed from: r */
    public final ArrayList f320568r = new ArrayList();

    public abstract boolean a(Context context, String str);

    /* JADX WARN: Removed duplicated region for block: B:254:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04ae  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.util.List r26, boolean r27, int r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ol4.h.b(java.util.List, boolean, int):void");
    }

    public abstract void c(zk0 zk0Var);

    public abstract void d(zk0 zk0Var, String str);

    public abstract String e(zk0 zk0Var);

    public zk0 f(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.WNNoteBase", "getFavDataItemByDataId, dataId is null", null);
            return null;
        }
        String str2 = (String) this.f320560g.get(str);
        if (x8.K0(str2)) {
            m2.e("MicroMsg.WNNoteBase", "getFavDataItemByDataId, can not find editorId by dataId: %s", str);
            return null;
        }
        pl4.o oVar = (pl4.o) ((LinkedHashMap) this.f320561h).get(str2);
        if (oVar != null) {
            return oVar.f328382n;
        }
        m2.e("MicroMsg.WNNoteBase", "getFavDataItemByDataId, can not find item by editorId: %s", str2);
        return null;
    }

    public boolean g() {
        tl4.d dVar = n0.f305841d;
        return dVar != null && dVar.f365606j;
    }

    public abstract String h();

    public abstract String i();

    public abstract String j(zk0 zk0Var);

    public abstract void k(Context context, String str);

    public abstract void l(Context context, String str);

    public abstract void m(Context context, String str);

    public abstract boolean n(Context context, String str);

    public void o() {
        Iterator it = this.f320559f.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it5 = ((pl4.w) ((Map.Entry) it.next()).getValue()).f328417b.f320586a.iterator();
            while (it5.hasNext()) {
                ((pl4.o) it5.next()).d();
            }
        }
        Iterator it6 = ((LinkedHashMap) this.f320561h).entrySet().iterator();
        while (it6.hasNext()) {
            ((pl4.o) ((Map.Entry) it6.next()).getValue()).d();
        }
    }

    public void p(NotifyWNNoteOperationEvent notifyWNNoteOperationEvent) throws ClassNotFoundException {
        zl zlVar = notifyWNNoteOperationEvent.f51900g;
        if (zlVar == null) {
            m2.e("MicroMsg.WNNoteBase", "setWNNativeCallbackOnClick, opertionevent.data is null, retutn", null);
            return;
        }
        String str = zlVar.f214750b;
        int i16 = zlVar.f214749a;
        Map map = this.f320561h;
        pl4.o oVar = (pl4.o) ((LinkedHashMap) map).get(str);
        if (oVar == null) {
            m2.e("MicroMsg.WNNoteBase", "setWNNativeCallbackOnClick, mEditorIdToDataItem.get(localEditorId) is null, retutn", null);
            return;
        }
        if (a(notifyWNNoteOperationEvent.f51900g.f214752d, str)) {
            m2.j("MicroMsg.WNNoteBase", "force return due to server hit", null);
            return;
        }
        m2.j("MicroMsg.WNNoteBase", "setWNNativeCallbackOnClick, mEditorIdToDataItem.get(localEditorId) is %d", Integer.valueOf(oVar.f328384p));
        int i17 = oVar.f328384p;
        if (i17 == 2) {
            l(notifyWNNoteOperationEvent.f51900g.f214752d, str);
            return;
        }
        if (i17 == 3) {
            m(notifyWNNoteOperationEvent.f51900g.f214752d, str);
            return;
        }
        if (i17 == 5) {
            k(notifyWNNoteOperationEvent.f51900g.f214752d, str);
            return;
        }
        if (i17 != 6) {
            return;
        }
        Context context = notifyWNNoteOperationEvent.f51900g.f214752d;
        pl4.k kVar = (pl4.k) ((LinkedHashMap) map).get(str);
        if (x8.K0(kVar.f328386r)) {
            return;
        }
        if (!w6.k(kVar.f328386r)) {
            zk0 zk0VarF = f(kVar.f328355a);
            if (zk0VarF == null) {
                m2.e("MicroMsg.WNNoteBase", "goToVideoPlay, favData is null", null);
                return;
            }
            c(zk0VarF);
        }
        if (n(context, str)) {
            return;
        }
        Intent intent = new Intent();
        d2 d2Var = this.f320558e;
        if (d2Var == null) {
            intent.putExtra("key_detail_info_id", 0);
        } else {
            intent.putExtra("key_detail_info_id", d2Var.field_localId);
        }
        intent.putExtra("key_detail_fav_path", kVar.f328386r);
        intent.putExtra("key_detail_fav_thumb_path", kVar.f328369s);
        intent.putExtra("key_detail_fav_video_duration", kVar.f328370t);
        intent.putExtra("key_detail_data_id", kVar.f328355a);
        intent.putExtra("key_detail_statExtStr", "");
        intent.putExtra("key_detail_fav_video_show_download_status", true);
        zk0 zk0Var = kVar.f328382n;
        if (zk0Var != null) {
            intent.putExtra("key_detail_msg_uuid", zk0Var.f416086h2);
        }
        o1.D0(context, ".ui.detail.FavoriteVideoPlayUI", intent, 1, null);
    }
}
