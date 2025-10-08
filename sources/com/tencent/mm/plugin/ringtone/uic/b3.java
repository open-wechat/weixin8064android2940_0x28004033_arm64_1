package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.ring_search_tips_and_historyStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class b3 extends UIComponent implements q80.z0 {

    /* renamed from: d */
    public String f149035d;

    /* renamed from: e */
    public long f149036e;

    /* renamed from: f */
    public int f149037f;

    /* renamed from: g */
    public int f149038g;

    /* renamed from: h */
    public final long f149039h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149035d = "";
        boolean z16 = x8.f182599a;
        this.f149039h = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B3(long r20, int r22, vl3.f r23, long r24) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ringtone.uic.b3.B3(long, int, vl3.f, long):void");
    }

    public void C3(long j16, int i16) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d2 d2Var = (d2) d05.z.f207384a.a(activity).e(d2.class);
        String strE3 = d2Var != null ? d2Var.E3() : "";
        long j17 = this.f149036e;
        ring_search_tips_and_historyStruct ring_search_tips_and_historystruct = new ring_search_tips_and_historyStruct();
        ring_search_tips_and_historystruct.f60244d = j16;
        ring_search_tips_and_historystruct.f60247g = i16 + 1;
        ring_search_tips_and_historystruct.f60245e = ring_search_tips_and_historystruct.b("sessionid", String.valueOf(j17), true);
        ring_search_tips_and_historystruct.f60246f = ring_search_tips_and_historystruct.b("search_request_id", strE3, true);
        ring_search_tips_and_historystruct.k();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        getIntent().getIntExtra("ringtone_caller", 1);
        String stringExtra = getIntent().getStringExtra("exclusvie_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f149035d = stringExtra;
        if (stringExtra.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RingtoneKVReportUIC", "not pass exclusive ringtone name, default my username", null);
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
            this.f149035d = strS;
        }
        if (xl3.b.a(this.f149035d.hashCode()) == null) {
            tl3.i0.d(this.f149035d);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        getIntent().getIntExtra("ringtone_caller", 1);
        String stringExtra = getIntent().getStringExtra("exclusvie_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f149035d = stringExtra;
        this.f149038g = getIntent().getIntExtra("ringtone_channel", 0);
        if (this.f149037f == 0) {
            this.f149037f = getIntent().getIntExtra("ringtone_scene", 0);
        }
        if (this.f149035d.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RingtoneKVReportUIC", "not pass exclusive ringtone name, default my username", null);
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
            this.f149035d = strS;
        }
        long longExtra = getIntent().getLongExtra("ringtone_session_id", 0L);
        this.f149036e = longExtra;
        if (longExtra == 0) {
            boolean z16 = x8.f182599a;
            this.f149036e = System.currentTimeMillis();
        }
        if (xl3.b.a(this.f149035d.hashCode()) == null) {
            tl3.i0.d(this.f149035d);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }
}
