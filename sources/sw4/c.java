package sw4;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import de5.n;
import nt0.n8;
import rg0.j1;

/* loaded from: classes7.dex */
public class c extends n {

    /* renamed from: d */
    public final /* synthetic */ boolean f359428d;

    /* renamed from: e */
    public final /* synthetic */ d f359429e;

    public c(d dVar, boolean z16) {
        this.f359429e = dVar;
        this.f359428d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f359429e;
        boolean z16 = this.f359428d;
        if (z16) {
            dVar.f359430d.g();
        } else if (!dVar.f359430d.f438414i) {
            return;
        }
        if (!z16) {
            m2.j("MicroMsg.ChattingMonitoredBanner", "hy: should not show banner", null);
            dVar.f359430d.l(8);
            return;
        }
        e eVar = dVar.f359430d;
        m2.j("MicroMsg.ChattingMonitoredBanner", "hy: start show banner: %s, %s, %s, %b", eVar.f359434p, eVar.f359431m, eVar.f359432n, Boolean.valueOf(eVar.f359433o));
        e eVar2 = dVar.f359430d;
        if (eVar2.f359434p == pt0.c.Chatting) {
            n8.b().n().getClass();
            eVar2.f359431m = (String) n8.b().q().m(y2.USERINFO_CHATTING_MONITOR_MAIN_WORDING_STRING_SYNC, "");
            n8.b().n().getClass();
            eVar2.f359432n = (String) n8.b().q().m(y2.USERINFO_CHATTING_MONITOR_MAIN_URL_STRING_SYNC, "");
            n8.b().n().getClass();
            eVar2.f359433o = ((Boolean) n8.b().q().m(y2.USERINFO_CHATTING_MONITOR_MAIN_CLOSABLE_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
        } else {
            n8.b().n().getClass();
            eVar2.f359431m = (String) n8.b().q().m(y2.USERINFO_MAIN_MONITOR_MAIN_WORDING_STRING_SYNC, "");
            n8.b().n().getClass();
            eVar2.f359432n = (String) n8.b().q().m(y2.USERINFO_MAIN_MONITOR_MAIN_URL_STRING_SYNC, "");
            n8.b().n().getClass();
            eVar2.f359433o = ((Boolean) n8.b().q().m(y2.USERINFO_MAIN_MONITOR_MAIN_CLOSABLE_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
        }
        TextView textView = (TextView) eVar2.f438413h.findViewById(R.id.bpg);
        ImageView imageView = (ImageView) eVar2.f438413h.findViewById(R.id.close_icon);
        if (x8.K0(eVar2.f359431m)) {
            textView.setText(R.string.zq);
        } else {
            textView.setText(eVar2.f359431m);
        }
        textView.setSelected(true);
        if (x8.K0(eVar2.f359432n)) {
            eVar2.f438413h.findViewById(R.id.jqb).setBackgroundResource(R.color.a8y);
            imageView.setImageResource(R.drawable.apk);
            textView.setTextColor(a3.f181960a.getResources().getColor(R.color.ab0));
        } else {
            eVar2.f438413h.findViewById(R.id.jqb).setBackgroundResource(R.drawable.b73);
            imageView.setImageResource(R.drawable.apl);
            textView.setTextColor(a3.f181960a.getResources().getColor(R.color.BW_50));
        }
        eVar2.f438413h.setOnClickListener(new a(this));
        if (eVar2.f438413h.getVisibility() != 0) {
            eVar2.f359435q = "" + j1.b().h() + "_" + System.currentTimeMillis();
            e.m(eVar2, 0);
        }
        eVar2.l(0);
        if (!eVar2.f359433o) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setOnClickListener(new b(this));
        }
    }
}
