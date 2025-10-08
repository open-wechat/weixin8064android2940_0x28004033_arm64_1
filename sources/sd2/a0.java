package sd2;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.view.ratio.RatioLayout;
import java.util.ArrayList;
import java.util.LinkedList;
import md2.k4;
import org.json.JSONArray;
import org.json.JSONObject;
import zd2.v0;

/* loaded from: classes3.dex */
public final class a0 {
    public static int A;
    public static JSONObject B;
    public static JSONObject C;
    public static JSONObject D;

    /* renamed from: a */
    public final Context f354822a;

    /* renamed from: b */
    public final int f354823b;

    /* renamed from: c */
    public final String f354824c;

    /* renamed from: d */
    public final oh5.g f354825d;

    /* renamed from: e */
    public final oh5.g f354826e;

    /* renamed from: f */
    public xd2.p f354827f;

    /* renamed from: g */
    public final ArrayList f354828g;

    /* renamed from: h */
    public LinkedList f354829h;

    /* renamed from: i */
    public JSONArray f354830i;

    /* renamed from: j */
    public boolean f354831j;

    /* renamed from: k */
    public boolean f354832k;

    /* renamed from: l */
    public Point f354833l;

    /* renamed from: m */
    public String f354834m;

    /* renamed from: n */
    public int f354835n;

    /* renamed from: o */
    public ArrayList f354836o;

    /* renamed from: p */
    public Boolean f354837p;

    /* renamed from: q */
    public l92.d f354838q;

    /* renamed from: r */
    public tb2.e f354839r;

    /* renamed from: s */
    public int f354840s;

    /* renamed from: t */
    public int f354841t;

    /* renamed from: u */
    public int f354842u;

    /* renamed from: v */
    public boolean f354843v;

    /* renamed from: w */
    public RatioLayout f354844w;

    /* renamed from: x */
    public View f354845x;

    /* renamed from: y */
    public LiveVoiceRoomLayoutView f354846y;

    /* renamed from: z */
    public ViewGroup f354847z;

    public a0(Context context, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 1 : i16;
        kotlin.jvm.internal.o.g(context, "context");
        this.f354822a = context;
        this.f354823b = i16;
        this.f354824c = "Finder.FinderMiniWindowFloatLayoutAdapter";
        this.f354825d = oh5.h.a(new u(this));
        this.f354826e = oh5.h.a(new z(this));
        this.f354828g = new ArrayList();
        this.f354829h = new LinkedList();
        this.f354833l = new Point(0, 0);
        this.f354834m = "";
        this.f354836o = new ArrayList();
    }

    public final void a(View view, int i16, int i17, int i18, int i19) {
        if (i19 == 4) {
            view.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.cnf));
            return;
        }
        if (i19 == 5 || i19 == 6) {
            view.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.cpw));
            return;
        }
        boolean z16 = true;
        if ((i16 != 0 || (i18 != 2 && i18 != 1 && i18 != 2)) && i16 != 2) {
            z16 = false;
        }
        if (!z16) {
            if (this.f354823b != 2) {
                view.setBackground(null);
            }
        } else {
            b32.g gVar = b32.h.f11556a;
            tb2.e eVar = this.f354839r;
            s1 s1VarB = gVar.b(eVar != null ? ((v0) eVar.a(v0.class)).f444185n : null);
            if (s1VarB != null) {
                k4.f304092a.l(view, s1VarB.I0());
            }
        }
    }
}
