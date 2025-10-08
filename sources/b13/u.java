package b13;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f11059a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11060b = false;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout.LayoutParams f11061c;

    /* renamed from: d, reason: collision with root package name */
    public final t f11062d;

    public u(w wVar, String str) {
        this.f11059a = str;
        if (x8.K0(str)) {
            m2.e("MicroMsg.ShareHeaderAvatarViewMgr", "init HeaderAvatar, username can't not be null", null);
            return;
        }
        t tVar = new t(this);
        this.f11062d = tVar;
        RelativeLayout relativeLayout = (RelativeLayout) ((LayoutInflater) wVar.f11065b.getSystemService("layout_inflater")).inflate(R.layout.bsq, (ViewGroup) null);
        tVar.f11054a = relativeLayout;
        tVar.f11055b = (ImageView) relativeLayout.findViewById(R.id.a9m);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(tVar.f11055b, str);
        tVar.f11054a.setTag(str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.f11061c = layoutParams;
        Context context = wVar.f11065b;
        layoutParams.leftMargin = com.tencent.mm.sdk.platformtools.j.d(context, 5.0f);
        this.f11061c.rightMargin = com.tencent.mm.sdk.platformtools.j.d(context, 5.0f);
        this.f11061c.gravity = 17;
    }

    public void a() {
        m2.j("MicroMsg.ShareHeaderAvatarViewMgr", "exitTalking, username=%s", this.f11059a);
        t tVar = this.f11062d;
        tVar.f11054a.setBackgroundResource(R.drawable.bjg);
        tVar.f11054a.invalidate();
        this.f11060b = false;
    }

    public void b() {
        m2.j("MicroMsg.ShareHeaderAvatarViewMgr", "setTalking, username=%s", this.f11059a);
        t tVar = this.f11062d;
        tVar.f11054a.setBackgroundResource(R.drawable.bjh);
        tVar.f11054a.invalidate();
        this.f11060b = true;
    }
}
