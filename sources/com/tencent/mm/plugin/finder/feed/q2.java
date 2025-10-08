package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.plugin.finder.storage.dd0;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class q2 extends b2 {

    /* renamed from: m */
    public int f102925m;

    /* renamed from: n */
    public String f102926n;

    /* renamed from: o */
    public final vr2 f102927o;

    /* renamed from: p */
    public long f102928p;

    /* renamed from: q */
    public int f102929q;

    /* renamed from: r */
    public Fragment f102930r;

    /* renamed from: s */
    public View f102931s;

    /* renamed from: t */
    public final boolean f102932t;

    /* renamed from: u */
    public int f102933u;

    /* renamed from: v */
    public TextView f102934v;

    /* renamed from: w */
    public FrameLayout f102935w;

    /* renamed from: x */
    public ProgressBar f102936x;

    /* renamed from: y */
    public final jd0 f102937y;

    /* JADX WARN: Illegal instructions before constructor call */
    public q2(MMActivity context, int i16, int i17, boolean z16, boolean z17, c2 c2Var, int i18, kotlin.jvm.internal.i iVar) {
        boolean z18 = (i18 & 8) != 0 ? false : z16;
        boolean z19 = (i18 & 16) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, i16, i17, z18, 0, 16, null);
        this.f102926n = "";
        this.f102927o = ((FinderActivityTabUIC) d05.z.f207384a.a(context).a(FinderActivityTabUIC.class)).f96340y;
        this.f102929q = 1;
        this.f102932t = true;
        oh5.h.a(new m2(context));
        this.f102937y = new dd0(z19);
    }

    @Override // com.tencent.mm.plugin.finder.feed.b2
    public View a() {
        return this.f102925m == 7 ? this.f102931s : this.f100458d.findViewById(R.id.dg3);
    }

    public final void g(JSONObject jSONObject) throws JSONException {
        String stringExtra = this.f100458d.getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        jSONObject.put("topicid", ah0.v.t(this.f102928p));
        jSONObject.put("topictag", stringExtra);
        jSONObject.put("topictab", this.f102929q);
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f100458d;
    }

    public final void j(String coverUrl) {
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        if (com.tencent.mm.sdk.platformtools.x8.K0(coverUrl)) {
            return;
        }
        TextView textView = (TextView) this.f100461g.findViewById(R.id.ili);
        MMActivity mMActivity = this.f100458d;
        if (textView != null) {
            textView.setTextColor(mMActivity.getResources().getColor(R.color.BW_100_Alpha_0_3));
        }
        View viewFindViewById = this.f100461g.findViewById(R.id.i0a);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(mMActivity.getResources().getColor(R.color.BW_100_Alpha_0_1));
        }
        View viewFindViewById2 = this.f100461g.findViewById(R.id.m3v);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(mMActivity.getResources().getColor(R.color.BW_100_Alpha_0_1));
        }
        View viewFindViewById3 = this.f100461g.findViewById(R.id.bdv);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setBackgroundResource(R.drawable.ys);
        }
        TextView textView2 = (TextView) this.f100461g.findViewById(R.id.dft);
        if (textView2 != null) {
            textView2.setTextColor(mMActivity.getResources().getColor(R.color.u6));
        }
        TextView textView3 = (TextView) this.f100461g.findViewById(R.id.m2g);
        if (textView3 != null) {
            textView3.setTextColor(mMActivity.getResources().getColor(R.color.u6));
        }
    }
}
