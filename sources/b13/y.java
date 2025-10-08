package b13;

import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.location.ui.impl.TrackPoint;
import com.tencent.mm.plugin.location_soso.ViewManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.w1;
import nt0.x1;

/* loaded from: classes13.dex */
public class y implements v, l0 {

    /* renamed from: a */
    public final View f11072a;

    /* renamed from: b */
    public final Context f11073b;

    /* renamed from: c */
    public w f11074c;

    /* renamed from: d */
    public a0 f11075d;

    /* renamed from: h */
    public final c13.h f11079h;

    /* renamed from: i */
    public x f11080i;

    /* renamed from: f */
    public String f11077f = "";

    /* renamed from: g */
    public boolean f11078g = false;

    /* renamed from: e */
    public final ArrayList f11076e = new ArrayList();

    public y(Context context, ViewGroup viewGroup, View view, String str, c13.h hVar) {
        this.f11072a = view;
        this.f11073b = context;
        this.f11079h = hVar;
        w wVar = new w(context, view, str);
        this.f11074c = wVar;
        wVar.f11069f = this;
        this.f11075d = new a0(context, viewGroup, str);
        Iterator it = x03.j0.ya().b(str).iterator();
        while (it.hasNext()) {
            this.f11076e.add((String) it.next());
        }
    }

    public void a(String str) {
        TrackPoint trackPoint;
        ViewManager viewManager;
        if (this.f11078g) {
            return;
        }
        this.f11077f = str;
        w wVar = this.f11074c;
        wVar.getClass();
        m2.j("MicroMsg.ShareHeaderAvatarViewMgr", "onCurMemberChange, username=%s", str);
        if (x8.K0(str)) {
            wVar.c();
        } else {
            wVar.c();
            wVar.a(str);
        }
        a0 a0Var = this.f11075d;
        String str2 = this.f11077f;
        a0Var.getClass();
        boolean zK0 = x8.K0(str2);
        q3 q3Var = a0Var.f10955l;
        if (zK0) {
            a0Var.f10953j = false;
            q3Var.removeMessages(10);
            Message messageObtain = Message.obtain();
            messageObtain.what = 10;
            q3Var.sendMessage(messageObtain);
            a0Var.b(true);
        } else {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            if (!x8.K0(x1.c(str2))) {
                a0Var.f10953j = true;
                q3Var.removeMessages(5);
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 5;
                messageObtain2.obj = str2;
                q3Var.sendMessageAtFrontOfQueue(messageObtain2);
            }
            a0Var.b(true);
        }
        Object viewByItag = this.f11079h.getViewByItag(this.f11077f);
        if (!(viewByItag instanceof TrackPoint) || (viewManager = (trackPoint = (TrackPoint) viewByItag).f136051p) == null) {
            return;
        }
        viewManager.setMarker2Top(trackPoint.f136043e);
        viewManager.setMarker2Top(trackPoint.f136044f);
    }

    public void b() {
        m2.j("MicroMsg.ShareHeaderMgr", "onMyselfFinishTalking", null);
        w wVar = this.f11074c;
        String strS = w1.s();
        if (wVar.f11066c.c(strS)) {
            wVar.f11066c.a(strS).a();
            wVar.f11066c.notifyDataSetChanged();
            wVar.f11064a.invalidate();
        }
        q3 q3Var = this.f11075d.f10955l;
        q3Var.removeMessages(9);
        q3Var.removeMessages(10);
        Message messageObtain = Message.obtain();
        messageObtain.what = 9;
        q3Var.sendMessage(messageObtain);
        this.f11077f = "";
        this.f11078g = false;
    }
}
