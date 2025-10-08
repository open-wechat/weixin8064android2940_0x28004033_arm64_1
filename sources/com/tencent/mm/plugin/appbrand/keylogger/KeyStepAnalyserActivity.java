package com.tencent.mm.plugin.appbrand.keylogger;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Calendar;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class KeyStepAnalyserActivity extends KeyStepBaseActivity {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f79227p = 0;

    /* renamed from: e, reason: collision with root package name */
    public d f79228e;

    /* renamed from: f, reason: collision with root package name */
    public Pattern f79229f;

    /* renamed from: g, reason: collision with root package name */
    public String f79230g;

    /* renamed from: h, reason: collision with root package name */
    public Class f79231h;

    /* renamed from: i, reason: collision with root package name */
    public String f79232i;

    /* renamed from: m, reason: collision with root package name */
    public int f79233m;

    /* renamed from: n, reason: collision with root package name */
    public int f79234n;

    /* renamed from: o, reason: collision with root package name */
    public int f79235o;

    public final void B6(long j16) {
        m2.j("MicroMsg.KeyStepBaseActivity", "analyse time:%d", Long.valueOf(j16));
        d dVar = this.f79228e;
        String str = this.f79230g;
        Pattern pattern = this.f79229f;
        g gVar = new g(this);
        dVar.getClass();
        new q3(String.format(Locale.ENGLISH, "KeyStepAnalyser:%s", str)).post(new a(dVar, str, pattern, j16, gVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.keylogger.KeyStepBaseActivity
    public int getLayoutId() {
        return R.layout.f44033c0;
    }

    @Override // com.tencent.mm.plugin.appbrand.keylogger.KeyStepBaseActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f79231h = (Class) getIntent().getSerializableExtra("process");
        this.f79232i = getIntent().getStringExtra("category");
        this.f79230g = b0.b(this.f79231h);
        this.f79229f = (Pattern) getIntent().getSerializableExtra("session_id_prefix");
        this.f79253d.setText(getString(R.string.f48194g72));
        Calendar calendar = Calendar.getInstance();
        this.f79233m = calendar.get(1);
        this.f79234n = calendar.get(2);
        this.f79235o = calendar.get(5);
        findViewById(R.id.cqp).setOnClickListener(new e(this));
        this.f79228e = new d();
        B6(System.currentTimeMillis());
    }
}
