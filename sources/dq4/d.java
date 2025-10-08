package dq4;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.HashMap;
import java.util.Map;
import rd5.t0;

/* loaded from: classes7.dex */
public class d extends LinearLayout implements u0 {

    /* renamed from: o */
    public static j f215562o;

    /* renamed from: d */
    public final Context f215563d;

    /* renamed from: e */
    public TextView f215564e;

    /* renamed from: f */
    public z f215565f;

    /* renamed from: g */
    public Button f215566g;

    /* renamed from: h */
    public r3 f215567h;

    /* renamed from: i */
    public k f215568i;

    /* renamed from: m */
    public final boolean f215569m;

    /* renamed from: n */
    public int f215570n;

    public d(Context context, int i16) {
        super(context);
        this.f215569m = false;
        this.f215563d = context;
        this.f215570n = i16;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(dq4.d r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dq4.d.a(dq4.d, java.lang.String):void");
    }

    public static void setFMessageArgs(j jVar) {
        f215562o = jVar;
    }

    public final void b() {
        View viewInflate = View.inflate(this.f215563d, R.layout.bb6, this);
        this.f215564e = (TextView) viewInflate.findViewById(R.id.g_e);
        z zVar = new z(viewInflate);
        this.f215565f = zVar;
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        View view = zVar.f215626a;
        aVar.Wc(view);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(view, "greet_img_friend_request");
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Wd(view, "add_username", f215562o.f215582a);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).da(view, new tq1.a() { // from class: dq4.d$$a
            @Override // tq1.a
            public final Map b(String str) {
                d dVar = this.f215571a;
                dVar.getClass();
                HashMap map = new HashMap();
                map.put("greet_friend_request_index", Integer.valueOf(dVar.f215570n));
                return map;
            }
        });
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(view, 40, 33926);
        Button button = (Button) viewInflate.findViewById(R.id.g_f);
        this.f215566g = button;
        button.setOnClickListener(new g(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x012a  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r19, int r20, java.lang.String r21, com.tencent.mm.modelbase.n1 r22) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dq4.d.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    public void setBtnVisibility(int i16) {
        Button button = this.f215566g;
        if (button != null) {
            button.setVisibility(i16);
            k kVar = this.f215568i;
            if (kVar != null) {
                com.tencent.mm.plugin.profile.y yVar = (com.tencent.mm.plugin.profile.y) kVar;
                if (this.f215566g.getVisibility() == 0) {
                    ((t0) t0.f344539d).g(new com.tencent.mm.plugin.profile.n(yVar, yVar.f145524b.f144802e.h1()));
                }
            }
        }
    }

    public void setContentText(String str) {
        if (x8.K0(str)) {
            this.f215564e.setVisibility(8);
            return;
        }
        this.f215564e.setVisibility(0);
        TextView textView = this.f215564e;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        if (str == null) {
            str = "";
        }
        float textSize = this.f215564e.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this.f215563d, str, textSize));
    }

    public void setGotoSayHiCallBack(k kVar) {
        this.f215568i = kVar;
    }

    public void setItemPosition(int i16) {
        this.f215570n = i16;
    }

    public d(Context context, boolean z16) {
        super(context);
        this.f215569m = false;
        this.f215570n = 0;
        this.f215563d = context;
        this.f215569m = z16;
        b();
    }
}
