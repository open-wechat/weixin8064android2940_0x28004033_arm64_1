package q24;

import android.content.Context;
import android.database.Cursor;
import android.media.RingtoneManager;
import android.net.Uri;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.q3;
import com.tencent.mm.vfs.r6;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import nt0.d8;
import nt0.n8;
import rg0.j1;
import vr.g2;
import yy0.k0;
import yy0.l0;

@cv4.b
/* loaded from: classes10.dex */
public class l extends bv4.w implements d8, g2 {

    /* renamed from: i */
    public static final HashMap f332698i;

    /* renamed from: d */
    public b0 f332699d;

    /* renamed from: e */
    public k0 f332700e;

    /* renamed from: f */
    public a0 f332701f;

    /* renamed from: g */
    public final List f332702g = new ArrayList();

    /* renamed from: h */
    public final Set f332703h = new HashSet();

    static {
        HashMap map = new HashMap();
        f332698i = map;
        map.put(1875231238, new k());
    }

    public static l aa() {
        return (l) n0.c(l.class);
    }

    public static a0 da() {
        j1.b().c();
        if (aa().f332701f == null) {
            aa().f332701f = new a0();
        }
        return aa().f332701f;
    }

    public static b0 fa() {
        j1.b().c();
        if (aa().f332699d == null) {
            l lVarAa = aa();
            aa();
            if (aa().f332700e == null) {
                aa().f332700e = l0.a(l.class.hashCode(), j1.u().h() + "CommonOneMicroMsg.db", f332698i, false);
            }
            lVarAa.f332699d = new b0(aa().f332700e);
        }
        return aa().f332699d;
    }

    public final void ga(Context context, String str, boolean z16) throws IllegalStateException, IOException {
        Uri defaultUri = str == null ? RingtoneManager.getDefaultUri(2) : z16 ? i1.b(context, r6.j(new File(str))) : Uri.parse(str);
        sn.g gVar = new sn.g();
        try {
            gVar.setDataSource(context, defaultUri);
            gVar.setOnCompletionListener(new j(this));
            if (nf1.f.ga(5) != 0) {
                if (nf1.f.sa()) {
                    int iGa = nf1.f.ga(8);
                    nf1.e eVar = nf1.f.f310832h;
                    int iF = eVar.b().f(8);
                    int iGa2 = nf1.f.ga(5);
                    if (iGa2 <= iF) {
                        iF = iGa2;
                    }
                    eVar.b().y(8, iF, 0);
                    gVar.setAudioStreamType(8);
                    gVar.setLooping(true);
                    gVar.prepare();
                    gVar.setLooping(false);
                    gVar.start();
                    eVar.b().y(8, iGa, 0);
                } else {
                    gVar.setAudioStreamType(5);
                    gVar.setLooping(true);
                    gVar.prepare();
                    gVar.setLooping(false);
                    gVar.start();
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SubCoreVoiceRemind", e16, "", new Object[0]);
            try {
                gVar.release();
            } catch (Throwable th6) {
                m2.n("MicroMsg.SubCoreVoiceRemind", th6, "relese error", new Object[0]);
            }
        }
    }

    public void ma(String str) {
        ((q3) n8.b().s()).d0(str);
        List list = this.f332702g;
        ((ArrayList) list).clear();
        Cursor cursorP3 = ((k8) n8.b().v()).p3(str);
        cursorP3.moveToFirst();
        while (!cursorP3.isAfterLast()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorP3);
            long msgId = i8Var.getMsgId();
            cursorP3.moveToNext();
            ((ArrayList) list).add(Long.valueOf(msgId));
        }
        cursorP3.close();
        ((k8) n8.b().v()).Mb(str);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        a0 a0Var = this.f332701f;
        if (a0Var != null) {
            a0Var.f332669m = 0;
        }
    }
}
