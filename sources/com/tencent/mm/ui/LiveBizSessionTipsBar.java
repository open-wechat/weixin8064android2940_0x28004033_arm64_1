package com.tencent.mm.ui;

import android.content.Context;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class LiveBizSessionTipsBar extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public RelativeLayout f185293d;

    /* renamed from: e, reason: collision with root package name */
    public nx4.c f185294e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f185295f;

    /* renamed from: g, reason: collision with root package name */
    public String f185296g;

    public LiveBizSessionTipsBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185296g = null;
        this.f185295f = context;
        a();
    }

    public final void a() {
        View.inflate(getContext(), R.layout.bqk, this);
        this.f185293d = (RelativeLayout) findViewById(R.id.ako);
        ((TextView) findViewById(R.id.akq)).setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.aku));
    }

    public void setChattingContext(nx4.c cVar) {
        this.f185294e = cVar;
        this.f185296g = cVar.v();
        int intExtra = this.f185294e.f315264l.getIntExtra("specific_chat_from_scene", 0);
        String strE = com.tencent.mm.pluginsdk.model.z.f179182a.e(this.f185296g);
        String str = this.f185296g;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23044, 1, this.f185296g, Integer.valueOf(intExtra), Integer.valueOf(com.tencent.mm.storage.i1.f183472b), strE, Integer.valueOf(str == null ? 0 : com.tencent.mm.pluginsdk.model.z.f179184c.o("live_scene-".concat(str), 0)), 0, "");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f185293d, "chatting_title_bar");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f185293d, 40, 26236);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("live_id", "");
        arrayMap.put("finder_username", "");
        arrayMap.put("feed_id", "");
        arrayMap.put("comment_scene", "");
        arrayMap.put("finder_feed_export_id", strE);
        arrayMap.put("wx_username", this.f185296g);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(this.f185293d, arrayMap);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.f185293d, new b9(this));
        this.f185293d.setOnClickListener(new c9(this, intExtra));
    }

    public LiveBizSessionTipsBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185296g = null;
        this.f185295f = context;
        a();
    }
}
